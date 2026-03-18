# Java Practising

This is a Java practice project containing various example programs demonstrating core Java concepts. Perfect for beginners to experiment with OOP, collections, multithreading, and more.

## Project Structure
```
Practising/
├── src/
│   ├── Main.java              # Basic hello world + loop example
│   ├── Calculator.java        # OOP calculator with arithmetic operations
│   ├── StudentList.java       # ArrayList usage for student management
│   └── SimpleThread.java      # Basic multithreading with Thread class
├── out/                       # Compiled .class files (auto-generated)
├── TODO.md                    # Task tracking
├── README.md                  # This file
├── .gitignore
└── Practising.iml            # IntelliJ project file
```

## Setup & Run Instructions

### Using IntelliJ IDEA (Recommended)
1. Open `Practising.iml` in IntelliJ IDEA.
2. Each `.java` file has a `main` method - right-click the class → **Run 'ClassName.main()'**.
3. Or use **Build → Build Project** then run.

### Using VSCode + Java Extension
1. Install **Extension Pack for Java**.
2. Open folder in VSCode.
3. **Ctrl+Shift+P** → **Java: Rebuild Projects**.
4. Run any `.java` file with **Run** button (CodeLens).

### Command Line (javac/java)
```bash
# Navigate to project root
cd "c:/Users/FARAZ KHAN/Desktop/DEKSTOP/others/Practising"

# Compile all
javac -d out/production/Practising src/*.java

# Run examples (adjust classpath if needed)
java -cp out/production/Practising Practising.Main
java -cp out/production/Practising Practising.Calculator
java -cp out/production/Practising Practising.StudentList
java -cp out/production/Practising Practising.SimpleThread
```

## Examples & Expected Output

### 1. Main.java
**Output:**
```
Hello and welcome!
hello
hello
... (10 times)
```

### 2. Calculator.java
**Output:**
```
Addition: 15.0
Subtraction: 5.0
Multiplication: 50.0
Division: 2.0
Error: Cannot divide by zero!
```

### 3. StudentList.java
**Output:**
```
Added: Alice (Grade: 95)
Added: Bob (Grade: 87)
Added: Charlie (Grade: 92)
Student List:
Alice - Grade: 95
Bob - Grade: 87
Charlie - Grade: 92
Found: Bob (Grade: 87)
Student not found: David
Removed: Charlie
Student List:
Alice - Grade: 95
Bob - Grade: 87
Total students: 2
```

### 4. SimpleThread.java
**Output (interleaved threads):**
```
Main thread starting...
Thread-1 starting...
Thread-2 starting...
Thread-1: Count 1
Thread-2: Count 1
... (continues concurrently)
All threads finished. Main ending.
```

## Next Steps / Contributions
- Add more examples: File I/O, Exceptions, Lambda, Streams, GUI (Swing/JavaFX).
- Improve existing code or add unit tests (JUnit).
- 

Happy coding! 🚀
