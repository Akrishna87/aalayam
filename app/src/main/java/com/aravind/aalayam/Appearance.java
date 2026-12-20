package com.aravind.aalayam;

/**
 * Pure appearance logic (v2.3), modelled on the theme system in Aravind's
 * Sievr app: a set of app "skins" (one accent colour recolours the whole
 * app), a background tint strength, light / dark / pure-black modes, plus
 * font and text-size choices. Kept Android-free so it is unit-testable;
 * AalayamApp.kt turns these values into a Material 3 colour scheme.
 */
public final class Appearance {
    private Appearance() {}

    // SharedPreferences keys (same "aalayam" prefs file as favourites).
    public static final String KEY_MODE = "theme_mode";
    public static final String KEY_SKIN = "skin_color";
    public static final String KEY_TINT = "skin_tint";
    public static final String KEY_FONT = "font_family";
    public static final String KEY_FONT_SCALE = "font_scale";

    public static final String MODE_SYSTEM = "system";
    public static final String MODE_LIGHT = "light";
    public static final String MODE_DARK = "dark";
    public static final String MODE_BLACK = "black";

    /** Skin accent colours (ARGB). 0 = Aalayam's own maroon (the default). */
    public static final long[] SKIN_COLORS = {
        0L,            // Aalayam (maroon)
        0xFF9A6B00L,   // Temple Gold
        0xFF0F766EL,   // Peacock
        0xFFAD1457L,   // Lotus
        0xFFC2540AL,   // Sunset
        0xFF2E7D32L,   // Forest
        0xFFC62828L,   // Ruby
        0xFF00838FL,   // Lagoon
        0xFF5D4037L,   // Sandalwood
        0xFF455A64L,   // Slate
        0xFF1565C0L,   // Ocean
        0xFF283593L    // Royal Indigo
    };
    public static final String[] SKIN_NAMES = {
        "Aalayam", "Temple Gold", "Peacock", "Lotus", "Sunset", "Forest",
        "Ruby", "Lagoon", "Sandalwood", "Slate", "Ocean", "Royal Indigo"
    };
    /** Swatch shown for the default skin (its real maroon). */
    public static final long DEFAULT_SWATCH = 0xFF5C141CL;

    public static final String[] FONT_IDS = {
        "aalayam", "system", "serif", "condensed", "mono", "handwritten"
    };
    public static final String[] FONT_NAMES = {
        "Aalayam", "System", "Serif", "Condensed", "Monospace", "Handwritten"
    };

    public static final String[] TEXT_SIZE_NAMES = {
        "Small", "Default", "Large", "Extra large"
    };
    public static final float[] TEXT_SIZE_SCALES = {0.9f, 1f, 1.15f, 1.3f};

    // ---- validation / normalisation of persisted values ----
    public static String validMode(String mode) {
        if (MODE_LIGHT.equals(mode) || MODE_DARK.equals(mode) || MODE_BLACK.equals(mode)) {
            return mode;
        }
        return MODE_SYSTEM;
    }

    /** Any opaque ARGB is allowed (preset skin or custom hue colour). */
    public static long validSkin(long argb) {
        if (argb == 0L) return 0L;
        return argb | 0xFF000000L; // force opaque
    }

    public static boolean isPresetSkin(long argb) {
        for (long c : SKIN_COLORS) if (c == argb) return true;
        return false;
    }

    public static int clampTint(int tint) {
        return Math.max(0, Math.min(2, tint));
    }

    public static String validFont(String font) {
        for (String f : FONT_IDS) if (f.equals(font)) return font;
        return "aalayam";
    }

    public static float clampFontScale(float scale) {
        if (Float.isNaN(scale) || scale <= 0f) return 1f;
        return Math.max(0.8f, Math.min(1.5f, scale));
    }

    /** Whether the given mode resolves to a dark scheme right now. */
    public static boolean isDark(String mode, boolean systemDark) {
        String m = validMode(mode);
        if (MODE_DARK.equals(m) || MODE_BLACK.equals(m)) return true;
        if (MODE_LIGHT.equals(m)) return false;
        return systemDark;
    }

    // ---- colour maths (ARGB ints, alpha preserved) ----
    public static int lerpArgb(int a, int b, float f) {
        float t = Math.max(0f, Math.min(1f, f));
        int alpha = Math.round(((a >>> 24) & 0xFF) + (((b >>> 24) & 0xFF) - ((a >>> 24) & 0xFF)) * t);
        int r = Math.round(((a >> 16) & 0xFF) + (((b >> 16) & 0xFF) - ((a >> 16) & 0xFF)) * t);
        int g = Math.round(((a >> 8) & 0xFF) + (((b >> 8) & 0xFF) - ((a >> 8) & 0xFF)) * t);
        int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
        return (alpha << 24) | (r << 16) | (g << 8) | bl;
    }

    /** Relative luminance (0..1), sRGB approximation used for contrast picks. */
    public static double luminance(int argb) {
        double r = channel((argb >> 16) & 0xFF);
        double g = channel((argb >> 8) & 0xFF);
        double b = channel(argb & 0xFF);
        return 0.2126 * r + 0.7152 * g + 0.0722 * b;
    }

    private static double channel(int v) {
        double s = v / 255.0;
        return s <= 0.03928 ? s / 12.92 : Math.pow((s + 0.055) / 1.055, 2.4);
    }

    /** Black or white, whichever reads better on top of {@code argb}. */
    public static int onColorFor(int argb) {
        return luminance(argb) > 0.35 ? 0xFF000000 : 0xFFFFFFFF;
    }

    /**
     * Custom accent from a hue slider: fixed saturation/value chosen so the
     * colour stays deep enough for white text in light mode.
     */
    public static long hueToArgb(float hueDegrees) {
        float h = ((hueDegrees % 360f) + 360f) % 360f;
        float s = 0.78f, v = 0.52f;
        float c = v * s;
        float x = c * (1f - Math.abs(((h / 60f) % 2f) - 1f));
        float m = v - c;
        float r, g, b;
        if (h < 60f)       { r = c; g = x; b = 0f; }
        else if (h < 120f) { r = x; g = c; b = 0f; }
        else if (h < 180f) { r = 0f; g = c; b = x; }
        else if (h < 240f) { r = 0f; g = x; b = c; }
        else if (h < 300f) { r = x; g = 0f; b = c; }
        else               { r = c; g = 0f; b = x; }
        int ri = Math.round((r + m) * 255f);
        int gi = Math.round((g + m) * 255f);
        int bi = Math.round((b + m) * 255f);
        return 0xFF000000L | ((long) ri << 16) | ((long) gi << 8) | bi;
    }

    /** Hue (0..360) of an ARGB colour, to position the custom slider. */
    public static float hueOf(long argb) {
        int r = (int) ((argb >> 16) & 0xFF);
        int g = (int) ((argb >> 8) & 0xFF);
        int b = (int) (argb & 0xFF);
        int max = Math.max(r, Math.max(g, b));
        int min = Math.min(r, Math.min(g, b));
        if (max == min) return 0f;
        float d = max - min;
        float h;
        if (max == r) h = 60f * (((g - b) / d) % 6f);
        else if (max == g) h = 60f * ((b - r) / d + 2f);
        else h = 60f * ((r - g) / d + 4f);
        return ((h % 360f) + 360f) % 360f;
    }
}
