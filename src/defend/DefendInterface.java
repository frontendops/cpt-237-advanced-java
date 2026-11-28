package defend;
public interface DefendInterface {
    default void defend() {
        baseBlock();
        heal(); // consumer implements extra damage based on class
        dagger();
    }

    void heal();// functional method

    static void dagger() {
    } // wizard uses dagger to deal 2 damage while defending

    static void baseBlock() { // private interface method
        System.out.println("Block 4 damage");
    }
}
