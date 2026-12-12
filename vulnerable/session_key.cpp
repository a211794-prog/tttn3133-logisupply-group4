#include <cstdlib>
#include <ctime>
#include <iostream>
#include <string>
int main() {                                // Flaw 2: predictable PRNG
  srand(time(NULL));
  std::string k;
  for (int i = 0; i < 32; i++) k += "0123456789abcdef"[rand() % 16];
  std::cout << k << "\n";
}
