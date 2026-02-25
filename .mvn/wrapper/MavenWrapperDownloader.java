import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class MavenWrapperDownloader {
    private static final String WRAPPER_URL = "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar";

    public static void main(String[] args) {
        File jar = new File(new File(args[0]), "maven-wrapper.jar");
        if (jar.exists()) {
            return;
        }
        jar.getParentFile().mkdirs();
        try (InputStream in = new URL(WRAPPER_URL).openStream(); FileOutputStream out = new FileOutputStream(jar)) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
