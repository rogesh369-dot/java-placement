

class ApplicationConfig {
    static String appName;
    static String version;
    static int maxUserSessions;
    static {
        appName = "Student Management System";
        version = "2.0";
        maxUserSessions = 100;
        System.out.println("Application Configuration Initialized!");
    }

    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
    }

    static boolean isVersionSupported(String checkVersion) {
        return version.equals(checkVersion);
    }
}

public class ApplicationConfiguration {
    public static void main(String[] args) {
        System.out.println("\nAPPLICATION CONFIGURATION");
        System.out.println("-------------------------");
        ApplicationConfig.displayConfig();
        String checkVersion = "2.0";
        System.out.println("\nVERSION CHECK");
        if (ApplicationConfig.isVersionSupported(checkVersion)) {
            System.out.println(checkVersion + " is supported.");
        } else {
            System.out.println(checkVersion + " is not supported.");
        }
    }
}
