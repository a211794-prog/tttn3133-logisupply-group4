#include <sys/random.h>
#include <cstdio>
#include <iostream>
#include <string>
int main() {                                // Fix 2: OS CSPRNG, 256-bit key
  unsigned char b[32];
  if (getrandom(b, sizeof b, 0) != (ssize_t)sizeof b) return 1;  // fail closed
  std::string k;
  for (unsigned char c : b) { k += "0123456789abcdef"[c >> 4]; k += "0123456789abcdef"[c & 15]; }
  std::cout << k << "\n";
}
