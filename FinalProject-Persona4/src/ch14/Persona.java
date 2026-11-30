package ch14;
/* for this project, the Persona will be Izanagi, 
 * the Persona first unlocked by the Protagonist.
 */

public class Persona {

    private String name;
    private int buffTurns;
//The player starts with no buffs.
    public Persona(String name) {
        this.name = name;
        buffTurns = 0;
    }
//returns Izanagi
    public String getName() {
        return name;
    }

   

    /* Rakukaja is support skill that increases the player's defense.
     * Rakukaja uses 8 SP
     * Checks if the player is alive and or has enough SP
     */
    public boolean useRakukaja(Player player) {

        if (player.isDefeated() || !player.useSp(8)) {
            return false;
        }
        //Activates the buff when the if statement passes.
        player.activateDefenseBuff();

        return true;
    }

    // Cleave is one target physical attack, uses HP.
    public int useCleave(Player player, Shadow shadow) {
    	/*
    	 * Checks if the player is alive or
    	 * the Shadow is alive
    	 */
        if (player.isDefeated() || shadow.isDefeated()) {
            return -1;
        }
        //Uses 5 HP, checks if there is enough HP
        if (!player.spendHp(5)) {
            return -1;
        }
        //Calculates the skill's power attack
        int power = player.getAttack() + 10;
        
        //Shadow takes damage.
        int damage = shadow.takeDamage(power);
        

        return damage;
    }

    /* Zio is a light one target electric damage skill. Uses SP.
     * Checks if the player is alive or the shadow is alive
     */
    public int useZio(Player player, Shadow shadow) {
        if (player.isDefeated() || shadow.isDefeated()) {
            return -1;
        }
        // Uses 4 SP and checks if player SP is enough.
        if (!player.useSp(4)) {
            return -1;
        }
        //Calculates the skill's power attack
        int power = player.getAttack() + 15;
        
        /*Checks if the Shadow is weak to Electric.
         * If so, damage is doubled
         */
        if (shadow.isWeakTo("Electric")) {
            power *= 2;
        }
        // Shadow takes damage
        int damage = shadow.takeDamage(power);
      

        return damage;
    }

    
    }