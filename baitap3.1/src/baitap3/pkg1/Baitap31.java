/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitap3.pkg1;

import java.util.Scanner;

class Student {
    String id, name; double score;
    void input(Scanner sc) {
        System.out.print("Nhập ID: "); id = sc.next(); sc.nextLine();
        System.out.print("Nhập tên: "); name = sc.nextLine();
        System.out.print("Nhập điểm: "); score = sc.nextDouble();
    }
    void display() { System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score); }
}

class Rectangle {
    double length, width;
    void input(Scanner sc) {
        System.out.print("Nhập dài: "); length = sc.nextDouble();
        System.out.print("Nhập rộng: "); width = sc.nextDouble();
    }
    void display() { System.out.println("Length: " + length + " – Width: " + width); }
}

class Employee {
    String id, name; double salary;
    void input(Scanner sc) {
        System.out.print("Mã NV: "); id = sc.next(); sc.nextLine();
        System.out.print("Tên NV: "); name = sc.nextLine();
        System.out.print("Lương: "); salary = sc.nextDouble();
    }
    void display() { System.out.println("ID: " + id + " – Name: " + name + " – Salary: " + salary); }
}

class Circle {
    double radius;
    void input(Scanner sc) { System.out.print("Bán kính: "); radius = sc.nextDouble(); }
    void display() { System.out.println("Bán kính: " + radius + " - Diện tích: " + (Math.PI * radius * radius)); }
}

class BankAccount {
    String accountNumber, ownerName; double balance;
    void input(Scanner sc) {
        System.out.print("STK: "); accountNumber = sc.next(); sc.nextLine();
        System.out.print("Tên chủ thẻ: "); ownerName = sc.nextLine();
        System.out.print("Số dư: "); balance = sc.nextDouble();
    }
    void deposit(double amount) { balance += amount; } // THÊM DÒNG NÀY ĐỂ HẾT LỖI BÀI 5
    void display() { System.out.println("STK: " + accountNumber + " – Chủ TK: " + ownerName + " – Số dư: " + balance); }
}

class Product {
    String id, name; double price; int quantity;
    void input(Scanner sc) {
        System.out.print("Mã SP: "); id = sc.next(); sc.nextLine();
        System.out.print("Tên SP: "); name = sc.nextLine();
        System.out.print("Giá: "); price = sc.nextDouble();
        System.out.print("Số lượng: "); quantity = sc.nextInt();
    }
    void display() { System.out.println("id:" + id + " – Name: " + name + " – Price: " + price + " – Quantity: " + quantity); }
}

class Car {
    String model; int speed;
    void input(Scanner sc) {
        System.out.print("Model xe: "); model = sc.next();
        System.out.print("Tốc độ: "); speed = sc.nextInt();
    }

    void displayStatus() { System.out.println("mode: " + model + " – Speed: " + speed); }
}

class Book {
    String title; double price; int year;
    void input(Scanner sc) {
        sc.nextLine();
        System.out.print("Tiêu đề: "); title = sc.nextLine();
        System.out.print("Giá: "); price = sc.nextDouble();
        System.out.print("Năm: "); year = sc.nextInt();
    }
    void display() { System.out.println("Title: " + title + " – Price: " + price + " – Year: " + year); }
}

public class Baitap31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= MENU BÀI TẬP =========");
            System.out.println("1. Bài 1: Quản lý Sinh viên");
            System.out.println("2. Bài 2: Hình chữ nhật");
            System.out.println("3. Bài 3: Nhân viên & Thuế");
            System.out.println("4. Bài 4: Hình tròn");
            System.out.println("5. Bài 5: Tài khoản ngân hàng");
            System.out.println("6. Bài 6: Sản phẩm");
            System.out.println("7. Bài 7: Xe hơi");
            System.out.println("8. Bài 8: Quản lý Sách");
            System.out.println("0. Thoát chương trình");
            System.out.print("Mời bạn chọn bài (0-8): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Student s = new Student(); s.input(sc); s.display();
                    break;
                case 2:
                    Rectangle r = new Rectangle(); r.input(sc); r.display();
                    break;
                case 3:
                    Employee e = new Employee(); e.input(sc); e.display();
                    break;
                case 4:
                    Circle c = new Circle(); c.input(sc); c.display();
                    break;
                case 5:
                    BankAccount ba = new BankAccount(); ba.input(sc); 
                    System.out.print("Nhập số tiền muốn nạp thử: "); ba.deposit(sc.nextDouble());
                    ba.display();
                    break;
                case 6:
                    Product p = new Product(); p.input(sc); p.display();
                    break;
                case 7:
                    Car car = new Car(); car.input(sc); car.displayStatus();
                    break;
                case 8:
                    Book b = new Book(); b.input(sc); b.display();
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}