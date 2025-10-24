package com.example.demo.controllerclasess;

import com.example.demo.entities.Book;
import com.example.demo.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // Show add-book page with list -> GET /books/add
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        return "add-book"; // templates/add-book.html
    }

    // Save book -> POST /books/save
    @PostMapping("/save")
    public String saveBook(@RequestParam String title, @RequestParam String author) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        bookRepository.save(book);
        return "redirect:/books/add";
    }

    // optional delete book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "redirect:/books/add";
    }

    // If someone hits /books (no path) redirect to add page
    @GetMapping
    public String booksRoot() {
        return "redirect:/books/add";
    }
}
