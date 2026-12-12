import java.io.*;
public class InventoryDAO {                 // Fix 3: try-with-resources
  public static String first(String path) throws IOException {
    try (BufferedReader r = new BufferedReader(new FileReader(path))) {
      return r.readLine();                  // closed on every exit path
    }
  }
}
