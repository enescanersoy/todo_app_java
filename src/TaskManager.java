import java.util.ArrayList;
import java.util.List;
    public class TaskManager {
        private List<Task> tasks = new ArrayList<>();

        public void addTask(String title) {
            tasks.add(new Task(title));
        }

        public void listTasks() {
            if (tasks.isEmpty()) {
                System.out.println("Henüz görev yok.");
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task t = tasks.get(i);
                    System.out.println((i+1) + ". " + t.getTitle() + (t.isDone() ? " ✅" : ""));
                }
            }
        }

        public void markDone(int index) {
            if (index >= 0 && index < tasks.size()) {
                tasks.get(index).markDone();
            }
        }
    }


