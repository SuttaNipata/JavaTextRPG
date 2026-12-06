package Character;

public class warrior extends player {

    public warrior(String name) {
        super(name, 100, 10, 1, 10);
    }

    @Override
    protected void skill(gameCharacter target) {
        System.out.println("강타 사용!");
        super.skill(target);

    }
}