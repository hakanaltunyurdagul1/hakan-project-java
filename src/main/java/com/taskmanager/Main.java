package com.taskmanager;

public class Main {

    public static void main(String[] args) {

        // Task'lar oluşturuluyor
        Task task1 = new Task("Java OOP çalış", "Interface ve class tekrarı");
        Task task2 = new Task("Git commit at", "Projeye yeni özellik ekle");

        // Deadline'lı Task oluşturuluyor
        TimedTask timedTask = new TimedTask(
                "Sunum hazırla",
                "Java proje sunumu",
                "20 Haziran 2026"
        );

        // Bir task tamamlanıyor
        task1.complete();

        // Project oluşturuluyor
        Project project = new Project("Final Projesi");

        // Task'lar projeye ekleniyor
        project.addTask(task1);
        project.addTask(task2);
        project.addTask(timedTask);

        // Çıktılar
        System.out.println("Proje adı: " + project.getName());
        System.out.println("Task 1 tamamlandı mı? " + task1.isCompleted());
        System.out.println("Task 2 tamamlandı mı? " + task2.isCompleted());
        System.out.println("TimedTask deadline: " + timedTask.getDeadline());
        System.out.println("Proje tamamlandı mı? " + project.isCompleted());
    }
}
