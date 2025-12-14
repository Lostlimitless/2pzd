package your.package.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import your.package.model.*;

@Controller
@RequestMapping("/treatment")
public class TreatmentController {
    @GetMapping("/procedure/edit")
    public String editProcedure(Model model) {
        model.addAttribute("procedure", new Procedure());
        return "procedure-edit";
    }

    @GetMapping("/medication/edit")
    public String editMedication(Model model) {
        model.addAttribute("medication", new MedicationTherapy());
        return "medication-edit";
    }

    @GetMapping("/surgery/edit")
    public String editSurgery(Model model) {
        model.addAttribute("surgery", new Surgery());
        return "surgery-edit";
    }
}
