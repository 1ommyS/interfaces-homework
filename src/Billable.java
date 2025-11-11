
public interface Billable {
    float monthlyCharge(int forMonth); // расчёт списания за месяц (с учётом статуса/скидок)
}