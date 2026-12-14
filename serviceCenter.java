package smartcampusservicecenter;  

import java.util.Scanner; 

public class serviceCenter {  
    simpleQueue<serviceRequest> normalQueue = new simpleQueue<>();  
    priorityQueue<serviceRequest> priorityQueue = new priorityQueue<>();  
    Deque<serviceRequest> deque = new Deque<>();  
    Stack<String> historyStack = new Stack<>();  
    Scanner in = new Scanner(System.in);  

    public void run() {  
        boolean running = true;  

        while (running) { 
            System.out.println("======= CAMPUS SERVICE CENTER =======");  
            System.out.println("1. Add New Normal Request");  
            System.out.println("2. Process Normal Request");  
            System.out.println("3. Display Normal Requests");  
            System.out.println("4. Add Priority Request");  
            System.out.println("5. Process Priority Request");  
            System.out.println("6. Manage Deque");  
            System.out.println("7. Undo Last Operation");  
            System.out.println("8. Display Last Operation");  
            System.out.println("9. Display System Statistics");  
            System.out.println("0. Exit");  
            System.out.print("Choose: ");  

            int choice = in.nextInt(); // قراءة الرقم الذي اختاره المستخدم من القائمة
            in.nextLine(); // التخلص من سطر الإدخال الفارغ المتبقي بعد nextInt حتى لا يؤثر على قراءة النصوص لاحقاً

            switch (choice) { 
                case 1:  
                    addNormalRequest();  
                    break;  
                case 2:  
                    processNormalRequest();  
                    break;  
                case 3:  
                    displayNormalRequests();  
                    break;  
                case 4:  
                    addPriorityRequest();  
                    break;  
                case 5: 
                    processPriorityRequest();  
                    break;  
                case 6:  
                    manageDeque();  
                    break;  
                case 7: 
                    undoLastOperation();  
                    break;  
                case 8:  
                    displayLastOperation();  
                    break;  
                case 9:  
                    displaySystemStatistics();  
                    break;  
                case 0:  
                    running = false;  
                    break; 
                default: 
                    System.out.println("Invalid choice");  
            }
        }
    }

    public void addNormalRequest() {  
        System.out.print("Request ID: ");  
        int id = in.nextInt();  
        in.nextLine();  
        System.out.print("Student Name: ");  
        String name = in.nextLine();  
        System.out.print("Service Type: ");  
        String type = in.nextLine();  
        System.out.print("Description: ");  
        String desc = in.nextLine(); 

        serviceRequest req = new serviceRequest(id, name, type, 3, desc); 
        normalQueue.enqueue(req);  
        historyStack.push("Add Normal Request: " + id);  
        System.out.println("Added successfully");  
    }

    public void processNormalRequest() {  
        serviceRequest req = normalQueue.dequeue();  
        if (req != null) {  
            System.out.println("Processed: " + req);  
            historyStack.push("Process Normal Request: " + req.getRequestId()); 
        }
    }

    public void displayNormalRequests() {  
        normalQueue.display();  
    }

    public void addPriorityRequest() { 
        System.out.print("Request ID: ");  
        int id = in.nextInt();  
        in.nextLine();  
        System.out.print("Student Name: ");  
        String name = in.nextLine();  
        System.out.print("Service Type: ");  
        String type = in.nextLine();  
        System.out.print("Priority (1 = Highest): ");  
        int pri = in.nextInt(); 
        in.nextLine(); 
        System.out.print("Description: ");  
        String desc = in.nextLine();  
        
        serviceRequest req = new serviceRequest(id, name, type, pri, desc); 
        priorityQueue.add(req, pri);  
        historyStack.push("Add Priority Request: " + id);  
        System.out.println("Added successfully");  
    }

    public void processPriorityRequest() {  
        serviceRequest req = priorityQueue.poll(); 
        if (req != null) {  
            System.out.println("processed: " + req); 
            historyStack.push("process priority request: " + req.getRequestId());  
        }
    }

    public void manageDeque() { // دالة إدارة العمليات المختلفة على الطابور ثنائي الطرف Deque
        System.out.println("1. Add First | 2. Add Last | 3. Remove First | 4. Remove Last | 5. Peek First | 6. Peek Last | 7. Display"); // عرض خيارات العمليات المتاحة على Deque
        int dChoice = in.nextInt(); // قراءة اختيار المستخدم لعملية الـ Deque
        in.nextLine(); // سحب السطر المتبقي بعد قراءة الرقم

        if (dChoice == 1 || dChoice == 2) { // التحقق إذا كانت العملية إضافة (من البداية أو النهاية) لتجميع بيانات الطلب أولاً
            System.out.print("Request ID: "); // طلب إدخال رقم الطلب
            int id = in.nextInt(); // قراءة رقم الطلب
            in.nextLine(); // سحب السطر المتبقي
            System.out.print("Student Name: "); // طلب إدخال اسم الطالب
            String name = in.nextLine(); // قراءة اسم الطالب
            System.out.print("Service Type: "); // طلب إدخال نوع الخدمة
            String type = in.nextLine(); // قراءة نوع الخدمة
            System.out.print("Priority: "); // طلب إدخال أولوية الطلب
            int pri = in.nextInt(); // قراءة الأولوية
            in.nextLine(); // سحب السطر المتبقي
            System.out.print("Description: "); // طلب إدخال وصف الطلب
            String desc = in.nextLine(); // قراءة وصف الطلب

            serviceRequest req = new serviceRequest(id, name, type, pri, desc); // إنشاء كائن الطلب الجديد
            if (dChoice == 1) { // في حال اختيار الإضافة من البداية
                deque.addFirst(req); // إضافة الطلب في مقدمة الـ Deque
                historyStack.push("Add First Deque: " + id); // تسجيل العملية في مكدس السجل
            } else { // في حال اختيار الإضافة من النهاية
                deque.addLast(req); // إضافة الطلب في نهاية الـ Deque
                historyStack.push("Add Last Deque: " + id); // تسجيل العملية في مكدس السجل
            }
        } else if (dChoice == 3) { // في حال اختيار حذف أول عنصر من البداية
            serviceRequest rem = deque.removeFirst(); // إزالة وإرجاع أول عنصر من الـ Deque
            if (rem != null) { // التأكد من أن الـ Deque لم يكن فارغاً
                System.out.println("Removed: " + rem); // طباعة العنصر الذي تم حذفه
                historyStack.push("Remove First Deque: " + rem.getRequestId()); // تسجيل عملية الحذف في المكدس
            }
        } else if (dChoice == 4) { // في حال اختيار حذف آخر عنصر من النهاية
            serviceRequest rem = deque.removeLast(); // إزالة وإرجاع آخر عنصر من الـ Deque
            if (rem != null) { // التأكد من أن الـ Deque لم يكن فارغاً
                System.out.println("Removed: " + rem); // طباعة العنصر الذي تم حذفه
                historyStack.push("Remove Last Deque: " + rem.getRequestId()); // تسجيل عملية الحذف في المكدس
            }
        } else if (dChoice == 5) { // في حال اختيار عرض أول عنصر دون حذفه
            serviceRequest f = deque.peekFirst(); // قراءة أول عنصر من الـ Deque
            if (f != null) { // التأكد من وجود عنصر
                System.out.println("First: " + f); // طباعة أول عنصر
            }
        } else if (dChoice == 6) { // في حال اختيار عرض آخر عنصر دون حذفه
            serviceRequest l = deque.peekLast(); // قراءة آخر عنصر من الـ Deque
            if (l != null) { // التأكد من وجود عنصر
                System.out.println("Last: " + l); // طباعة آخر عنصر
            }
        } else if (dChoice == 7) { // في حال اختيار عرض جميع عناصر الـ Deque
            deque.display(); // استدعاء دالة عرض عناصر الـ Deque
        }
    }

    public void undoLastOperation() {  
        String undone = historyStack.pop(); // إزالة وإرجاع آخر عملية أضيفت إلى المكدس
        if (undone != null) {  
            System.out.println("Undo: " + undone);  
        }
    }

    public void displayLastOperation() {  
        String last = historyStack.peek();  
        if (last != null) {  
            System.out.println("Last Operation: " + last);  
        }
    }

    public void displaySystemStatistics() {  
        System.out.println("Normal Queue Size: " + normalQueue.getSize());  
        System.out.println("Priority Queue Size: " + priorityQueue.getSize());  
        System.out.println("Deque Size: " + deque.size()); 
        System.out.println("Stack Size: " + historyStack.getSize());  
    }
}