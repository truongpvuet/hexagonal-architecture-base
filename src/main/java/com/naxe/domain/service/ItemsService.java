//package com.naxe.domain.service;
//
//import lombok.AllArgsConstructor;
//import org.springframework.stereotype.Service;
//import com.naxe.domain.model.Item;
//import com.naxe.domain.port.ItemsRepository;
//import com.naxe.domain.port.ItemsWebRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//@AllArgsConstructor
//public class ItemsService implements ItemsWebRepository {
//
//    private final ItemsRepository port;
//
//    @Override
//    public Optional<Item> read(Long id) {
//        return port.read(id);
//    }
//
//    @Override
//    public List<Item> read() {
//        return port.read();
//    }
//
//    @Override
//    public void create(Item item) {
//        if (item.getId() != null) {
//            throw new ItemIdAlreadySetException(item.getId());
//        }
//
//        port.create(item);
//    }
//
//    @Override
//    public void upsert(Long itemId, Item item) {
//        port.upsert(itemId, item);
//    }
//
//    @Override
//    public void delete(Long itemId) {
//        port.delete(itemId);
//    }
//
//}
