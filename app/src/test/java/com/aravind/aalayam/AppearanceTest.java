package com.aravind.aalayam;

/** Unit tests for Appearance (v2.3 themes). Run locally; CI test step unchanged. */
public class AppearanceTest {
    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] a) {
        // 12 skins, names line up, default first.
        check(Appearance.SKIN_COLORS.length == 12, "12 skins");
        check(Appearance.SKIN_NAMES.length == 12, "12 skin names");
        check(Appearance.SKIN_COLORS[0] == 0L, "default skin is Aalayam maroon");
        check(Appearance.isPresetSkin(0xFF0F766EL), "peacock is preset");
        check(!Appearance.isPresetSkin(0xFF123456L), "custom colour not preset");

        // Validation of persisted values.
        check(Appearance.validMode("black").equals("black"), "black mode valid");
        check(Appearance.validMode("junk").equals("system"), "junk mode -> system");
        check(Appearance.validMode(null).equals("system"), "null mode -> system");
        check(Appearance.validSkin(0L) == 0L, "default skin stays 0");
        check(Appearance.validSkin(0x123456L) == 0xFF123456L, "custom skin forced opaque");
        check(Appearance.clampTint(-1) == 0 && Appearance.clampTint(9) == 2
            && Appearance.clampTint(1) == 1, "tint clamped 0..2");
        check(Appearance.validFont("serif").equals("serif"), "serif font valid");
        check(Appearance.validFont("comic").equals("aalayam"), "junk font -> aalayam");
        check(Appearance.clampFontScale(Float.NaN) == 1f, "NaN scale -> 1");
        check(Appearance.clampFontScale(3f) == 1.5f, "scale clamped high");
        check(Appearance.clampFontScale(0.1f) == 0.8f, "scale clamped low");

        // Mode resolution.
        check(Appearance.isDark("dark", false), "dark mode dark");
        check(Appearance.isDark("black", false), "black mode dark");
        check(!Appearance.isDark("light", true), "light mode light");
        check(Appearance.isDark("system", true), "system follows phone dark");
        check(!Appearance.isDark("system", false), "system follows phone light");

        // Colour maths.
        check(Appearance.lerpArgb(0xFF000000, 0xFFFFFFFF, 0f) == 0xFF000000, "lerp 0");
        check(Appearance.lerpArgb(0xFF000000, 0xFFFFFFFF, 1f) == 0xFFFFFFFF, "lerp 1");
        check(Appearance.lerpArgb(0xFF000000, 0xFFFFFFFF, 0.5f) == 0xFF808080, "lerp mid grey");
        check(Appearance.luminance(0xFFFFFFFF) > 0.99, "white luminance ~1");
        check(Appearance.luminance(0xFF000000) == 0.0, "black luminance 0");
        check(Appearance.onColorFor(0xFF5C141C) == 0xFFFFFFFF, "white text on maroon");
        check(Appearance.onColorFor(0xFFFBF6EC) == 0xFF000000, "black text on ivory");
        // Every preset accent must take white text (light-mode primary).
        for (int i = 1; i < Appearance.SKIN_COLORS.length; i++) {
            check(Appearance.onColorFor((int) Appearance.SKIN_COLORS[i]) == 0xFFFFFFFF,
                "white text on skin " + Appearance.SKIN_NAMES[i]);
        }

        // Custom hue colour: round-trips hue, always opaque, white-text safe.
        for (float h = 0f; h < 360f; h += 15f) {
            long argb = Appearance.hueToArgb(h);
            check((argb >>> 24) == 0xFF, "hue colour opaque");
            float back = Appearance.hueOf(argb);
            float diff = Math.abs(back - h);
            check(Math.min(diff, 360f - diff) < 3f, "hue round-trip " + h + " -> " + back);
            check(Appearance.onColorFor((int) argb) == 0xFFFFFFFF,
                "white text on custom hue " + h);
        }
        check(Appearance.hueToArgb(360f) == Appearance.hueToArgb(0f), "hue wraps");
        check(Appearance.hueToArgb(-120f) == Appearance.hueToArgb(240f), "negative hue wraps");

        System.out.println("ALL APPEARANCE TESTS PASSED (12 skins, modes, tint, fonts, hue)");
    }
}
