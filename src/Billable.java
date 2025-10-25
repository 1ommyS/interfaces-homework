public interface Billable {
    //Делать расчет в месяце начала подписки
    float monthlyCharge(int subStatusUpdateDate, int forMonth);
}
