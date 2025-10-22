public class Main {
    public static void main(String[] args) {
        MusicPlan plan1 = new MusicPlan("Dinar", "d", 400,
                4, true, 14);

        System.out.println(plan1.monthlyCharge(20) + " Рублей");

        System.out.println(plan1.isInTrial(13));

        VideoPlan plan2 = new VideoPlan("Dinar", "d", 600,
                4, true, 4, new String[10], new PauseWindow[]{new PauseWindow(4,5), new PauseWindow(6,10), new PauseWindow(13,19),new PauseWindow(22,24),
        new PauseWindow(27,29)});



        plan2.addMember("Dinar");
        plan2.addMember("Dinar1");
        plan2.addMember("Dinar2");
        plan2.addMember("Dinar3");
        plan2.addMember("Dinar4");
        plan2.addMember("Dinar6");

        plan2.addMember("Dinar5");


        System.out.println(plan2);

        System.out.println(plan1.activate());

        System.out.println(plan2.isPausedOn(20));

        System.out.println(plan2.monthlyCharge(20) + " Рублей");

        CloudPlan plan3 = new CloudPlan("Dinar", "123", 200,4,true,100,50,10);

        System.out.println(plan3.monthlyCharge(30) + " Рублей");

        System.out.println(plan3.activate());

        System.out.println(plan3.cancel());

        System.out.println(plan3.price());

        plan2.pause(4,5);

    }
}