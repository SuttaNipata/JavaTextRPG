package Character;

public class monster extends gameCharacter {

    public monster(String name, int hp, int atkPower, int level) {
        super(name, hp, atkPower, level);
    }

    @Override
    protected void takeDamage(int atkPower) {
        super.takeDamage(atkPower);
        if (!isAlive()) {
            System.out.println(super.getName() + "이(가) 쓰러졌다!");
        }
    }
}