package entities;

public class Champion {
    private String name;
    private int life, attack, armor;

    public Champion(String name, int life, int attack, int armor){
        this.name = name;
        this.life = life;
        this.attack = attack;
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getLife() {
        return life;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void takeDamage(Champion other){
        int damage = Math.max(1, other.attack - this.armor);
        this.life = Math.max(0, this.life - damage);
    }

    public String status(){
        if(this.life == 0 ){
            return this.name + ": " + this.life + " de vida (morreu)";
        }
        return this.name + ": " + this.life + " de vida";
    }
}
