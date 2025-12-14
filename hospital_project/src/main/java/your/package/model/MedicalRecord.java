package your.package.model;
import lombok.Data;

@Data
public class MedicalRecord {
    private String recordNumber; // Номер карты
    private String insurancePolicy; // Страховой полис
    private String doctor; // Лечащий врач
    private String department; // Отделение
}
