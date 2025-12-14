package your.package.model;
import lombok.Data;

@Data
public class Patient {
    private String fullName; // ФИО
    private String birthDate; // Дата рождения
    private String gender; // Пол
    private String contacts; // Контакты

    private MedicalRecord medicalRecord; // Медицинская карта
    private TreatmentHistory treatmentHistory; // История лечения
}
