/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas3OOP;

/**
 *
 * @author faza
 */
public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(7);
        Shape rectangle = new Rectangle(5, 10);

        Drawable d1 = (Drawable) circle;
        Drawable d2 = (Drawable) rectangle;

        System.out.println("Luas Circle: " + circle.getArea());
        d1.draw();

        System.out.println("Luas Rectangle: " + rectangle.getArea());
        d2.draw();
    }
}
