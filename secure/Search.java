import java.util.regex.Pattern;
public class Search {                       // Fix 1: length limit + linear regex
  static final Pattern SKU = Pattern.compile("^[a-zA-Z0-9]{1,64}$");
  public static boolean valid(String s) {
    return s != null && s.length() <= 64 && SKU.matcher(s).matches();
  }
}
