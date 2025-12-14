package your.package.model;
import lombok.Data;
import java.util.List;

@Data
public class TreatmentHistory {
    private String historyNumber; // Номер истории
    private List<Treatment> treatments; // Записи лечения
}
