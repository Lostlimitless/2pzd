package your.package.model;
import lombok.Data;

@Data
public abstract class Treatment {
    private String date; // Дата
    private String diagnosis; // Диагноз
    private String doctor; // Ответственный врач
}
