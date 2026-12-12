public class Telemetry {                    // Flaw 6: no authentication
  public static int handle(String body, String signature, String timestamp) {
    return 200;                             // accepts anything
  }
}
