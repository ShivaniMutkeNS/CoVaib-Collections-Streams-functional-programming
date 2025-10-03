# Java Mini-Projects: Collections, Functional Programming & Streams

This repository contains small, self-contained Java console mini-projects organized into three categories:

- Collections (7 projects)
- Functional Programming (6 projects)
- Streams (7 projects)

Each project is in its own folder with a `Main.java` that you can compile and run directly.

## Prerequisites
- Java 11+ (javac/java available in PATH)

## How to Compile and Run (Windows PowerShell)

From the repository root, use these examples:

# 1) Collections examples
javac .\collections\ContactManager\src\Main.java; java -cp .\collections\ContactManager\src Main

javac .\collections\LibraryBookTracker\src\Main.java; java -cp .\collections\LibraryBookTracker\src Main

  # 2) Functional Programming examples
  javac .\functional\SimpleCalculatorFunctional\src\Main.java; java -cp .\functional\SimpleCalculatorFunctional\src Main
  
  # 3) Streams examples
  javac .\streams\FilterAndCountWords\src\Main.java; java -cp .\streams\FilterAndCountWords\src Main
  ```
  
  You can compile and run any other project by changing the path accordingly.
  
  ## Folder Structure
  - `collections/` — 7 projects demonstrating Lists, Maps, Sets, Queues, and Comparators
  - `functional/` — 6 projects using Functional Interfaces and lambdas
  - `streams/` — 7 projects using the Streams API
  
  Each project keeps code very small and focused to illustrate the targeted concept(s).
  
  ## Sample Outputs (All Projects)
  
  Note: Map/set iteration order may vary between runs/Java versions. The following are representative outputs.
  
  ### Collections
  
  #### 1) Contact Manager
  ```
   -- All Contacts (insertion order) --
Contact{name='Alice', phone='111-222', email='alice@example.com'}
Contact{name='Bob', phone='333-444', email='bob@example.com'}
Contact{name='Charlie', phone='555-666', email='charlie@work.com'}

-- Search Bob --
Contact{name='Bob', phone='333-444', email='bob@example.com'}

-- Sort by name --
Contact{name='Alice', phone='111-222', email='alice@example.com'}
Contact{name='Bob', phone='333-444', email='bob@example.com'}
Contact{name='Charlie', phone='555-666', email='charlie@work.com'}

-- Sort by email --
Contact{name='Alice', phone='111-222', email='alice@example.com'}
Contact{name='Bob', phone='333-444', email='bob@example.com'}
Contact{name='Charlie', phone='555-666', email='charlie@work.com'}

-- Remove Alice --
Removed: Alice
Contact{name='Bob', phone='333-444', email='bob@example.com'}
Contact{name='Charlie', phone='555-666', email='charlie@work.com'}
```

#### 2) Library Book Tracker
```
-- Initial --
Book{id='B1', title='Clean Code', author='Robert C. Martin', available=true}
Book{id='B2', title='Effective Java', author='Joshua Bloch', available=true}
Book{id='B3', title='Design Patterns', author='GoF', available=true}
Duplicate book ID: B1

Borrow B1: true
Borrow B1 again: false
Available B1? false
Return B1: true
Available B1? true
```

#### 3) Student Grade Calculator
```
-- Sorted by name (TreeMap order) --
Alice -> 88
Bob -> 72
Charlie -> 95
Dana -> 67

Average: 80.50
Highest: Charlie=95
Lowest: Dana=67

-- Sorted by grade desc --
Charlie=95
Alice=88
Bob=72
Dana=67
```

#### 4) Inventory Management System
```
-- All products --
Product{id='P1', name='Pen', stock=100, price=1.20}
Product{id='P2', name='Notebook', stock=8, price=2.50}
Product{id='P3', name='Marker', stock=3, price=1.80}

-- Low stock (<= 5) --
Product{id='P3', name='Marker', stock=3, price=1.80}

-- Update P2 stock to 20 --
Product{id='P1', name='Pen', stock=100, price=1.20}
Product{id='P2', name='Notebook', stock=20, price=2.50}
Product{id='P3', name='Marker', stock=3, price=1.80}

-- Remove P3 --
Removed: P3
Product{id='P1', name='Pen', stock=100, price=1.20}
Product{id='P2', name='Notebook', stock=20, price=2.50}
```

#### 5) Task Manager / To-Do App
```
-- Processing by priority --
Next: Task{name='Fix bug', priority=1}
Next: Task{name='Refactor', priority=2}
Next: Task{name='Write docs', priority=3}
```

#### 6) Online Voting System
```
-- Results --
Alice: 3
Bob: 1
Charlie: 1
Winner: Alice
```

#### 7) Simple Social Network Friend List
```
-- Network --
Alice -> [Bob, Charlie]
Bob -> [Alice, Dana]
Charlie -> [Alice]
Dana -> [Bob]

Mutual(Alice, Bob): []
Remove friendship Alice-Charlie
Alice -> [Bob]
Bob -> [Alice, Dana]
Charlie -> []
Dana -> [Bob]
```

### Functional Programming

#### 1) Simple Calculator with Functional Interfaces
```
Add: 15.0
Sub: 9.0
Mul: 36.0
Div: 4.0
```

#### 2) Employee Salary Processor
```
High salary employees (>= 100000):
Employee{name='Alice', dept='Engineering', salary=120000.00}
Employee{name='Dana', dept='Sales', salary=110000.00}
```

#### 3) Custom Sorting of Products
```
-- Sort by name --
Product{name='Marker', price=1.80, rating=4.5}
Product{name='Notebook', price=2.50, rating=4.8}
Product{name='Pen', price=1.20, rating=4.2}
Product{name='Pencil', price=0.80, rating=4.0}

-- Sort by price asc --
Product{name='Pencil', price=0.80, rating=4.0}
Product{name='Pen', price=1.20, rating=4.2}
Product{name='Marker', price=1.80, rating=4.5}
Product{name='Notebook', price=2.50, rating=4.8}

-- Sort by rating desc --
Product{name='Notebook', price=2.50, rating=4.8}
Product{name='Marker', price=1.80, rating=4.5}
Product{name='Pen', price=1.20, rating=4.2}
Product{name='Pencil', price=0.80, rating=4.0}
```

#### 4) String Transformer
```
Input : [  HeLLo  WoRld  ]
Output: [Helloworld]
```

#### 5) Event Listener Simulation
```
LOG: user_signed_in: alice
AUDIT: USER_SIGNED_IN: ALICE
LOG: file_uploaded: report.pdf
AUDIT: FILE_UPLOADED: REPORT.PDF
```

#### 6) Simple Rule Engine
```
1 -> no_rule
2 -> 2 is even
3 -> 3 divisible by 3
6 -> 6 is even
101 -> 101 is big
```

### Streams

#### 1) Filter and Count Words from Text File
```
Words longer than 5 chars and their counts:
repository: 1
contains: 1
contained: 1
console: 1
projects: 1
streams: 1
powerful: 1
processing: 1
filtering: 1
beyond: 1
length: 1
Total filtered words count: 11
```

#### 2) Top N Salaries in Company
```
Top 3 salaries:
Fay (Eng) - 130000.00
Alice (Eng) - 120000.00
Dana (Sales) - 110000.00
```

#### 3) Group Employees by Department
```
Engineering:
  Alice - 120000
  Bob - 90000
HR:
  Charlie - 70000
Sales:
  Dana - 110000
  Evan - 85000
```

#### 4) Average/Max/Min Calculation
```
Average age: 33.25
Max salary: 150000.00
Min salary: 90000.00
```

#### 5) Unique Words from File
```
Unique sorted words:
alphabetically
and
be
file
from
listed
should
sorted
streams
unique
with
words
```

#### 6) Sales Data Aggregator
```
Total sales by region:
East: 600.0
South: 2200.0
North: 3000.0

Monthly sales by region:
East:
  Jan: 600.0
South:
  Jan: 1500.0
  Feb: 700.0
North:
  Jan: 2000.0
  Feb: 1000.0
```

#### 7) Palindrome Finder
```
Palindromes:
madam
racecar
Was it a car or a cat I saw
