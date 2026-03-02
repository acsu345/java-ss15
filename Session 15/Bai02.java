import java.util.*;

class Patient {
    private String id;
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age + " tuổi";
    }
}

class PatientQueue {
    private Queue<Patient> queue = new LinkedList<>();

    public void addPatient(Patient p) {
        queue.offer(p);
    }

    public Patient callNextPatient() {
        return queue.poll();
    }

    public Patient peekNextPatient() {
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.println("Danh sách bệnh nhân đang chờ:");
        for (Patient p : queue) {
            System.out.println(p);
        }
        System.out.println("-------------------");
    }
}

public class Bai02 {
    public static void main(String[] args) {

        PatientQueue patientQueue = new PatientQueue();

        patientQueue.addPatient(new Patient("P01", "Lan", 30));
        patientQueue.addPatient(new Patient("P02", "Hùng", 45));
        patientQueue.addPatient(new Patient("P03", "Mai", 25));

        patientQueue.displayQueue();

        System.out.println("Bệnh nhân tiếp theo: " + patientQueue.peekNextPatient());
        System.out.println("-------------------");

        System.out.println("Gọi khám: " + patientQueue.callNextPatient());
        patientQueue.displayQueue();

        System.out.println("Gọi khám: " + patientQueue.callNextPatient());
        patientQueue.displayQueue();
    }
}