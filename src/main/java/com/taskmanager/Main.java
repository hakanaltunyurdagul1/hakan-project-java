package com.taskmanager;

public class Main {

    public static void main(String[] args) {

        // Task'lar oluşturuluyor
        Task task1 = new Task("Java OOP çalış", "Interface ve class tekrarı");
        Task task2 = new Task("Git commit at", "Projeye yeni özellik ekle");

        // Bir tanesi tamamlanıyor
        task1.complete();

        // Project oluşturuluyor
        Project project = new Project("Final Projesi");

        // Task'lar projeye ekleniyor
        project.addTask(task1);
        project.addTask(task2);

        // Çıktılar
        System.out.println("Proje adı: " + project.getName());
        System.out.println("Task 1 tamamlandı mı? " + task1.isCompleted());
        System.out.println("Task 2 tamamlandı mı? " + task2.isCompleted());
        System.out.println("Proje tamamlandı mı? " + project.isCompleted());
    }
}
