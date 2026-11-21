package com.ecommerce.sb_ecom.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// This Entity should be focus on how data is strucutured and stored in the database
// The data presented to the end user should be represented in DTO(Data Transfer Object)
// Separation of concern
//If a want to put a field called password, I would put in the model and not in the DTO;

@Entity(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;
    @NotBlank
    @Size(min=5,message = "Categoory name must contain at least 5 characters")
    private String categoryName;


}
