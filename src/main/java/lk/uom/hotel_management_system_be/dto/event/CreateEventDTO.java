package lk.uom.hotel_management_system_be.dto.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
public class CreateEventDTO {
    private String name;
    private String description;
    private Float perPersonPrice;
    private String imageUrl;
    private Long categoryId;
    private Long hallId;

    public CreateEventDTO() {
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

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getHallId() {
        return hallId;
    }

    public void setHallId(Long hallId) {
        this.hallId = hallId;
    }

    public CreateEventDTO(String name, String description, Float perPersonPrice, String imageUrl, Long categoryId, Long hallId) {
        this.name = name;
        this.description = description;
        this.perPersonPrice = perPersonPrice;
        this.imageUrl = imageUrl;
        this.categoryId = categoryId;
        this.hallId = hallId;


    }
}
