import java.util.*;

class Patient {
    String id, name;
    int age;

    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}

class TreatmentStep {
    String description;
    String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return time + " - " + description;
    }
}

class EmergencyCase {
    Patient patient;
    Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(Patient patient) {
        this.patient = patient;
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
    }

    public TreatmentStep undoStep() {
        return steps.isEmpty() ? null : steps.pop();
    }

    public void displaySteps() {
        if (steps.isEmpty()) {
            System.out.println("Chưa có bước xử lý.");
            return;
        }
        for (int i = steps.size() - 1; i >= 0; i--) {
            System.out.println(steps.get(i));
        }
    }
}

class EmergencyCaseQueue {
    Queue<EmergencyCase> cases = new LinkedList<>();

    public void addCase(EmergencyCase c) {
        cases.offer(c);
    }

    public EmergencyCase getNextCase() {
        return cases.isEmpty() ? null : cases.poll();
    }
}

public class B5 {
    public static void main(String[] args) {
        EmergencyCaseQueue q = new EmergencyCaseQueue();

        EmergencyCase c1 = new EmergencyCase(new Patient("P01", "An", 25));
        EmergencyCase c2 = new EmergencyCase(new Patient("P02", "Bình", 30));

        q.addCase(c1);
        q.addCase(c2);

        EmergencyCase cur = q.getNextCase();
        System.out.println("Đang xử lý: " + cur.patient);

        cur.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
        cur.addStep(new TreatmentStep("Chẩn đoán", "08:10"));
        cur.addStep(new TreatmentStep("Điều trị", "08:30"));

        cur.displaySteps();

        System.out.println("\nUndo: " + cur.undoStep());

        System.out.println("\nSau undo:");
        cur.displaySteps();
    }
}