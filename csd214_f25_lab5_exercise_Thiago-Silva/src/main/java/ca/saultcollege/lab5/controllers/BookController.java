package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.entities.BookEntity;
import ca.saultcollege.lab5.repositories.BookEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookEntityRepository bookRepository;

    /** Displays the list of all books.*/
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        return "bookList"; // loads bookList.html
    }

    /** Shows an empty form to create a new book.*/
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new BookEntity());
        return "bookForm"; // loads bookForm.html
    }

    /*** Saves a new or edited book:
     * If id is null -> INSERT - * If id exists -> UPDATE */

    @PostMapping("/save")
    public String saveBook(@ModelAttribute BookEntity book) {

        // Ensure Product.name matches the title for inheritance consistency
        if (book.getTitle() != null) {

        }

        bookRepository.save(book);

        // Redirect prevents duplicate submissions
        return "redirect:/books";
    }

    /** Loads an edit form for an existing book. */
    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Book ID: " + id));

        model.addAttribute("book", book);
        return "bookForm";
    }

    /** Deletes a book by ID. */
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }
}
