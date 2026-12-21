package io.seats.seatingChart;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class StyleTest {

    @Test
    public void chartConfigContainsRoundCornersAndSquareButtons() {
        Style style = new Style().setCornerRadius(CornerRadius.ROUND).setButtonShape(ButtonShape.SQUARE);

        assertThat(new SeatingChartConfig().setStyle(style).toJson())
                .contains("\"style\":{\"cornerRadius\":\"round\",\"buttonShape\":\"square\"}");
    }

    @Test
    public void chartConfigContainsSquareCornersAndRoundButtons() {
        Style style = new Style().setCornerRadius(CornerRadius.SQUARE).setButtonShape(ButtonShape.ROUND);

        assertThat(new SeatingChartConfig().setStyle(style).toJson())
                .contains("\"style\":{\"cornerRadius\":\"square\",\"buttonShape\":\"round\"}");
    }
}
