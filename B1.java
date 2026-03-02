import java.util.*;

class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    @Override
    public String toString() {
        return time + " - " + description;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
    }

    public EditAction undoEdit() {
        return history.isEmpty() ? null : history.pop();
    }

    public EditAction getLatestEdit() {
        return history.isEmpty() ? null : history.peek();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Không có lịch sử chỉnh sửa.");
            return;
        }
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}

public class B1 {
    public static void main(String[] args) {
        MedicalRecordHistory h = new MedicalRecordHistory();

        h.addEdit(new EditAction("Sửa chẩn đoán", "10:00"));
        h.addEdit(new EditAction("Thêm đơn thuốc", "10:05"));
        h.addEdit(new EditAction("Cập nhật kết quả xét nghiệm", "10:10"));

        System.out.println("Lịch sử:");
        h.displayHistory();

        System.out.println("\nChỉnh sửa gần nhất: " + h.getLatestEdit());

        System.out.println("\nUndo: " + h.undoEdit());

        System.out.println("\nLịch sử sau undo:");
        h.displayHistory();
    }
}