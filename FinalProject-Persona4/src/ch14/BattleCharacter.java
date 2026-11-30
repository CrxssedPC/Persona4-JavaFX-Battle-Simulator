package ch14;

public class BattleCharacter {
private int hp;
private int maxHp;
private int attack;
private String name;
private int defence;

public BattleCharacter(String name, int hp, int attack, int defence) {
	this.name = name;
	this.attack = attack;
	this.defence = defence;
	this.hp = hp;
    this.maxHp = hp;

}

public int getHp() {
	return hp;
}

public void setHp(int hp) {
	this.hp = hp;
}

public int getMaxHp() {
	return maxHp;
}

public void setMaxHp(int maxHp) {
	this.maxHp = maxHp;
}

public int getAttack() {
	return attack;
}

public void setAttack(int attack) {
	this.attack = attack;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getDefence() {
	return defence;
}

public void setDefence(int defence) {
	this.defence = defence;
}
/* Calculates how much damage a character will receive.
 * Accounts character's defense, more specifically after 
 * a defense buff.
 * Subs that damage from their HP
 */
public int takeDamage(int power) {
	int damage = Math.max(1, power-defence);
	damage = Math.min(damage, hp);
	hp-= damage;
	return damage;
}
//Checks if the character is defeated. (Character's HP = 0)
public boolean isDefeated() {
	if(hp<=0) {
		return true;
	}
	return false;
}
//Checks if you have enough HP to use Cleave.
public boolean spendHp(int amount) {
    if (amount < 0 || amount >= hp) {
        return false;
    }

    hp -= amount;
    return true;
}
}