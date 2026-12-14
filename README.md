<div align="center">

# 🎓 Smart Campus Service Center

### A Java console application powered by **custom-built data structures**, with zero `java.util` collections.

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Data Structures](https://img.shields.io/badge/Data%20Structures-From%20Scratch-blueviolet?style=for-the-badge)
![Interface](https://img.shields.io/badge/Interface-Console-informational?style=for-the-badge)
![Course](https://img.shields.io/badge/Course-DSA%20Analysis-success?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

**Al-Aqsa University · Faculty of Information Technology**
*Data Structures and Algorithms Analysis · Assignment 02 (Practical)*

</div>

---

## 📖 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Architecture](#-architecture)
- [Data Structures Under the Hood](#-data-structures-under-the-hood)
- [Complexity Analysis](#-complexity-analysis)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Usage and Demo](#-usage-and-demo)
- [Test Cases and Edge Cases](#-test-cases-and-edge-cases)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## 🌟 Overview

**Smart Campus Service Center** simulates how a university handles daily student service requests such as **technical support, registration inquiries, certificates, and maintenance**.

Every request is routed to the data structure that fits how it should be handled:

| Request type | Handled by | Rule |
|---|---|---|
| Regular requests | `simpleQueue` | First come, first served |
| Urgent requests | `priorityQueue` | Lowest number = highest priority |
| Flexible requests | `Deque` | Add or remove from **both** ends |
| Operation log | `Stack` | Last action is on top |

> 💡 **The key idea:** none of the structures use `java.util.LinkedList`, `Queue`, `Stack`, or `PriorityQueue`. Everything is implemented **from scratch** with generic linked nodes.

---

## ✨ Features

- 🟢 **Normal request queue (FIFO):** add, process, and display requests in exact arrival order.
- 🔴 **Priority request queue:** requests are kept sorted automatically, and equal priorities keep arrival order.
- 🔄 **Double-ended queue:** `addFirst`, `addLast`, `removeFirst`, `removeLast`, `peekFirst`, `peekLast`, and `display`.
- 📜 **Operation history:** every action is logged to a stack, and you can view or pop the latest one.
- 📊 **System statistics:** live sizes of all four structures.
- 🛡️ **Safe on empty structures:** removing from an empty structure prints a clear message instead of crashing.
- 🧬 **Fully generic:** every structure is written with `<T>` and reused for different data types (`serviceRequest` and `String`).

---

## 🏗️ Architecture

```mermaid
flowchart TD
    M["Main_Project_Assignment<br/>(entry point)"] --> SC["serviceCenter<br/>(menu and controller)"]

    SC --> Q["simpleQueue&lt;serviceRequest&gt;<br/>Normal requests · FIFO"]
    SC --> PQ["priorityQueue&lt;serviceRequest&gt;<br/>Sorted linked list"]
    SC --> D["Deque&lt;serviceRequest&gt;<br/>Doubly linked list"]
    SC --> S["Stack&lt;String&gt;<br/>Operation history · LIFO"]

    Q -.stores.-> R(["serviceRequest"])
    PQ -.stores.-> R
    D -.stores.-> R
```

`serviceCenter` is the only class that talks to the user. It owns one instance of each data structure and records every action in the history stack.

---

## 🧠 Data Structures Under the Hood

### 1️⃣ Stack (LIFO) · Operation History

A singly linked list with a `top` pointer and a `size` counter.

```
 top
  ↓
[Op 3] → [Op 2] → [Op 1] → null
```

| Method | How it works |
|---|---|
| `push` | Creates a node, links `next` to `top`, moves `top` to the new node |
| `pop` | If not empty, returns `top.data` and moves `top` to `top.next` |
| `peek` | Returns `top.data` without removing it |
| `isEmpty` / `getSize` | Checks `top == null` / returns the counter |

### 2️⃣ simpleQueue (FIFO) · Normal Requests

A singly linked list with `front` and `rear` pointers.

```
 front                    rear
   ↓                       ↓
[Req 1] → [Req 2] → [Req 3] → null
```

| Method | How it works |
|---|---|
| `enqueue` | Appends at `rear` (or sets both pointers if the queue is empty) |
| `dequeue` | Returns `front.data`, advances `front`, and resets `rear` to `null` if it became empty |
| `peek` / `display` / `getSize` | Inspect the next request, print all in order, return the count |

### 3️⃣ priorityQueue · Urgent Requests

A **sorted** singly linked list. Priority `1` is the highest and always sits at `head`.

```
 head
   ↓
[P1] → [P2] → [P2] → [P3] → null
              ↑
      same priority: arrival order preserved
```

| Method | How it works |
|---|---|
| `add` | Inserts at `head` if the queue is empty or `priority < head.priority`. Otherwise it walks while `current.next.priority <= priority`, so earlier requests with equal priority stay ahead |
| `poll` | Removes and returns `head.data` |
| `peek` / `display` / `getSize` | Inspect the next request, print the queue, return the count |

### 4️⃣ Deque · Double-Ended Queue

A **doubly linked list** with `front`, `rear`, and `size`, where every node has `next` and `prev`.

```
        front                          rear
          ↓                             ↓
null ← [A] ⇄ [B] ⇄ [C] ⇄ [D] → null
```

| Method | How it works |
|---|---|
| `addFirst` / `addLast` | Insert at either end and update `front`, `rear`, `next`, and `prev` |
| `removeFirst` / `removeLast` | Remove from either end and handle the single-element and empty cases |
| `peekFirst` / `peekLast` | Inspect either end without removing |
| `display` / `size` | Print from front to rear, return the count |

---

## ⏱️ Complexity Analysis

| Structure | Insert | Remove | Peek | Display |
|---|:---:|:---:|:---:|:---:|
| **Stack** | `O(1)` | `O(1)` | `O(1)` | n/a |
| **simpleQueue** | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| **priorityQueue** | `O(n)` | `O(1)` | `O(1)` | `O(n)` |
| **Deque** | `O(1)` | `O(1)` | `O(1)` | `O(n)` |

> `priorityQueue.add` is `O(n)` because it walks the sorted list to find the correct position. In exchange, `poll` and `peek` are `O(1)` since the highest priority is always at the head.

---

## 📁 Project Structure

```
SmartCampusServiceCenter/
└── src/
    └── smartcampusservicecenter/
        ├── Main_Project_Assignment.java   # 🚀 Entry point (main)
        ├── serviceCenter.java             # 🎛️ Console menu and controller
        ├── serviceRequest.java            # 📄 Request model (id, name, type, priority, description)
        ├── simpleQueue.java               # ➡️ FIFO queue (linked nodes)
        ├── priorityQueue.java             # 🔢 Sorted priority queue (linked nodes)
        ├── Deque.java                     # ↔️ Doubly linked double-ended queue
        └── Stack.java                     # 📚 LIFO stack (linked nodes)
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 8 or higher** (JDK 17+ recommended)
- A terminal, or any IDE such as NetBeans, IntelliJ IDEA, Eclipse, or VS Code

### Run from the terminal

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>

# 2. Compile
javac -d out src/smartcampusservicecenter/*.java

# 3. Run
java -cp out smartcampusservicecenter.Main_Project_Assignment
```

### Run from an IDE

1. Open the project folder in your IDE.
2. Make sure all files are inside the `smartcampusservicecenter` package.
3. Run `Main_Project_Assignment.java`.

---

## 🎮 Usage and Demo

When you launch the app, you get this menu:

```
======= CAMPUS SERVICE CENTER =======
1. Add New Normal Request
2. Process Normal Request
3. Display Normal Requests
4. Add Priority Request
5. Process Priority Request
6. Manage Deque
7. Undo Last Operation
8. Display Last Operation
9. Display System Statistics
0. Exit
Choose:
```

### Example session: priority ordering in action

```text
Choose: 4
Request ID: 101
Student Name: Ahmed
Service Type: Maintenance
Priority (1 = Highest): 3
Description: Broken projector
Added successfully

Choose: 4
Request ID: 102
Student Name: Sara
Service Type: Technical Support
Priority (1 = Highest): 1
Description: Cannot access exam portal
Added successfully

Choose: 5
processed: Request ID: 102 | Student Name: Sara | Service Type: Technical Support | Priority: 1 | Description: Cannot access exam portal
```

Even though Ahmed's request arrived first, **Sara's priority-1 request is served first**.

### Deque sub-menu (option 6)

```
1. Add First | 2. Add Last | 3. Remove First | 4. Remove Last | 5. Peek First | 6. Peek Last | 7. Display
```

---

## 🧪 Test Cases and Edge Cases

| # | Operation | Expected result | ✅ |
|:-:|---|---|:-:|
| 1 | Push 3 operations to the Stack, then `pop` | The most recently added operation is removed first | ✔️ |
| 2 | Enqueue 3 requests into `simpleQueue` | Requests are processed in exact FIFO arrival order | ✔️ |
| 3 | Add requests with priorities **3, 1, 2** | Priority 1 is processed first, then 2, then 3 | ✔️ |
| 4 | Add two requests with the **same priority** | The earlier request is processed before the later one | ✔️ |
| 5 | Insert and remove from both ends of the Deque | `front`, `rear`, and `size` update accurately | ✔️ |
| 6 | `pop`, `dequeue`, or `remove` on an **empty** structure | A clear message is displayed with no crash | ✔️ |

---

## 🔮 Future Improvements

- [ ] **True undo:** reverse the actual operation (for example, put a processed request back) instead of only popping the log entry.
- [ ] **Input validation:** handle non-numeric input without an `InputMismatchException`.
- [ ] **Unique request IDs:** reject duplicate IDs.
- [ ] **Persistence:** save and load requests from a file.
- [ ] **Unit tests:** add JUnit tests for each data structure.
- [ ] **GUI:** a JavaFX or Swing front end.

---

## 👤 Author

**Student Name:** `[Enter Name]`
**Student ID:** `[Enter ID]`

**Al-Aqsa University · Faculty of Information Technology**
*Data Structures and Algorithms Analysis · Assignment 02*

---

<div align="center">

⭐ If you found this project useful, consider giving it a star!

*Built with ☕ and a lot of linked nodes.*

</div>
