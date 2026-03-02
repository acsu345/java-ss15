import java.util.*;

class Patient {
    private String id;
    private String name;

    public Patient(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

class TreatmentStep {
    private String description;
    private String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return description + " - " + time;
    }
}

class EmergencyCase {
    private Patient patient;
    private Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(Patient patient) {
        this.patient = patient;
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
    }

    public TreatmentStep undoStep() {
        if (!steps.isEmpty()) {
            return steps.pop();
        }
        return null;
    }

    public void displaySteps() {
        System.out.println("Các bước xử lý của " + patient + ":");
        for (TreatmentStep s : steps) {
            System.out.println(s);
        }
        System.out.println("--------------------");
    }

    public Patient getPatient() {
        return patient;
    }
}

class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases = new LinkedList<>();

    public void addCase(EmergencyCase c) {
        cases.offer(c);
    }

    public EmergencyCase getNextCase() {
        return cases.poll();
    }
}

public class Bai05 {
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        EmergencyCase case1 = new EmergencyCase(new Patient("P01", "Lan"));
        EmergencyCase case2 = new EmergencyCase(new Patient("P02", "Hùng"));

        queue.addCase(case1);
        queue.addCase(case2);

        EmergencyCase current = queue.getNextCase();

        current.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
        current.addStep(new TreatmentStep("Chẩn đoán", "08:10"));
        current.addStep(new TreatmentStep("Điều trị", "08:20"));

        current.displaySteps();

        System.out.println("Undo: " + current.undoStep());
        current.displaySteps();
    }
}