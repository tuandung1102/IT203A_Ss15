import java.util.*;

// ===== Interface =====
interface IManagement {
    void add();
    void display();
    void search();
    void sort();
}

// ===== Abstract Class =====
abstract class Person {
    protected String id, fullName;
    protected int age;

    public Person(String id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    public abstract void showInfo();
}

// ===== Patient =====
class Patient extends Person {
    protected String medicalCondition;
    protected Stack<String> history = new Stack<>();

    public Patient(String id, String fullName, int age, String medicalCondition) {
        super(id, fullName, age);
        this.medicalCondition = medicalCondition;
    }

    public void addHistory(String h) {
        history.push(h);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("Chưa có lịch sử.");
            return;
        }
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

    @Override
    public void showInfo() {
        System.out.println(id + " | " + fullName + " | " + age + " | " + medicalCondition);
    }
}

// ===== Emergency Patient =====
class EmergencyPatient extends Patient {
    int priorityLevel; // 1: cấp cứu, 2: thường

    public EmergencyPatient(String id, String fullName, int age, String medicalCondition, int priorityLevel) {
        super(id, fullName, age, medicalCondition);
        this.priorityLevel = priorityLevel;
    }

    @Override
    public void showInfo() {
        System.out.println(id + " | " + fullName + " | " + age + " | " + medicalCondition + " | Priority=" + priorityLevel);
    }
}

// ===== Management System =====
class HospitalManagement implements IManagement {
    private LinkedList<Patient> queue = new LinkedList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void add() {
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Tên: "); String name = sc.nextLine();
        System.out.print("Tuổi: "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("Tình trạng: "); String condition = sc.nextLine();
        System.out.print("Có phải cấp cứu? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Mức ưu tiên (1: cấp cứu, 2: thường): ");
            int p = Integer.parseInt(sc.nextLine());
            queue.addFirst(new EmergencyPatient(id, name, age, condition, p));
        } else {
            queue.add(new Patient(id, name, age, condition));
        }
        System.out.println("Đã thêm bệnh nhân.");
    }

    public void callNext() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }
        Patient p = queue.poll();
        System.out.println("Đang khám: ");
        p.showInfo();
        System.out.print("Nhập kết quả khám/thuốc: ");
        p.addHistory(sc.nextLine());
    }

    @Override
    public void display() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }
        for (Patient p : queue) p.showInfo();
    }

    @Override
    public void search() {
        System.out.print("Nhập ID hoặc tên: ");
        String key = sc.nextLine();
        for (Patient p : queue) {
            if (p.id.equalsIgnoreCase(key) || p.fullName.equalsIgnoreCase(key)) {
                p.showInfo();
                return;
            }
        }
        System.out.println("Không tìm thấy.");
    }

    @Override
    public void sort() {
        queue.sort(Comparator.comparingInt(o -> o.age));
        System.out.println("Đã sắp xếp theo tuổi.");
    }

    public void showHistory() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();
        for (Patient p : queue) {
            if (p.id.equalsIgnoreCase(id)) {
                p.showHistory();
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân.");
    }

    public void menu() {
        while (true) {
            System.out.println("\n1.Add  2.Call  3.Display  4.Search  5.Sort  6.History  0.Exit");
            System.out.print("Chọn: ");
            switch (sc.nextLine()) {
                case "1": add(); break;
                case "2": callNext(); break;
                case "3": display(); break;
                case "4": search(); break;
                case "5": sort(); break;
                case "6": showHistory(); break;
                case "0": return;
                default: System.out.println("Sai lựa chọn.");
            }
        }
    }
}

// ===== Main =====
public class BTTH {
    public static void main(String[] args) {
        new HospitalManagement().menu();
    }
}