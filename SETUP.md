# Setup Guide — Expense Tracker (Kotlin)

## 1. IntelliJ IDEA Community Edition

### macOS
1. Download from https://www.jetbrains.com/idea/download/ (Community Edition — free)
2. Open `.dmg`, drag to Applications
3. Launch IntelliJ IDEA

### Windows
1. Download from https://www.jetbrains.com/idea/download/ (Community Edition — free)
2. Run installer, keep defaults
3. Launch IntelliJ IDEA

### Linux
```bash
sudo snap install intellij-idea-community --classic
```

## 2. JDK 21

### Via SDKMAN (recommended — macOS / Linux)
```bash
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install java 21-tem
```

### Manual (Windows)
1. Download from https://adoptium.net/temurin/releases/?version=21
2. Run installer
3. Verify in terminal: `java -version`

### Verification
```bash
java -version
# expected: openjdk version "21.x.x" ...
```

## 3. Get the Workshop Repository

```bash
git clone https://github.com/UnityInFlow/expense-tracker-kotlin.git
cd expense-tracker-kotlin
```

Or download ZIP from the GitHub page (green Code button → Download ZIP).

## 4. Open in IntelliJ

1. Open IntelliJ IDEA
2. File → Open → select `step-01-start` folder
3. Wait for dependencies to download
4. Run: `mvn compile exec:java`

## Troubleshooting

**IntelliJ doesn't recognize Kotlin:**
→ File → Settings → Plugins → verify Kotlin plugin is enabled

**java -version shows old version:**
→ `sdk use java 21-tem` (SDKMAN) or set JAVA_HOME manually

**Build fails:**
→ Make sure you have JDK 21, not JRE. Check: `javac -version`
