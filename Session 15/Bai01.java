import java.util.*;

class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return description + " - " + time;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
    }

    public EditAction undoEdit() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }

    public EditAction getLatestEdit() {
        if (!history.isEmpty()) {
            return history.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        System.out.println("Lịch sử chỉnh sửa:");
        for (EditAction action : history) {
            System.out.println(action);
        }
        System.out.println("-------------------");
    }
}

public class Bai01{
    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Thêm chẩn đoán viêm họng", "08:00"));
        history.displayHistory();

        history.addEdit(new EditAction("Cập nhật toa thuốc", "08:10"));
        history.displayHistory();

        history.addEdit(new EditAction("Sửa liều lượng thuốc", "08:20"));
        history.displayHistory();

        System.out.println("Chỉnh sửa gần nhất: " + history.getLatestEdit());
        System.out.println("-------------------");

        System.out.println("Undo: " + history.undoEdit());
        history.displayHistory();

        System.out.println("Undo: " + history.undoEdit());
        history.displayHistory();
    }
}