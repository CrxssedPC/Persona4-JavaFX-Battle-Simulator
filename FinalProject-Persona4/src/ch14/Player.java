package ch14;
//inherits stats from BattleCharacter
public class Player extends BattleCharacter{

//Player SP, used for Persona skills
private int playerSP;
//Max SP the player has
private int maxPlayerSP;
//The persona the character wields
private Persona persona;
/*
 * All arg constuctor. For this project,
 * the player wields the P4 Protagonist's persona, Izanagi.
 */
public Player(String name, int hp, int attack, int defence, int playerSP) {
	super(name,hp,attack,defence);
	this.playerSP = playerSP;
	this.maxPlayerSP = playerSP;
	this.persona = new Persona("Izanagi");
	
}
public int getPlayerSP() {
	return playerSP;
}

public void setPlayerSP(int playerSP) {
	this.playerSP = playerSP;
}

public int getMaxPlayerSP() {
	return maxPlayerSP;
}

public void setMaxPlayerSP(int maxPlayerSP) {
	this.maxPlayerSP = maxPlayerSP;
}
public Persona getPersona() {
    return persona;
}
/* if sp cost is more than what the player has, returns false
otherwise returns true
amount can't be negative to avoid adding sp to player.
(Basically, once the player's sp is no longer enough for the skill
the skill doesn't run.)
 */
public boolean useSp(int amount) {
	if(amount < 0 || amount > playerSP) {
		return false;
	}
	// sp cost subtracts from player's current sp amount.
	playerSP-=amount;
	return true;
}
//Defense Buff turns
private int defenseBuffHits = 0;
//When the Defense buff is added, its for 3 turns.
public void activateDefenseBuff() {
    defenseBuffHits = 3;
}
/*
 * When the player takes damage, it checks if the defense buff
 * is active.
 * If so, damage is reduced, otherwise regular damage is taken.
 */
@Override
public int takeDamage(int power) {

    if (defenseBuffHits > 0) {
        defenseBuffHits--;
        return super.takeDamage(power - 10);
    }

    return super.takeDamage(power);
}
}