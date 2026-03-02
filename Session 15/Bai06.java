import java.util.*;

class Patient {
    String id;
    String name;
    int age;
    String gender;

    public Patient(String id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

class PatientWaitingQueue {
    Queue<Patient> waitingQueue = new LinkedList<>();

    void addPatient(Patient p) {
        waitingQueue.offer(p);
    }

    Patient callNext() {
        return waitingQueue.poll();
    }

    void display() {
        System.out.println("Danh sách chờ khám:");
        for (Patient p : waitingQueue) {
            System.out.println(p);
        }
        System.out.println("-------------------");
    }
}

class EditAction {
    String description;
    String editedBy;
    String editTime;

    public EditAction(String description, String editedBy, String editTime) {
        this.description = description;
        this.editedBy = editedBy;
        this.editTime = editTime;
    }

    @Override
    public String toString() {
        return description + " - " + editedBy + " - " + editTime;
    }
}

class MedicalRecordHistory {
    Stack<EditAction> editStack = new Stack<>();

    void addEdit(EditAction action) {
        editStack.push(action);
    }

    void undo() {
        if (!editStack.isEmpty()) {
            System.out.println("Undo chỉnh sửa: " + editStack.pop());
        }
    }

    void display() {
        System.out.println("Lịch sử chỉnh sửa:");
        for (EditAction e : editStack) {
            System.out.println(e);
        }
        System.out.println("-------------------");
    }
}

class Ticket {
    int ticketNumber;

    public Ticket(int ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    @Override
    public String toString() {
        return "Số thứ tự: " + ticketNumber;
    }
}

class TicketSystem {
    Queue<Ticket> ticketQueue = new LinkedList<>();
    int currentNumber = 0;

    Ticket issueTicket() {
        currentNumber++;
        Ticket t = new Ticket(currentNumber);
        ticketQueue.offer(t);
        return t;
    }

    Ticket callNext() {
        return ticketQueue.poll();
    }
}

class InputAction {
    String fieldName;
    String oldValue;
    String newValue;

    public InputAction(String fieldName, String oldValue, String newValue) {
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    @Override
    public String toString() {
        return fieldName + ": " + oldValue + " -> " + newValue;
    }
}

class UndoManager {
    Stack<InputAction> undoStack = new Stack<>();

    void addAction(InputAction action) {
        undoStack.push(action);
    }

    void undo() {
        if (!undoStack.isEmpty()) {
            System.out.println("Undo nhập liệu: " + undoStack.pop());
        }
    }
}

public class Bai06{
    public static void main(String[] args) {

        System.out.println("===== HỆ THỐNG MINI BỆNH VIỆN =====");

        PatientWaitingQueue waitingQueue = new PatientWaitingQueue();
        waitingQueue.addPatient(new Patient("P01", "Lan", 30, "Nữ"));
        waitingQueue.addPatient(new Patient("P02", "Hùng", 45, "Nam"));
        waitingQueue.display();

        Patient next = waitingQueue.callNext();
        System.out.println("Gọi khám: " + next);
        waitingQueue.display();

        TicketSystem ticketSystem = new TicketSystem();
        System.out.println("Phát số: " + ticketSystem.issueTicket());
        System.out.println("Phát số: " + ticketSystem.issueTicket());
        System.out.println("Gọi số: " + ticketSystem.callNext());
        System.out.println("-------------------");

        MedicalRecordHistory history = new MedicalRecordHistory();
        history.addEdit(new EditAction("Thêm chẩn đoán", "Bác sĩ A", "08:00"));
        history.addEdit(new EditAction("Cập nhật toa thuốc", "Bác sĩ A", "08:10"));
        history.display();
        history.undo();
        history.display();

        UndoManager undoManager = new UndoManager();
        undoManager.addAction(new InputAction("Tên bệnh nhân", "Lan", "Lan Anh"));
        undoManager.addAction(new InputAction("Tuổi", "30", "31"));
        undoManager.undo();
        undoManager.undo();

        System.out.println("===== KẾT THÚC MÔ PHỎNG =====");
    }
}