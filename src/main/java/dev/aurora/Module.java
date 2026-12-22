package dev.aurora;

public enum Module {
    WATERMARK("Watermark", "HUD", true),
    ARRAY_LIST("ArrayList", "HUD", true),
    COORDS("Coordinates", "HUD", true),
    ARMOR("ArmorHUD", "HUD", true),
    POTIONS("Potions", "HUD", true),
    TARGET("TargetHUD", "Visuals", true),
    KEYSTROKES("Keystrokes", "Visuals", false),
    CROSSHAIR("CrosshairDot", "Visuals", false),
    SPRINT("AutoSprint", "Movement", false);

    public final String title;
    public final String category;
    public boolean enabled;

    Module(String title, String category, boolean enabled) {
        this.title = title;
        this.category = category;
        this.enabled = enabled;
    }
}
