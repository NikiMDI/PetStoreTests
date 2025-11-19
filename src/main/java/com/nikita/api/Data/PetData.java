package com.nikita.api.Data;

import com.nikita.api.Models.PetModel;

import java.util.List;

public class PetData {
    public static PetModel basePet(int id, PetModel.Category category, String name, List<String> photoUrls, List<PetModel.Tag> tags, String status) {
        PetModel pet = new PetModel();
        pet.setId(id);
        pet.setCategory(category);
        pet.setName(name);
        pet.setPhotoUrls(photoUrls);
        pet.setTags(tags);
        pet.setStatus(status);
        return pet;
    }
}
