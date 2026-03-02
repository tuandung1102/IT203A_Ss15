import java.util.*;

class MedicationProcessChecker {
    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        reset();
        for (String act : actions) {
            if (act.equalsIgnoreCase("PUSH")) {
                stack.push(act);
            } else if (act.equalsIgnoreCase("POP")) {
                if (stack.isEmpty()) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public void reset() {
        stack.clear();
    }

    public static void main(String[] args) {
        MedicationProcessChecker c = new MedicationProcessChecker();

        String[] a1 = {"PUSH", "PUSH", "POP", "POP"};
        String[] a2 = {"PUSH", "POP", "POP"};

        System.out.println(c.checkProcess(a1)); // true
        System.out.println(c.checkProcess(a2)); // false
    }
}