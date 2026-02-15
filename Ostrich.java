package oop.lsp;

public class Ostrich implements Moveable{
    /*
      LSP COMMENT
      Ostrich substitutes for Moveable. It implements move()
      and it doesn't implements Flyable(), guaranteeing it will
       not pass into a method that excepts a flying bird.
     */
    @Override
    public void move() {
        System.out.println("Ostrich: I am sprinting very fast across the savanna.");
    }
}
