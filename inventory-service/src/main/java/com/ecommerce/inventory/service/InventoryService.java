package com.ecommerce.inventory.service;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public boolean checkAndDecrementStock(String productSku, Integer requestedQuantity) {
        Optional<Inventory> inventoryOpt = inventoryRepository.findByProductSku(productSku);
        
        if (inventoryOpt.isPresent()) {
            Inventory inventory = inventoryOpt.get();
            if (inventory.getAvailableQuantity() >= requestedQuantity) {
                inventory.setAvailableQuantity(inventory.getAvailableQuantity() - requestedQuantity);
                inventoryRepository.save(inventory);
                return true;
            }
        }
        
        return false;
    }
}
