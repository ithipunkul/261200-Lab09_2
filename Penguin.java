package oop.lsp;

public class Penguin implements Moveable{
    /*
      LSP COMMENT
      Penguin substitutes for Moveable. It implements move()
      and it doesn't implements Flyable(), guaranteeing it will
       not pass into a method that excepts a flying bird.
     */
    @Override
    public void move() {
        System.out.println("Penguin: I am waddling and sliding on the ice.");
    }

}
