package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.DiscMagEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DiscMagController {

    @Autowired
    private DiscMagEntityRepository discMagRepository;

    /**
     * Displays a list of all DiscMag items in the database.
     */
    @GetMapping("/discmags")
    public String getAllDiscMags(Model model) {

        // Fetch all DiscMagEntity rows
        var discMags = discMagRepository.findAll();

        // Make available to Thymeleaf template
        model.addAttribute("discMags", discMags);

        // Render template
        return "discMagList";
    }
}
