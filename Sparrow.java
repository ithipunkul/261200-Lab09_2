package oop.lsp;

public class Sparrow implements Flyable{
    /*
     * LSP COMMENT
       Sparrow substitutes for both flyable and moveable
       In conclude, Sparrow can move and fly.
     */

    @Override
    public void move() {
        System.out.println("Sparrow: I am hopping along the branches.");
    }
    @Override
    public void fly() {
        System.out.println("Sparrow: I am fluttering through the air.");
    }
}
