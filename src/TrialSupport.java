import java.time.LocalDate;

// интерфейс для подписок с пробным периодом
public interface TrialSupport {
    int trialDays();
    boolean isInTrial(int checkDate);
}
