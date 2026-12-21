package io.seats.seatingChart;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class SectionColorTest {

    @Test
    public void passesExtraConfigAsJsonString() {
        SeatingChartConfig config = new SeatingChartConfig()
                .setSectionColor((section, defaultColor, extraConfig) -> defaultColor);

        assertThat(config.toJson()).contains("Native.sectionColor(JSON.stringify(section), defaultColor, JSON.stringify(extraConfig))");
    }

    @Test
    public void sectionColorFunctionReceivesExtraConfig() {
        SeatingChartConfig config = new SeatingChartConfig()
                .setSectionColor((section, defaultColor, extraConfig) -> (String) extraConfig.get("color"));

        String color = new SeatingChartJavascriptInterface(config).sectionColor("{\"label\":\"A\"}", "red", "{\"color\":\"blue\"}");

        assertThat(color).isEqualTo("blue");
    }

    @Test
    public void sectionColorFunctionReceivesNullWithoutExtraConfig() {
        SeatingChartConfig config = new SeatingChartConfig()
                .setSectionColor((section, defaultColor, extraConfig) -> extraConfig == null ? defaultColor : "blue");

        String color = new SeatingChartJavascriptInterface(config).sectionColor("{\"label\":\"A\"}", "red", "null");

        assertThat(color).isEqualTo("red");
    }
}
