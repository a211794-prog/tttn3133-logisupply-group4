#include <cstdlib>
#include <string>
int main(int argc, char** argv) {           // Flaw 4: command injection
  if (argc < 2) return 2;
  std::string cmd = "echo generate " + std::string(argv[1]);
  return system(cmd.c_str());
}
