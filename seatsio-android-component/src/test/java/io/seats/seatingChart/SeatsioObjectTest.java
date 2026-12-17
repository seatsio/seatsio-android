package io.seats.seatingChart;

import static org.assertj.core.api.Assertions.assertThat;
import static io.seats.utils.TestUtils.resource;

import org.junit.Test;

import java.util.Map;

import io.seats.SeatsioJavascriptInterface;

public class SeatsioObjectTest {

    @Test
    public void deserializesWheelchairSpaceType() {
        String json = resource("json/seatsio-object-with-wheelchair-space-type.json");
        SeatsioObject object = SeatsioJavascriptInterface.GSON.fromJson(json, SeatsioObject.class);

        assertThat(object.wheelchairSpaceType).isEqualTo(WheelchairSpaceType.WHEELCHAIR_ACCESSIBLE_SEAT);
    }

    @Test
    public void wheelchairSpaceTypeIsNullWhenAbsent() {
        String json = "{\"id\": \"A-1\", \"label\": \"A-1\", \"objectType\": \"seat\", \"labels\": {\"own\": \"1\", \"parent\": \"A\"}}";
        SeatsioObject object = SeatsioJavascriptInterface.GSON.fromJson(json, SeatsioObject.class);

        assertThat(object.wheelchairSpaceType).isNull();
    }

    @Test
    public void deserializesPriceModifier() {
        SeatsioObject object = objectWith("\"priceModifier\": {\"key\": \"aisle\", \"name\": \"Aisle\", \"color\": \"#00AAFF\"}");

        assertThat(object.priceModifier.key).isEqualTo("aisle");
        assertThat(object.priceModifier.name).isEqualTo("Aisle");
        assertThat(object.priceModifier.color).isEqualTo("#00AAFF");
    }

    @Test
    public void deserializesDataPerEvent() {
        SeatsioObject object = objectWith("\"dataPerEvent\": {\"event1\": {\"status\": \"booked\", \"extraData\": {\"userId\": \"123\"}}, \"event2\": {\"status\": \"free\"}}");

        assertThat(object.dataPerEvent.get("event1")).isEqualTo(Map.of("status", "booked", "extraData", Map.of("userId", "123")));
        assertThat(object.dataPerEvent.get("event2")).isEqualTo(Map.of("status", "free"));
    }

    @Test
    public void deserializesDataPerEventOfAnArea() {
        SeatsioObject object = objectWith("\"dataPerEvent\": {\"event1\": {\"status\": \"booked\", \"numBooked\": 5, \"holds\": {\"tokenHash1\": {\"NO_TICKET_TYPE\": 4}}}}");

        assertThat(object.dataPerEvent.get("event1")).isEqualTo(Map.of("status", "booked", "numBooked", 5.0, "holds", Map.of("tokenHash1", Map.of("NO_TICKET_TYPE", 4.0))));
    }

    @Test
    public void deserializesEntranceAndZone() {
        SeatsioObject object = objectWith("\"entrance\": \"Gate 1\", \"zone\": \"Finish line\"");

        assertThat(object.entrance).isEqualTo("Gate 1");
        assertThat(object.zone).isEqualTo("Finish line");
    }

    @Test
    public void entranceAndZoneCanBeNull() {
        SeatsioObject object = objectWith("\"entrance\": null, \"zone\": null");

        assertThat(object.entrance).isNull();
        assertThat(object.zone).isNull();
    }

    @Test
    public void deserializesSeasonStatusOverriddenQuantity() {
        SeatsioObject object = objectWith("\"seasonStatusOverriddenQuantity\": 2");

        assertThat(object.seasonStatusOverriddenQuantity).isEqualTo(2);
    }

    @Test
    public void deserializesViewFromSeatUrl() {
        SeatsioObject object = objectWith("\"viewFromSeatUrl\": \"https://example.com/view.jpg\"");

        assertThat(object.viewFromSeatUrl).isEqualTo("https://example.com/view.jpg");
    }

    @Test
    public void deserializesAreaTypeAndLabelShown() {
        SeatsioObject object = objectWith("\"areaType\": \"variableOccupancy\", \"labelShown\": false");

        assertThat(object.areaType).isEqualTo("variableOccupancy");
        assertThat(object.labelShown).isFalse();
    }

    @Test
    public void deserializesTableType() {
        SeatsioObject object = objectWith("\"tableType\": \"bookByTable\"");

        assertThat(object.tableType).isEqualTo("bookByTable");
    }

    private static SeatsioObject objectWith(String properties) {
        String json = "{\"id\": \"A-1\", \"label\": \"A-1\", \"objectType\": \"seat\", \"labels\": {\"own\": \"1\", \"parent\": \"A\"}, " + properties + "}";
        return SeatsioJavascriptInterface.GSON.fromJson(json, SeatsioObject.class);
    }
}
