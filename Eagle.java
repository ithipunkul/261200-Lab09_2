package oop.lsp;

public class Eagle implements Flyable{
    /*
     * LSP COMMENT
       Eagle substitutes for both flyable and moveable
       In conclude, Eagle can move and fly.
     */
    @Override
    public void move() {
        System.out.println("Eagle: I am walking on the mountain edge.");
    }
    @Override
    public void fly() {
        System.out.println("Eagle: I am soaring high in the sky.");
    }
}
