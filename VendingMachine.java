public class VendingMachine {

    private int cokeCans = 0;
    private int drPepperCans = 0;
    private int capacity = 0;
    private int dollarsTaken = 0;
    private int spriteCans = 0;

    public VendingMachine(int capacity) {
        this.capacity = capacity;
    }
    
    public void restock(int cokeCans, int drPepperCans, int spriteCans) {
        if (this.cokeCans + this.drPepperCans + this.spriteCans +
                cokeCans + drPepperCans +spriteCans> capacity) {
            System.out.println("Restock failed! Too many cans!");
            return;
        }
        this.cokeCans += cokeCans;
        this.drPepperCans += drPepperCans;
        this.spriteCans += spriteCans;
    }

    private boolean dollarIsUsed(Dollar dollar) {
        if (dollar.shredded()) {
            System.out.println("That dollar's already used!");
            return true;
        }
        return false;
    }

    public DrPepper buyDrPepper(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (drPepperCans <= 0) {
            System.out.println("There are no Dr Pepper cans remaining!");
            return null;
        }

        dollar.shred();
        drPepperCans -= 1;
        dollarsTaken += 1;
        return new DrPepper();
    }

    public Coke buyCoke(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (cokeCans <= 0) {
            System.out.println("There are no cans of Coke remaining!");
            return null;
        }

        dollar.shred();
        cokeCans -= 1;
        dollarsTaken += 1;
        return new Coke();
    }
         public Sprite buySprite(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (spriteCans <= 0) {
            System.out.println("There are no cans of Sprite remaining!");
            return null;
        }

        dollar.shred();
        spriteCans -= 1;
        dollarsTaken += 1;
        return new Sprite();
    }
    @Override
    public String toString() {
        return String.format(
            "VendingMachine with %d cans of Dr. Pepper, " +
            "%d cans of Coca-Cola, and a capacity of %d.\n" +
            "It has shredded %d dollars.",
                drPepperCans, cokeCans, capacity, dollarsTaken);
    }
}
