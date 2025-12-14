package your.package.model;
import lombok.Data;

@Data
public class MedicationTherapy extends Treatment {
    private String medicineName; // Название лекарства
    private String dosage; // Дозировка
    private String schedule; // Схема приема
}
