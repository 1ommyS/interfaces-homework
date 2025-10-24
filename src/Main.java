//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CloudPlan cp = new CloudPlan("id", "2", 200, 30, true, 50, 40, 2);
        System.out.println(cp.monthlyCharge(1));

        VideoPlan vp = new VideoPlan("vid", "1", 200, 15, true);
        vp.pause(17, 20);
        System.out.println(vp.monthlyCharge(2));

        MusicPlan mp = new MusicPlan("music", "1", 200, 5, true, 20);
        System.out.println(mp.monthlyCharge(3));

    }
}