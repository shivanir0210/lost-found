package com.example.LF.service;

import com.example.LF.model.Item;
import com.example.LF.Repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository repo;

    public List<Item> getAllItems() {
        return repo.findAll();
    }

    public void saveItem(Item item) {
        repo.save(item);
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }
}
