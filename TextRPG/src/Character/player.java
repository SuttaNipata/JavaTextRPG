package Character;

abstract class player extends gameCharacter {
    // 플레이어의 공통 추상 클래스 (플레이어만 가지는 상태와 행동들)
    private int exp;
    private int mana;
    private int potion = 3;

    protected void levelUp() {
        if (this.getLevel() == 1 && this.exp >= 10) {
            this.increaseLevel();
            System.out.println("레벨 " + this.getLevel() + "이 되었다!");
        } else if (this.getLevel() == 2 && this.exp >= 25) {
            this.increaseLevel();
            System.out.println("레벨 " + this.getLevel() + "이 되었다!");
        }
    }

    protected player(String name, int hp, int atkPower, int level, int mana) {
        super(name, hp, atkPower, level);
        this.mana = mana;
    }

    public int getExp() {
        return exp;
    }

    public int getMana() {
        return mana;
    }

    public int getInventory() {
        return potion;
    }

    public void usePotion() {
        if (potion > 0) {
            System.out.println("물약 사용!");
            potion--;
            super.heal();
            this.mana += 5;
        } else {
            System.out.println("물약이 다 떨어졌다!");
        }
    }

    public void getPotion() {
        this.potion++;
    }

    @Override
    protected void takeDamage(int atkPower) {
        super.takeDamage(atkPower);
        if (!isAlive()) {
            System.out.println(this.getName() + "이(가) 쓰러졌습니다..");
        }
    }

    protected void gettingExp(gameCharacter monster, int exp) {
        if (!monster.isAlive()) {
            this.exp += exp;
            System.out.println(exp + "의 경험치를 획득했다!");
            this.levelUp();
        }
    }

    protected void skill(gameCharacter target) {
        int manaCost = 5;
        if (this.mana < manaCost) {
            System.out.println("마나가 부족합니다!");
            return;
        }
        this.mana -= manaCost;
        int skillDamage = this.getAtkPower() * 2;
        super.attack(target, skillDamage);
    }
}