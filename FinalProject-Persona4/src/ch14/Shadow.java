package ch14;
/*
 * inherts the same stats and methods as the player. 
 * Except the SP, in the offical game, Shadow's typically
 * have no SP limit.
 */
public class Shadow extends BattleCharacter{
/* most shadows have weaknesses.
 * for this project, this Shadow has a weakness.
 */
private String weakness;
public Shadow(String name, int hp, int attack, int defence, String weakness) {
	super(name, hp, attack,defence);
	this.weakness = weakness;
}
public String getWeakness() {
	return weakness;
}
public void setWeakness(String weakness) {
	this.weakness = weakness;
}
public boolean isWeakTo(String element) {
	return weakness.equalsIgnoreCase(element);
	}
}