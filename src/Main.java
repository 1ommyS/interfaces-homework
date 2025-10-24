
public class Main {
    public static void main(String[] args) {

        MusicPlan musicPlan = new MusicPlan("1265", "МУЗЫКА", 435, 2, 14);
        musicPlan.activate();
        System.out.println("платеж за подписку в этом месяце составляет: " + musicPlan.monthlyCharge(1) + " денег");
        VideoPlan videoPlan = new VideoPlan("297", "Video", 345, 2);
        videoPlan.activate();
        videoPlan.pause(23, 27);
        videoPlan.pause(3, 6);
        System.out.printf("\nПлатеж за месяц с учетом пауз составляет: %.2f денег", videoPlan.monthlyCharge(30));
        System.out.println("\nдень на паузе? \n" + videoPlan.isPausedOn(4));
        videoPlan.addMember("Петя");
        videoPlan.addMember("Катя");
        videoPlan.addMember("Боря");
        videoPlan.addMember("Вася");
        videoPlan.removeMember("Петя");

        CloudPlan cloudPlan = new CloudPlan("23", "Cloud", 250, 3, 3, 50, 25);
        cloudPlan.activate();
        System.out.printf("Платеж за месяц с учетом дополнительных Tb составляет: %.2f денег", cloudPlan.monthlyCharge(2));

    }
}
