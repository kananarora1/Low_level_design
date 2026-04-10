package com.example.map;

/**
 * Map marker with extrinsic state (lat, lng, label).
 * Shares intrinsic state (MarkerStyle) via factory.
 */
public class MapMarker {

    private final double lat;
    private final double lng;
    private final String label;

    // Shared intrinsic state from factory
    private final MarkerStyle style;

    public MapMarker(double lat, double lng, String label, MarkerStyle style) {
        this.lat = lat;
        this.lng = lng;
        this.label = label;
        this.style = style;
    }

    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public String getLabel() { return label; }
    public MarkerStyle getStyle() { return style; }
}
