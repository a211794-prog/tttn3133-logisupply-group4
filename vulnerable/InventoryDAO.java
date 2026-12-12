import java.io.*;
public class InventoryDAO {                 // Flaw 3: resource leak
  public static String first(String path) throws IOException {
    try {
      BufferedReader r = new BufferedReader(new FileReader(path));
      String line = r.readLine();
      r.close();                            // skipped if readLine() throws
      return line;
    } catch (IOException e) { throw e; }
  }
}
