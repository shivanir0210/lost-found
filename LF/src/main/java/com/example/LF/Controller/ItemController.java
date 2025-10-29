package com.example.LF.Controller;

import com.example.LF.model.Item;
import com.example.LF.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

    @Autowired
    private ItemService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("item", new Item());
        return "add_item";
    }

    @PostMapping("/save")
    public String saveItem(@ModelAttribute("item") Item item) {
        service.saveItem(item);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String listItems(Model model) {
        model.addAttribute("items", service.getAllItems());
        return "list_items";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return "redirect:/list";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
