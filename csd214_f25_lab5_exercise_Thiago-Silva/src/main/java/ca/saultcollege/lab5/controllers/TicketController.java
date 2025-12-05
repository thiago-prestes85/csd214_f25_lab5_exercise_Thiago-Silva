package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.TicketEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TicketController {

    @Autowired
    private TicketEntityRepository ticketRepository;

    /** Displays all ticket records inserted in the database. */
    @GetMapping("/tickets")
    public String getAllTickets(Model model) {

        // Fetch all TicketEntity rows
        var tickets = ticketRepository.findAll();

        // Add list to template
        model.addAttribute("tickets", tickets);

        // Load the view
        return "ticketList";
    }
}
