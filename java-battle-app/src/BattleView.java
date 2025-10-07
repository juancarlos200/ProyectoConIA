public class BattleView {
    public void displayBattleStatus(String playerStatus, String enemyStatus) {
        System.out.println("Player Status: " + playerStatus);
        System.out.println("Enemy Status: " + enemyStatus);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayVictoryMessage() {
        System.out.println("Congratulations! You have won the battle!");
    }

    public void displayDefeatMessage() {
        System.out.println("You have been defeated. Better luck next time!");
    }
}