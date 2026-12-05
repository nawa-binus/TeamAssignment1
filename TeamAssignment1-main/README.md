# Music

A Java command-line application built with Gradle (COSC6025036 – Team Assignment 1).

## Prerequisites

| Tool | Version | Notes |
|------|---------|-------|
| JDK  | 17 or newer (21 recommended) | Needed to start Gradle. The project compiles against Java 21; if you don't have JDK 21, Gradle downloads it automatically. |
| Git  | any     | To clone the repository. |
| Make | optional | Only for the `make run` shortcut. |

You do **not** need to install Gradle yourself. The project includes the Gradle Wrapper (`gradlew` / `gradlew.bat`), which downloads the correct Gradle version (9.7.1) on first use.

### Installing a JDK

**macOS (Homebrew)**

```bash
brew install openjdk@21
```

**Windows**

Download and install Temurin 21 from <https://adoptium.net>, or use winget:

```powershell
winget install EclipseAdoptium.Temurin.21.JDK
```

**Linux (Debian/Ubuntu)**

```bash
sudo apt install openjdk-21-jdk
```

Check that it worked:

```bash
java -version
```

## Installing dependencies

The dependencies (Guava, JUnit Jupiter) are declared in `app/build.gradle` and `gradle/libs.versions.toml`. Gradle downloads them from Maven Central the first time you build.

Clone the repository and run a build:

```bash
git clone <repository-url>
cd TeamAssignment1
./gradlew build          # macOS / Linux
gradlew.bat build        # Windows
```

The first build takes a few minutes because it downloads Gradle, the Java 21 toolchain (if needed), and the libraries. Later builds use the cache.

## Running the application

```bash
./gradlew run            # macOS / Linux
gradlew.bat run          # Windows
```

Or use the Makefile shortcut:

```bash
make run
```

The `run` task forwards your terminal's input to the program, so features that read from the keyboard (`Scanner(System.in)`) work.

## Running tests

```bash
./gradlew test
```

The test report is written to `app/build/reports/tests/test/index.html`.

## Project structure

```
.
├── app/
│   ├── build.gradle                 # Build config: dependencies, main class, Java version
│   └── src/
│       ├── main/java/music/App.java # Entry point (music.App)
│       └── test/java/music/         # JUnit tests
├── gradle/libs.versions.toml        # Dependency versions
├── gradlew, gradlew.bat             # Gradle Wrapper scripts
├── Makefile                         # `make run` shortcut
└── settings.gradle
```

## Troubleshooting

- **`permission denied: ./gradlew`**: run `chmod +x gradlew`.
- **`JAVA_HOME is not set` or `java: command not found`**: install a JDK (see above) and make sure `java` is on your `PATH`.
- **Toolchain download fails (offline or behind a proxy)**: install JDK 21 yourself so Gradle can use it instead of downloading one.
- **Old build output causing problems**: run `./gradlew clean build`.
