import java.util.*;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority;
    private int order;
    private static int counter = 0;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.order = counter++;
    }

    public int getPriority() {
        return priority;
    }

    public int getOrder() {
        return order;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (Mức " + priority + ")";
    }
}

class EmergencyQueue {

    private PriorityQueue<EmergencyPatient> queue =
            new PriorityQueue<>((p1, p2) -> {
                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }
                return p1.getOrder() - p2.getOrder();
            });

    public void addPatient(EmergencyPatient p) {
        queue.offer(p);
    }

    public EmergencyPatient callNextPatient() {
        return queue.poll();
    }

    public void displayQueue() {
        System.out.println("Danh sách chờ:");
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
        System.out.println("------------------");
    }
}

public class Bai04 {
    public static void main(String[] args) {

        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("E01", "Lan", 2));
        eq.addPatient(new EmergencyPatient("E02", "Hùng", 1));
        eq.addPatient(new EmergencyPatient("E03", "Mai", 1));
        eq.addPatient(new EmergencyPatient("E04", "Nam", 2));

        eq.displayQueue();

        System.out.println("Gọi khám: " + eq.callNextPatient());
        System.out.println("Gọi khám: " + eq.callNextPatient());
        System.out.println("Gọi khám: " + eq.callNextPatient());
        System.out.println("Gọi khám: " + eq.callNextPatient());
    }
}