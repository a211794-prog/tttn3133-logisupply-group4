#include <unistd.h>
#include <sys/wait.h>
#include <iostream>
#include <regex>
#include <string>
int main(int argc, char** argv) {           // Fix 4: whitelist + no shell
  if (argc < 2) return 2;
  std::string in = argv[1];
  if (in.size() > 48 || !std::regex_match(in, std::regex("[A-Za-z0-9-]+")) || in[0] == '-') {
    std::cerr << "rejected: invalid barcode\n"; return 1;
  }
  pid_t p = fork();
  if (p < 0) return 1;
  if (p == 0) { execl("/bin/echo", "echo", "generate", in.c_str(), (char*)nullptr); _exit(127); }
  int st = 0; waitpid(p, &st, 0);
  return WIFEXITED(st) ? WEXITSTATUS(st) : 1;
}
