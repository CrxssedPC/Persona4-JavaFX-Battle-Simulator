package ch14;
//This is a test class.

public class BattleTest {

    public static void main(String[] args) {
    	//Protagonist's canon name in P4 is Yu Narukami
        Player player = new Player("Yu", 100, 20, 5, 50);
        //Shadow's name
        Shadow shadow = new Shadow(
            "Slipping Hablerie", 150, 15, 5, "Electric"
        );

        BattleManager battle =
            new BattleManager(player, shadow);

        System.out.println("Battle Start!");
        System.out.println();

        // First turn
        System.out.println(battle.useSkill("Tarukaja"));
        System.out.println();

        // Second turn
        System.out.println(battle.useSkill("Zio"));
        System.out.println();

        // Extra action
        System.out.println(battle.useSkill("Cleave"));
        System.out.println();

        // Display remaining statistics
        System.out.println("Player HP: " + player.getHp());
        System.out.println("Player SP: " + player.getPlayerSP());
        System.out.println("Shadow HP: " + shadow.getHp());
    }
}