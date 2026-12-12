# LogiSupply Secure Refactoring (TTTN3133, Group 4)

Requirements: Linux or WSL, JDK 17+, g++.

    bash test.sh

Static analysis:

    pip install semgrep flawfinder
    semgrep --config rules.yml vulnerable
    semgrep --config rules.yml secure
    flawfinder vulnerable/*.cpp secure/*.cpp

`index.html` summarises each flaw and fix.
