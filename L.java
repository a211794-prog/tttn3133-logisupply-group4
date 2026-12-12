public class L { public static void main(String[] a) throws Exception {
  var os=(com.sun.management.UnixOperatingSystemMXBean)java.lang.management.ManagementFactory.getOperatingSystemMXBean();
  long b=os.getOpenFileDescriptorCount();
  for(int i=0;i<200;i++) try{InventoryDAO.first("/proc/self/mem");}catch(java.io.IOException e){}
  System.out.println("leaked handles after 200 failed reads: "+(os.getOpenFileDescriptorCount()-b)); } }
