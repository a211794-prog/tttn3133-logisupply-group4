#include <cstdio>
int main(int argc, char** argv) {           // Flaws 3 + 5: static temp name, follows symlinks
  const char* path = argc > 1 ? argv[1] : "/tmp/inventory_export.tmp";
  FILE* f = fopen(path, "w");
  if (!f) return 1;
  fputs("sku,qty\nA100,5\n", f);
  fclose(f);
}
