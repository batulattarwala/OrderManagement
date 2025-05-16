package com.crio.mySqltest.Service;

import com.crio.mySqltest.model.GroceryItem;
import com.crio.mySqltest.repository.GroceryItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroceryItemService {
    private final GroceryItemRepository itemRepo;

    public GroceryItemService(GroceryItemRepository itemRepo) {
        this.itemRepo = itemRepo;
    }

    public List<GroceryItem> getAll() {
        return itemRepo.findAll();
    }

    public GroceryItem getById(Long id) {
        return itemRepo.findById(id).orElse(null);
    }

    public GroceryItem save(GroceryItem item) {
        return itemRepo.save(item);
    }

    public void delete(Long id) {
        itemRepo.deleteById(id);
    }
}


