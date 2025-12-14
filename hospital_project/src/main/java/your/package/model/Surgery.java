package your.package.model;
import lombok.Data;

@Data
public class Surgery extends Treatment {
    private String surgeryName; // Название операции
    private String anesthesiaType; // Вид анестезии
    private int durationMinutes; // Длительность
}
