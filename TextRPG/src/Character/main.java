package Character;

import java.util.Random;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("원하는 직업을 선택하세요. [1]:전사 [2]:마법사 ");
        player player = null;
        while(true){
            int job = scanner.nextInt();
            scanner.nextLine();
            if(job == 1){
                System.out.print("직업: 전사, 이름을 입력하세요.: ");
                player = new warrior(scanner.nextLine());
                break;
            } else if (job == 2) {
                System.out.print("직업: 마법사, 이름을 입력하세요.: ");
                player = new mage(scanner.nextLine());
                break;
            }
        }

        monster[] monsters = {
                new monster("슬라임", 30, 8, 1),
                new monster("늑대", 50, 12, 2),
                new monster("해골", 75, 16, 3)
        };
        int[] expRewards = {15, 25, 40};

        for (int i = 0; i < monsters.length; i++) {
            if (!player.isAlive()) {
                break;
            }

            monster currentMonster = monsters[i];
            System.out.println("\n=== [" + currentMonster.getName() + " (Lv." + currentMonster.getLevel() + ")] 등장! ===");

            while (player.isAlive() && currentMonster.isAlive()) {
                System.out.println("\n[" + player.getName() + " (Lv." + player.getLevel() + ")] "
                        + "HP: " + player.getHp() + "/" + player.getMaxHp()
                        + " | MP: " + player.getMana()
                        + " | 물약: " + player.getInventory() + "개");
                System.out.println("[" + currentMonster.getName() + " (Lv." + currentMonster.getLevel() + ")] "
                        + "HP: " + currentMonster.getHp() + "/" + currentMonster.getMaxHp());

                System.out.println("[1]: 일반 공격 [2]: 스킬 사용 [3]: 포션 사용");
                String nextMove = scanner.nextLine();

                if (nextMove.equals("1")) {
                    player.attack(currentMonster, player.getAtkPower());
                } else if (nextMove.equals("2")) {
                    player.skill(currentMonster);
                } else if (nextMove.equals("3")) {
                    player.usePotion();
                } else {
                    System.out.println("잘못 행동하여 아무것도 못했다!");
                }

                if (currentMonster.isAlive()) {
                    currentMonster.attack(player, currentMonster.getAtkPower());
                }
            }

            if (!currentMonster.isAlive()) {
                player.gettingExp(currentMonster, expRewards[i]);
                if (random.nextInt(100) < 40) {
                    player.getPotion();
                    System.out.println("물약을 획득했다!");
                }
            }
        }

        if (player.isAlive()) {
            System.out.println("\n모든 몬스터를 물리치고 승리했습니다!");
        } else {
            System.out.println("게임 오버");}


        scanner.close();
    }
}