
package ch14;
//This manages the battle's mechanics.
public class BattleManager {
private Player player;
private Shadow shadow;
private boolean oneMore;
private int turn;

public BattleManager(Player player, Shadow shadow) {
	this.player = player;
	this.shadow = shadow;
	oneMore = false;
	turn = 1;
}
//Each character gets a turn.
public int getTurn() {
	return turn;
}

public void setTurn(int turn) {
	this.turn = turn;
}

public boolean isOneMore() {
	return oneMore;
}

public void setOneMore(boolean oneMore) {
	this.oneMore = oneMore;
}
public String useSkill(String skill) {
	//Checks if the battle is still running
	 if (player.isDefeated() || shadow.isDefeated()) {
         return "The battle is already over.";
     }
	 if (skill == null) {
         return "Invalid skill.";
     }
	 Persona persona = player.getPersona();
     String result = "";
     boolean weaknessHit = false;
  // Defense boost
     if (skill.equalsIgnoreCase("Rakukaja")) {

    	    if (!persona.useRakukaja(player)) {
    	        return "Not enough SP for Rakukaja!";
    	    }

    	    result = "Yu's defense increased for 3 enemy attacks!";
    	}
     // Physical attack
     else if (skill.equalsIgnoreCase("Cleave")) {

         int damage = persona.useCleave(player, shadow);

         if (damage == -1) {
             return "Not enough HP for Cleave!";
         }

         result = "Cleave dealt " + damage + " damage!";

     }
     // Electric attack
     else if (skill.equalsIgnoreCase("Zio")) {

         int damage = persona.useZio(player, shadow);

         if (damage == -1) {
             return "Not enough SP for Zio!";
         }

         result = "Zio dealt " + damage + " damage!";
         if (shadow.isWeakTo("Electric")) {
             weaknessHit = true;
         }

     }
     else {
         return "Invalid skill.";
     }
  // Check for victory
     if (shadow.isDefeated()) {
         oneMore = false;
         return result + "\nShadow defeated! YOU WIN!";
     }

     // Finish the extra action
     if (oneMore) {
         oneMore = false;
         return result + "\n" + shadowAttack();
     }

     // Grant an extra action
     if (weaknessHit) {
         //oneMore runs when a shadow's weakness is hit
         oneMore = true;
         return result + "\nWeakness hit! ONE MORE!";
     }
     return result + "\n" + shadowAttack();
}

private String shadowAttack() {

    int damage = player.takeDamage(shadow.getAttack());

    String result = shadow.getName()
            + " attacked for " + damage + " damage!";
    //Check for defeat
    if (player.isDefeated()) {
        return result + "\nYOU LOSE!";
    }

    turn++;
    return result;
}
}