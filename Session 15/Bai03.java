import java.util.*;

class MedicationProcessChecker {

    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        for (String action : actions) {
            if (action.equals("PUSH")) {
                stack.push("Thuốc");
            } else if (action.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Sai: POP khi chưa phát thuốc.");
                    return false;
                }
                stack.pop();
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Sai: Kết thúc ca trực nhưng vẫn còn thuốc chưa hoàn tất.");
            return false;
        }

        System.out.println("Quy trình hợp lệ.");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}

public class Bai03 {
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(process1);
        checker.reset();

        String[] process2 = {"PUSH", "POP", "POP"};
        checker.checkProcess(process2);
        checker.reset();

        String[] process3 = {"PUSH", "PUSH", "POP"};
        checker.checkProcess(process3);
    }
}