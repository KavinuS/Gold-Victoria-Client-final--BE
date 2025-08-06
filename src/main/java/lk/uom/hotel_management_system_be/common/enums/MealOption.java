package lk.uom.hotel_management_system_be.common.enums;

import lombok.Getter;

@Getter
public enum MealOption {
    STANDARD_MENU("STANDARD_MENU"),
    PREMIUM_MENU("PREMIUM_MENU"),
    DELUXE_MENU("DELUXE_MENU"),
    CUSTOM_MENU("CUSTOM_MENU");

    private final String mealOption;

    MealOption(String mealOption) {
        this.mealOption = mealOption;
    }
}
