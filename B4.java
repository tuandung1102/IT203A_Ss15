import java.util.*;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority; // 1: cấp cứu, 2: thường

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    @Override
    public String toString() {
        return id + " - " + name + " - priority=" + priority;
    }
}

class EmergencyQueue {
    private Queue<EmergencyPatient> urgent = new LinkedList<>();
    private Queue<EmergencyPatient> normal = new LinkedList<>();

    public void addPatient(EmergencyPatient p) {
        if (p.getPriority() == 1) urgent.offer(p);
        else normal.offer(p);
    }

    public EmergencyPatient callNextPatient() {
        if (!urgent.isEmpty()) return urgent.poll();
        return normal.isEmpty() ? null : normal.poll();
    }

    public void displayQueue() {
        System.out.println("== Cấp cứu ==");
        for (EmergencyPatient p : urgent) System.out.println(p);
        System.out.println("== Thường ==");
        for (EmergencyPatient p : normal) System.out.println(p);
    }
}

public class B4 {
    public static void main(String[] args) {
        EmergencyQueue q = new EmergencyQueue();

        q.addPatient(new EmergencyPatient("E01", "An", 2));
        q.addPatient(new EmergencyPatient("E02", "Bình", 1));
        q.addPatient(new EmergencyPatient("E03", "Cường", 2));
        q.addPatient(new EmergencyPatient("E04", "Dũng", 1));

        q.displayQueue();

        System.out.println("\nGọi khám: " + q.callNextPatient());
        System.out.println("Gọi khám: " + q.callNextPatient());
    }
}