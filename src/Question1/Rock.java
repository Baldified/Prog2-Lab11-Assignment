package Question1;

abstract class Rock implements Tossable {

    @Override
    public void toss() {
        System.out.println("Swoosh");
    }
}