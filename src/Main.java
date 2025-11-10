import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n1- Görev Ekle");
            System.out.println("2- Görevleri Listele");
            System.out.println("3- Görevi Tamamla");
            System.out.println("0- Çıkış");
            System.out.print("Seçim: ");

            int sec = input.nextInt();
            input.nextLine();

            if (sec == 1) {
                System.out.print("Görev adı: ");
                String title = input.nextLine();
                manager.addTask(title);

            } else if (sec == 2) {
                manager.listTasks();

            } else if (sec == 3) {
                System.out.print("Tamamlanan görev numarası: ");
                int num = input.nextInt();
                manager.markDone(num - 1);

            } else if (sec == 0) {
                break;
            }
        }
    }
}
