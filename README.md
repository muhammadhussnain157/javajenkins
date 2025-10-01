# Java Jenkins Integration Project

A simple Java Maven project designed for Jenkins CI/CD pipeline demonstration.

## Project Structure

```
src/
├── main/java/com/muhammadhussnain/javajenkins/
│   ├── Application.java     # Main application with demos
│   ├── Calculator.java      # Mathematical operations utility
│   └── StringUtils.java     # String manipulation utility
└── test/java/com/muhammadhussnain/javajenkins/
    ├── CalculatorTest.java   # Unit tests for Calculator
    └── StringUtilsTest.java  # Unit tests for StringUtils
```

## Features

- **Calculator**: Basic arithmetic operations with error handling
- **StringUtils**: String manipulation utilities (reverse, palindrome, word count, etc.)
- **Comprehensive Tests**: JUnit 5 tests with good coverage
- **Jenkins Ready**: Includes Jenkinsfile for CI/CD pipeline

## Build and Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Commands

```bash
# Compile the project
mvn compile

# Run tests
mvn test

# Create JAR package
mvn package

# Run the application
java -jar target/javajenkins-1.0.0.jar
```

## Jenkins Integration

### Pipeline Features
- ✅ **Build**: Compiles Java source code
- ✅ **Test**: Runs JUnit tests with coverage reporting
- ✅ **Package**: Creates JAR artifacts
- ✅ **Quality**: Code analysis and verification
- ✅ **Deploy**: Staging deployment simulation

### Setup in Jenkins

1. **Create New Pipeline Job**
   - New Item → Pipeline
   - Name: `java-jenkins-demo`

2. **Configure Source**
   - Pipeline → Definition: "Pipeline script from SCM"
   - SCM: Git
   - Repository URL: `https://github.com/muhammadhussnain157/javajenkins.git`
   - Branch: `*/master`
   - Script Path: `Jenkinsfile`

3. **Required Jenkins Tools** (Global Tool Configuration)
   - Maven: `Maven-3.9.0`
   - JDK: `JDK-11`

4. **Run Pipeline**
   - Build Now → Watch the pipeline execute

### Pipeline Stages

1. **Checkout**: Get source code from Git
2. **Build**: Compile Java files
3. **Test**: Execute unit tests
4. **Package**: Create JAR file
5. **Code Quality**: Run verification
6. **Deploy**: Deploy to staging (master branch only)

## Test Coverage

The project includes comprehensive unit tests:
- Calculator: 11 test methods covering all operations
- StringUtils: 8 test methods covering string utilities

## Sample Output

```
=== Java Jenkins Integration Demo ===
Calculator Demo:
5 + 3 = 8.0
10 - 4 = 6.0
6 * 7 = 42.0
15 / 3 = 5.0
2^8 = 256.0

String Utils Demo:
Reverse 'Jenkins': skineJ
Is 'racecar' palindrome? true
Word count in 'Hello Jenkins World': 3
Title case 'hello jenkins': Hello Jenkins

=== Demo Complete ===
```

## Contributing

1. Fork the repository
2. Create feature branch
3. Make changes with tests
4. Submit pull request

## License

MIT License - feel free to use for learning and development!