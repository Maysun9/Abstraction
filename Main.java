package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("====== PRODUCT TEST ======");

        Product book = new Book("Harry Potter", 100.0, "J.K. Rowling");
        Product movie = new Movie("Highest 2 Lowest", 120.0, "Spike Lee");

        System.out.println("*** BOOK ***");
        System.out.println("Name: " + book.getName());
        System.out.println("Price: " + book.getPrice());
        System.out.println("Discounted Price: " + book.getDiscount());

        System.out.println("*** MOVIE ***");
        System.out.println("Name: " + movie.getName());
        System.out.println("Price: " + movie.getPrice());
        System.out.println("Discounted Price: " + movie.getDiscount());

        System.out.println("====== MOVE TEST ======");
        MovablePoint p = new MovablePoint(10, 30, 8, 2);
        System.out.println("move up  y+ ");
        p.moveUp();
        System.out.println("move down y-");
        p.moveDown();
        System.out.println("move left x-");
        p.MoveLeft();
        System.out.println("move right x+");
        p.moveRight();
    }
}