import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Управляет подключением к базе данных MySQL (phpMyAdmin / XAMPP).
 * Драйвер mysql-connector-j ищется автоматически: сначала в Build Path,
 * затем в папке lib проекта и в типовых папках компьютера.
 */
public class Database {

    private static final String URL =
            "jdbc:mysql://localhost:3306/kinoklub?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Driver loadedDriver;

    public static Connection getConnection() throws SQLException {
        // 1. Драйвер уже подключён через Build Path
        boolean driverRegistered = true;
        try {
            DriverManager.getDriver(URL);
        } catch (SQLException e) {
            driverRegistered = false;
        }
        if (driverRegistered) {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }

        // 2. Ищем jar-файл драйвера на диске
        Driver driver = findDriver();
        if (driver == null) {
            throw new SQLException("Не найден драйвер MySQL (mysql-connector-j-8.0.33.jar).\n"
                    + "Скопируйте этот файл в папку lib проекта KennelClubApp.");
        }
        Properties props = new Properties();
        props.setProperty("user", USER);
        props.setProperty("password", PASSWORD);
        return driver.connect(URL, props);
    }

    private static synchronized Driver findDriver() {
        if (loadedDriver != null) {
            return loadedDriver;
        }
        String home = System.getProperty("user.home");
        String[] roots = {
                "lib",
                "../lib",
                "P:/Белас/09.02.07/ПРАКТИКА/УП.03.01",
                home + "/Downloads",
                home + "/Desktop",
                home + "/Загрузки",
                home + "/Рабочий стол"
        };
        for (String root : roots) {
            File jar = findJar(new File(root), 4);
            if (jar != null) {
                try {
                    URLClassLoader loader = new URLClassLoader(
                            new URL[]{jar.toURI().toURL()}, Database.class.getClassLoader());
                    Class<?> cls = Class.forName("com.mysql.cj.jdbc.Driver", true, loader);
                    loadedDriver = (Driver) cls.getDeclaredConstructor().newInstance();
                    System.out.println("Драйвер MySQL найден: " + jar.getAbsolutePath());
                    return loadedDriver;
                } catch (Exception | LinkageError e) {
                    System.out.println("Не удалось загрузить драйвер из " + jar + ": " + e);
                }
            }
        }
        return null;
    }

    /** Ищет mysql-connector*.jar в папке и её подпапках (глубина depth). */
    private static File findJar(File dir, int depth) {
        File[] files = dir.listFiles();
        if (files == null || depth < 0) {
            return null;
        }
        for (File f : files) {
            String name = f.getName().toLowerCase();
            if (f.isFile() && name.startsWith("mysql-connector") && name.endsWith(".jar")) {
                return f;
            }
        }
        for (File f : files) {
            if (f.isDirectory() && !f.getName().startsWith(".")) {
                File found = findJar(f, depth - 1);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** Проверка подключения. Возвращает true, если соединение установлено. */
    public static boolean testConnection() {
        try (Connection c = getConnection()) {
            System.out.println("Подключение к базе kinoklub установлено");
            return true;
        } catch (SQLException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
            lastError = e.getMessage();
            return false;
        }
    }

    private static String lastError = "";

    public static String getLastError() {
        return lastError;
    }
}
