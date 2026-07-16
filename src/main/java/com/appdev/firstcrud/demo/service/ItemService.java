package com.appdev.firstcrud.demo.service;

import java.util.List;
import java.util.NoSuchElementException;

import javax.naming.NameNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.firstcrud.demo.entity.ItemEntity;
import com.appdev.firstcrud.demo.repository.ItemRepository;

@Service
public class ItemService {
        @Autowired
        ItemRepository itemRepository;

		public ItemService(ItemRepository itemRepository) {
            this.itemRepository = itemRepository;
		}

        public ItemEntity postItem(ItemEntity itemEntity){
                return itemRepository.save(itemEntity);
        }

        public List<ItemEntity> getAllItems(){
                return itemRepository.findAll();
        }

        @SuppressWarnings("finally")
        public ItemEntity putItem(int itemId, ItemEntity newEntity){
            ItemEntity itemEntity = new ItemEntity();

            try {
                itemEntity = itemRepository.findById(itemId).get();
                itemEntity.setName(newEntity.getName());
                itemEntity.setUnit(newEntity.getUnit());
                itemEntity.setValue(newEntity.getValue());
            } catch (NoSuchElementException e){
                throw new NameNotFoundException("item " + itemId + " does not exist!");
            } finally {
                return itemRepository.save(itemEntity);
            }
        }
        

        public String deleteItem(int id){
            String message = "";
            if(itemRepository.findById(id).get() != null){
                itemRepository.deleteById(id);
                message = "Item " + id + " is successfully deleted!";
            } else {
                message = id + "does not exist!";
            }

            return message;
        }
    

}
