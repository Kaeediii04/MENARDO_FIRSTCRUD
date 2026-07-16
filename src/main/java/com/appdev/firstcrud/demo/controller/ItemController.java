package com.appdev.firstcrud.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.appdev.firstcrud.demo.entity.ItemEntity;
import com.appdev.firstcrud.demo.service.ItemService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping(method = RequestMethod.GET, path="/item/api")
public class ItemController {
    @Autowired
    ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/printAuthor")
    public String printAuthor() {
        return "Leah V. Barbaso";
    }

    @PostMapping("/postNewItem")
    public ItemEntity postItem(@RequestBody ItemEntity Item) {
        return itemService.postItem(Item);
    }

    @GetMapping("getAllItems")
    public List<ItemEntity> getAllItems(){
        return itemService.getAllItems();
    }

    @PutMapping("/putItem")
    public ItemEntity putItem(@RequestParam int id, @RequestBody ItemEntity newItemEntity) {
        return itemService.putItem(id, newItemEntity);
        
    }
    
    @DeleteMapping("/deleteItem/{id}")
    public String deleteItem(@PathVariable int id){
        return itemService.deleteItem(id);
    }
}
