#include <cstdlib>
#include <cstdio>
#include <memory>
#include <unistd.h>
int main() {                                // Fixes 3 + 5: mkstemp + RAII
  char path[] = "/tmp/inventory_export.XXXXXX";
  int fd = mkstemp(path);                   // random name, O_EXCL, mode 0600
  if (fd < 0) return 1;
  std::unique_ptr<FILE, int(*)(FILE*)> f(fdopen(fd, "w"), fclose);
  if (!f) { close(fd); unlink(path); return 1; }
  if (fputs("sku,qty\nA100,5\n", f.get()) < 0) { unlink(path); return 1; }
  puts(path);
}
