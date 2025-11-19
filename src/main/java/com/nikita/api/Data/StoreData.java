package com.nikita.api.Data;

import com.nikita.api.Models.StoreModel;

public class StoreData {
    public static StoreModel baseStore(Integer id, Integer petId, Integer quantity, String shipDate, String status, Boolean complete){
        StoreModel store = new StoreModel();
        store.setId(id);
        store.setPetId(petId);
        store.setQuantity(quantity);
        store.setShipDate(shipDate);
        store.setStatus(status);
        store.setComplete(complete);
        return store;
    }
}
