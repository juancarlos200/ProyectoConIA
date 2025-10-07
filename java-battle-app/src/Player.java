public class Player {
    private String name;
    private int health;
    private int attack;

    public Player(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }

    public void attackEnemy(Enemy enemy) {
        enemy.setHealth(enemy.getHealth() - this.attack);
    }

    public boolean isAlive() {
        return health > 0;
    }
}