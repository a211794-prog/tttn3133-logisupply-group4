#!/bin/bash
# Run from the repo root (Linux, JDK 17+, g++)
set -u; rm -rf build; mkdir -p build/v build/s
javac -d build/v vulnerable/*.java; javac -d build/s secure/*.java
for f in session_key barcode export; do g++ -std=c++17 -o build/v/$f vulnerable/$f.cpp; g++ -std=c++17 -o build/s/$f secure/$f.cpp; done
cat > build/T.java <<'J'
public class T { public static void main(String[] a) throws Exception {
  String bad = "A".repeat(Integer.parseInt(a[0])) + "!"; long s = System.nanoTime();
  boolean ok = Search.valid(bad);
  System.out.println("valid=" + ok + " ms=" + (System.nanoTime()-s)/1000000); } }
J
javac -cp build/s -d build/s build/T.java; cp build/s/T.class build/v/
cat > build/A.java <<'J'
public class A { public static void main(String[] a) throws Exception {
  byte[] k = java.security.SecureRandom.getSeed(32); String ts = "" + System.currentTimeMillis()/1000, b = "{\"qty\":5}";
  String sig = Telemetry.sign(k, ts, b);
  System.out.println("unsigned=" + Telemetry.handle(k,b,null,ts) + " forged=" + Telemetry.handle(k,b,"00",ts)
   + " tampered=" + Telemetry.handle(k,"{\"qty\":999}",sig,ts) + " valid=" + Telemetry.handle(k,b,sig,ts) + " replay=" + Telemetry.handle(k,b,sig,ts)); } }
J
javac -cp build/s -d build/s build/A.java
echo "== 1 ReDoS"; echo -n "vulnerable: "; timeout 10 java -cp build/v T 5000 2>&1 | head -2; echo " (exit ${PIPESTATUS[0]})"; echo -n "secure: "; java -cp build/s T 5000
echo "== 2 PRNG (two runs in the same second)"; echo "vulnerable:"; build/v/session_key; build/v/session_key; echo "secure:"; build/s/session_key; build/s/session_key
echo "== 4 Injection"; echo "vulnerable:"; build/v/barcode '12345; echo INJECTED'; echo "secure:"; build/s/barcode '12345; echo INJECTED'; build/s/barcode 12345
echo "== 5 TOCTOU"; echo ORIGINAL > build/victim; ln -sf "$PWD/build/victim" build/link; build/v/export build/link; echo "vulnerable, victim now:"; cat build/victim; echo "secure creates:"; p=$(build/s/export); ls -l $p | cut -c1-10; echo $p; rm -f $p
echo "== 6 Telemetry"; java -cp build/s A
echo "== 3 Leak (forced read errors)"
for d in v s; do src=$([ $d = v ] && echo vulnerable || echo secure); javac -d build/$d $src/InventoryDAO.java L.java && echo -n "$src: " && java -cp build/$d L; done
