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

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}

class PatientQueue {
    private Queue<Patient> queue = new LinkedList<>();

    public void addPatient(Patient p) {
        queue.offer(p);
    }

    public Patient callNextPatient() {
        return queue.isEmpty() ? null : queue.poll();
    }

    public Patient peekNextPatient() {
        return queue.isEmpty() ? null : queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}

public class B2 {
    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();

        pq.addPatient(new Patient("P01", "An", 20));
        pq.addPatient(new Patient("P02", "Bình", 25));
        pq.addPatient(new Patient("P03", "Cường", 30));

        System.out.println("Danh sách chờ:");
        pq.displayQueue();

        System.out.println("\nBệnh nhân tiếp theo: " + pq.peekNextPatient());

        System.out.println("\nGọi khám: " + pq.callNextPatient());

        System.out.println("\nDanh sách sau khi gọi:");
        pq.displayQueue();
    }
}