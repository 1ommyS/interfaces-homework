//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MusicPlan music = new MusicPlan("123", "подписка на музыку", 230, 7, true, 15);
//        плата за месяц
//        System.out.println(music.monthlyCharge(6));

        VideoPlan video = new VideoPlan("1234", "подписка на видео", 400, 15, true);
//        плата за месяц
        System.out.println(video.monthlyCharge(10));
//        задаем новый период паузы
        video.pause(20, 30);

//        проверяем попадет ли число в паузу
        System.out.println(video.isPausedOn(25));

//        добавляем полователя;
        video.addMember("Галина");
//        проверяем пользователей
        System.out.println(video.getMembers());

//        удаляем пользователя
        video.removeMember("Борис");
        video.removeMember("Борис");

//        проверяем пользователей
//        System.out.println(video.getMembers());

        CloudPlan plan = new CloudPlan("12345","подписка на диск",  100123, 12, true, 60);
//        Вывод стоимости
        System.out.println(plan.monthlyCharge(5));
    }
}