import java.util.regex.Pattern;
public class Search {                       // Flaw 1: ReDoS
  static final Pattern SKU = Pattern.compile("^([a-zA-Z0-9]+)+$");
  public static boolean valid(String s) { return SKU.matcher(s).matches(); }
}
