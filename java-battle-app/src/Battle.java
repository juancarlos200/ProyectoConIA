public class Battle {
    private Player player;
    private Enemy enemy;
    private boolean turn;

    public Battle(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        this.turn = true; // Player starts first
    }

    public void playerAttack() {
        // Logic for player attacking the enemy
        enemy.takeDamage(player.getAttack());
        turn = false; // Switch turn to enemy
    }

    public void enemyAttack() {
        // Logic for enemy attacking the player
        player.takeDamage(enemy.getAttack());
        turn = true; // Switch turn to player
    }

    public boolean isPlayerTurn() {
        return turn;
    }

    public boolean isBattleOver() {
        return player.getHealth() <= 0 || enemy.getHealth() <= 0;
    }

    public Player getPlayer() {
        return player;
    }

    public Enemy getEnemy() {
        return enemy;
    }
}