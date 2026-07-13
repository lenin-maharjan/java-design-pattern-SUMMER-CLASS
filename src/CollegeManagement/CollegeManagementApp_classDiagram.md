# CollegeManagementApp — Class Diagram (Mermaid)

```mermaid
classDiagram
    interface Payment {
        +makePayment(amount: double)
    }

    class OnlinePayment {
        +makePayment(amount: double)
    }
    Payment <|.. OnlinePayment

    class Person {
        -int id
        -String name
        +Person(id: int, name: String)
        +displayBasicInfo()
    }

    class Student {
        -int rollNo
        -Course course
        -Fee fee
        -Attendance attendance
        -Account account
        -Exam exam
        -Hostel hostel
        +Student(id:int, name:String, rollNo:int, course:Course)
        +payFee(amount:double, payment:Payment)
        +markAttendance(total:int, attended:int)
        +takeExam(marks:int)
        +assignHostel(h:Hostel)
        +display()
    }

    class Teacher {
        -String subject
        +Teacher(id:int, name:String, subject:String)
        +display()
    }

    Person <|-- Student
    Person <|-- Teacher

    class Course {
        -String courseName
        +Course(courseName:String)
        +getCourseName():String
    }

    class Fee {
        -double amount
        -String status
        +payFee(amount:double)
        +getStatus():String
    }

    class Attendance {
        -int total
        -int attended
        +setAttendance(total:int, attended:int)
        +calculate():double
    }

    class Exam {
        -int marks
        +Exam(marks:int)
        +getResult():String
        +getMarks():int
    }

    class Account {
        -double balance
        +deposit(amount:double)
        +getBalance():double
    }

    class Hostel {
        -String hostelName
        +Hostel(name:String)
        +display()
    }

    class Library {
        -List~String~ books
        +addBook(book:String)
        +displayBooks()
    }

    class Department {
        -List~Student~ students
        -List~Teacher~ teachers
        +addStudent(s:Student)
        +addTeacher(t:Teacher)
        +display()
    }

    class CollegeManagementApp {
        +main(args:String[])
    }

    %% Relationships
    Student o-- Fee : composition
    Student o-- Attendance : composition
    Student o-- Account : composition
    Student o-- Exam : composition
    Student --> Course : association
    Student --> Hostel : association

    Department "1" o-- "*" Student : manages
    Department "1" o-- "*" Teacher : manages

    Library "1" o-- "*" String : contains

    Student ..> Payment : depends on
    CollegeManagementApp --> Department
    CollegeManagementApp --> Library
```

---
Generated from `src/CollegeManagement/CollegeManagementApp.java`.
