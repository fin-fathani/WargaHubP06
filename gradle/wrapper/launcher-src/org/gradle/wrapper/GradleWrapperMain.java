package org.gradle.wrapper;

import java.io.*;
import java.net.URI;
import java.net.http.*;
import java.nio.file.*;
import java.time.Duration;
import java.util.*;
import java.util.zip.*;

/**
 * Minimal self-contained Gradle bootstrap used for this educational archive.
 * Not the official Gradle Wrapper binary. This launcher reads distributionUrl,
 * downloads and extracts the standard distribution, then delegates to Gradle.
 * Regenerate the official wrapper after the first successful build if desired.
 */
public final class GradleWrapperMain {
  private static String os() { return System.getProperty("os.name", "").toLowerCase(Locale.ROOT); }
  public static void main(String[] args) {
    try { System.exit(run(args)); }
    catch (Exception e) {
      System.err.println("Gradle bootstrap gagal: " + e.getMessage());
      e.printStackTrace(System.err);
      System.exit(1);
    }
  }
  private static int run(String[] args) throws Exception {
    Path jar = Path.of(GradleWrapperMain.class.getProtectionDomain().getCodeSource().getLocation().toURI());
    Path gradleDir = jar.toAbsolutePath().getParent().getParent();
    Properties p = new Properties();
    try (InputStream in=Files.newInputStream(gradleDir.resolve("wrapper/gradle-wrapper.properties"))) { p.load(in); }
    URI url = URI.create(p.getProperty("distributionUrl"));
    String archive = Path.of(url.getPath()).getFileName().toString();
    if (!archive.endsWith(".zip") || !archive.startsWith("gradle-")) throw new IOException("distributionUrl tidak valid");
    String gradleHome=System.getenv().getOrDefault("GRADLE_USER_HOME", System.getProperty("user.home") + "/.gradle");
    Path install=Path.of(gradleHome, "wrapper", "dists", archive.substring(0,archive.length()-4)+"-p06");
    String folder=archive.substring(0, archive.length()-8); // remove "-bin.zip"
    Path gradle=install.resolve(folder);
    boolean windows=os().contains("win");
    Path bin=gradle.resolve("bin").resolve(windows?"gradle.bat":"gradle");
    if (!Files.isRegularFile(bin)) {
      Files.createDirectories(install);
      Path zip=install.resolve(archive);
      if (!Files.isRegularFile(zip)) {
        System.out.println("Mengunduh distribusi Gradle: " + url);
        HttpClient c=HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
          .connectTimeout(Duration.ofSeconds(30)).build();
        HttpRequest req=HttpRequest.newBuilder(url).timeout(Duration.ofMinutes(15)).GET().build();
        HttpResponse<Path> res=c.send(req,HttpResponse.BodyHandlers.ofFile(zip));
        if (res.statusCode()!=200) {
          Files.deleteIfExists(zip);
          throw new IOException("Download Gradle HTTP " + res.statusCode());
        }
      }
      System.out.println("Mengekstrak distribusi Gradle...");
      try (ZipInputStream input=new ZipInputStream(Files.newInputStream(zip))) {
        ZipEntry item;
        while ((item=input.getNextEntry())!=null) {
          Path output=install.resolve(item.getName()).normalize();
          if (!output.startsWith(install)) throw new IOException("Arsip Gradle tidak aman");
          if (item.isDirectory()) Files.createDirectories(output);
          else {
            Files.createDirectories(output.getParent());
            Files.copy(input,output,StandardCopyOption.REPLACE_EXISTING);
          }
          input.closeEntry();
        }
      }
      if (!Files.isRegularFile(bin)) throw new IOException("Gradle bin tidak ditemukan setelah ekstraksi: " + bin);
      if (!windows) bin.toFile().setExecutable(true);
    }
    List<String> cmd=new ArrayList<>();
    if (windows) { cmd.add("cmd.exe");cmd.add("/c");cmd.add(bin.toString()); }
    else cmd.add(bin.toString());
    cmd.addAll(Arrays.asList(args));
    ProcessBuilder pb=new ProcessBuilder(cmd).directory(gradleDir.getParent().toFile()).inheritIO();
    return pb.start().waitFor();
  }
}
