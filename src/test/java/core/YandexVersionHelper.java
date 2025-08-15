package core;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class YandexVersionHelper {

    public static String getYandexVersion(String yandexPath) {
        try {
            Process process = new ProcessBuilder(yandexPath, "--version").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String versionLine = reader.readLine();
            if (versionLine != null) {
                String version = versionLine.split(" ")[0];
                String[] parts = version.split("\\.");
                return parts[0] + "." + parts[1] + "." + parts[2] + ".0";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "139.0.7258.0";
    }
}
