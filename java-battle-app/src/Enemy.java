public class Enemy {
    private String name;
    private int health;
    private int attack;

    public Enemy(String name, int health, int attack) {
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

    public void attackPlayer(Player player) {
        player.setHealth(player.getHealth() - this.attack);
    }

    public boolean isDefeated() {
        return this.health <= 0;
    }
}