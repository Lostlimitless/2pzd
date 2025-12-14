package your.package.model;
import lombok.Data;

@Data
public class Procedure extends Treatment {
    private String description; // Описание процедуры
    private String procedureType; // Тип процедуры
}
