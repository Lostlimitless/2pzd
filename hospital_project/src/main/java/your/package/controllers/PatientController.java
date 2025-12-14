package your.package.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import your.package.model.Patient;

@Controller
@RequestMapping("/patient")
public class PatientController {
    @GetMapping("/edit")
    public String edit(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-edit";
    }
}
