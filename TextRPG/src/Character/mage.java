package Character;

public class mage extends player{

    public mage(String name) {
        super(name, 70, 10, 1, 25);
    }

    @Override
    protected void skill(gameCharacter target) {
        System.out.println("마법 사용!");
        super.skill(target);

    }
}
