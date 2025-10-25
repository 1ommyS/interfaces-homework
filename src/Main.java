public class Main {
    public static void main(String[] args) {
        int month = 2;

        VideoPlan vplan = new VideoPlan("", "", 1000, 1, month, true);
        MusicPlan mplan = new MusicPlan("", "", 500, 2, month, true, 10);
        CloudPlan cplan = new CloudPlan("", "", 100, 3, month, true, 4);
        CloudPlan cplanInactive = new CloudPlan("", "", 99999, 1, 1, false, 99);

        //VideoPlan, подписка с 1 го числа, 2 го месяца
        vplan.addMember("Мамуся");
        vplan.pause(1, 3);
        vplan.pause(4, 6);
        vplan.removeMember("Я");
        System.out.print("приостановлен 3 го: " + vplan.isPausedOn(3) + "\n");
        System.out.print("приостановлен 6 го: " + vplan.isPausedOn(6) + "\n");
        System.out.print("приостановлен 7 го: " + vplan.isPausedOn(7) + "\n");
        System.out.print("monthlyCharge: " + vplan.monthlyCharge(25, month) + "\n");
        System.out.print(vplan.toString() + "\n" + "\n");

        //MusicPlan, подписка с 2 го числа, 2 го месяца
        System.out.print("trial активен 12 го: " + mplan.isInTrial(12) + "\n");
        System.out.print("monthlyCharge: " + mplan.monthlyCharge(12, month) + "\n");
        System.out.print("trial активен 13 го: " + mplan.isInTrial(13) + "\n");
        System.out.print("monthlyCharge: " + mplan.monthlyCharge(13, month) + "\n");
        System.out.print(mplan.toString() + "\n" + "\n");

        //CloudPlan, подписка с 3 го числа, 2 го месяца
        System.out.print("monthlyCharge: " + cplan.monthlyCharge(4, month) + "\n");
        System.out.print(cplan.toString() + "\n" + "\n");

        //CloudPlan inactive
        System.out.print("cplanInactive monthlyCharge: " + cplanInactive.monthlyCharge(28, month) + "\n");
        System.out.print(cplanInactive.toString() + "\n" + "\n");
    }
}
