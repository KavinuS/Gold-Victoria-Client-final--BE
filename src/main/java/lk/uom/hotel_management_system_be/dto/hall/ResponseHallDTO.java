package lk.uom.hotel_management_system_be.dto.hall;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResponseHallDTO {
    private Long id;
    private String name;
    private String description;
    private Integer capacity;
    private String imageUrl;

    public ResponseHallDTO() {
    }

    public ResponseHallDTO(Long id, String name, String description, Integer capacity, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.capacity = capacity;
        this.imageUrl = imageUrl;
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

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
