package io.seats.seatingChart;

import com.google.gson.annotations.Expose;

public class Style {

    @Expose
    public Font font;

    @Expose
    public CornerRadius cornerRadius;

    @Expose
    public ButtonShape buttonShape;

    public Style setFont(Font font) {
        this.font = font;
        return this;
    }

    public Style setCornerRadius(CornerRadius cornerRadius) {
        this.cornerRadius = cornerRadius;
        return this;
    }

    public Style setButtonShape(ButtonShape buttonShape) {
        this.buttonShape = buttonShape;
        return this;
    }

}
