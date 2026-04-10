package org.example.session06.controller;

import org.example.session06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>(
            Arrays.asList(
                    new Book(1, "Hai van dam duoi bien", "ko nho ten", 200000),
                    new Book(2, "Nhung nguoi khon kho", "ko nho ten", 250000),
                    new Book(3, "Khong gia dinh", "Hector Malot", 300000),
                    new Book(4, "Hoang tu be", "ko nho ten", 150000)
            )
    );

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách sách");
        return "books";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        for (Book b : books) {
            if (b.getId() == id) {
                model.addAttribute("book", b);
                model.addAttribute("title", "Chi tiết sách");
                return "detail";
            }
        }
        return "redirect:/books";
    }
}