public class FileUtils {
    private static final Object lock = new Object();
    private static boolean writeCompleted = false;

    public static void WriteToFile(String filename, String content) {
        new Thread(() -> {
            try (java.io.FileWriter writer = new java.io.FileWriter(filename)) {
                writer.write(content);
                System.out.println("Data written to file: " + filename);
            } catch (java.io.IOException e) {
                System.err.println("Error writing to file: " + e.getMessage());
            } finally {
                synchronized (lock) {
                    writeCompleted = true;
                    lock.notifyAll();
                }
            }
        }).start();
    }

    public static String ReadFromFile(String filename) {
        StringBuilder content = new StringBuilder();
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
        } catch (java.io.IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return content.toString().trim();
    }

    public static void WaitForWriteCompletion() {
        synchronized (lock) {
            while (!writeCompleted) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    System.err.println("Waiting interrupted: " + e.getMessage());
                }
            }
        }
    }
}
