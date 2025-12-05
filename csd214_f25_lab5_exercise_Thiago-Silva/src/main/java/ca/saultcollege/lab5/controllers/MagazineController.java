package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.entities.MagazineEntity;
import ca.saultcollege.lab5.repositories.MagazineEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MagazineController {

    @Autowired
    private MagazineEntityRepository magazineRepository;

    /** Displays a list of all magazines stored in the database. */
    @GetMapping("/magazines")
    public String getAllMagazines(Model model) {

        // Fetch all MagazineEntity rows from the database
        var magazines = magazineRepository.findAll();

        // Add the list to the model so Thymeleaf can access it
        model.addAttribute("magazines", magazines);

        // Return the logical name of the template
        return "magazineList";
    }
}
