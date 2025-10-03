# 🧑‍🎓 Student Management System (Java Console Project)

A simple **Java console-based Student Management System** that allows users to:

- Add new students with roll number, name, and marks  
- Display all students with their grades  
- View statistics (average, highest, and lowest marks)  
- Exit the program

This project demonstrates the use of:
- Java Records (for `Student` data structure)
- Lists for storing dynamic data
- Console-based menu-driven interaction
- Loops, conditions, and formatted output

---

## 🚀 Features

- ✅ Add Student  
- 📋 Display All Students  
- 📊 Show Statistics (Average, Highest, Lowest)  
- 📝 Automatic Grade Calculation (A+, A, B, C, D, F)  

---

## 🏗️ Project Structure

```

├── StudentManagementSystem.java
├── README.md
├── License

````

---

## 🧰 Requirements

- Java 17 or higher (because it uses **records**)  
- A terminal / command prompt

---

## 🧪 How to Run

1. **Clone** this repository:

   ```bash
   git clone https://github.com/Mani-doliya/Student-Management-System.git


2. **Compile** the code:

   ```bash
   javac StudentManagementSystem.java
   ```

3. **Run** the program:

   ```bash
   java StudentManagementSystem
   ```

---

## 🖥️ Sample Output

```
1.Add  2.Display  3.Stats  4.Exit
Choice: 1
Enter Roll No: 101
Enter Name: Alice
Enter Marks: 88
1 Student added!

1.Add  2.Display  3.Stats  4.Exit
Choice: 2
Roll: 101, Name: Alice, Marks: 88.00, Grade: A

1.Add  2.Display  3.Stats  4.Exit
Choice: 3
Avg: 88.00, High: 88.00, Low: 88.00

1.Add  2.Display  3.Stats  4.Exit
Choice: 4
Bye!
```

---

## 📚 Concepts Demonstrated

* **Java Record** for immutable data containers
* **Collections** (`ArrayList`) for dynamic storage
* **Method references** (`students.forEach(Student::display)`)
* **Menu-driven console app** using `do-while` loop
* **Formatted output** using `System.out.printf`

---

## 📄 License

This project is released under the [MIT License](https://opensource.org/licenses/MIT).
Feel free to modify and use it for learning or projects!

---

👨‍💻 **Author:** Manish Doliya
📅 **Date:** October 2025
📌 *Made with ❤️ in Java*
