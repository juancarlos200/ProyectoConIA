public class Item {
    private String name;
    private int attack;
    private int turns;

    public Item(String name, int attack, int turns) {
        this.name = name;
        this.attack = attack;
        this.turns = turns;
    }

    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }

    public int getTurns() {
        return turns;
    }

    public void useItem() {
        // Logic for using the item
    }

    public boolean isUsable() {
        // Logic to check if the item can still be used
        return turns > 0;
    }

    public void decrementTurns() {
        if (turns > 0) {
            turns--;
        }
    }
}