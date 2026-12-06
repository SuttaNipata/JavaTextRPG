package Character;

abstract class gameCharacter {
    // 플레이어와 몬스터의 공통 상위 추상 클래스
    private String name;
    private int maxHp;
    private int hp;
    private int atkPower;
    private int level;
    protected boolean isAlive = true;

    public void attack(gameCharacter target, int atkPower) {
        System.out.println(this.getName()+"이(가) "+target.getName() + "을(를) " + atkPower + "만큼 공격");
        target.takeDamage(atkPower);
    }

    protected void increaseLevel() {
        level++;
        maxHp += 10;
        atkPower += 3;
    }

    protected gameCharacter(String name, int hp, int atkPower, int level) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.atkPower = atkPower;
        this.level = level;
    }

    protected void takeDamage(int atkPower) {
        if (hp > atkPower) {
            hp -= atkPower;
        } else {
            hp = 0;
            isAlive = false;
        }
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void heal() {
        if (maxHp - hp < 14) {
            hp = maxHp;
        } else {
            hp += 15;
        }
    }

    public String getName() {
        return name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getHp() {
        return hp;
    }

    public int getAtkPower() {
        return atkPower;
    }

    public int getLevel() {
        return level;
    }

}