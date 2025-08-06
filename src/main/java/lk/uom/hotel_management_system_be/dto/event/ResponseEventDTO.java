package lk.uom.hotel_management_system_be.dto.event;

import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
public class ResponseEventDTO {
    private Long id;
    private String name;
    private String description;
    private Float perPersonPrice;
    private String imageUrl;
    private ResponseHallDTO hall;
    private ResponseCategoryDTO category;

    public ResponseEventDTO() {
    }

    public ResponseEventDTO(Long id, String name, String description, Float perPersonPrice, String imageUrl, ResponseHallDTO hall, ResponseCategoryDTO category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.perPersonPrice = perPersonPrice;
        this.imageUrl = imageUrl;
        this.hall = hall;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Float getPerPersonPrice() {
        return perPersonPrice;
    }

    public void setPerPersonPrice(Float perPersonPrice) {
        this.perPersonPrice = perPersonPrice;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public ResponseHallDTO getHall() {
        return hall;
    }

    public void setHall(ResponseHallDTO hall) {
        this.hall = hall;
    }

    public ResponseCategoryDTO getCategory() {
        return category;
    }

    public void setCategory(ResponseCategoryDTO category) {
        this.category = category;
    }
}
