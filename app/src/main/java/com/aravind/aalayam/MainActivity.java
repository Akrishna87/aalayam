package com.aravind.aalayam;
import android.os.Bundle;
import androidx.activity.ComponentActivity;

/**
 * Launcher activity. The whole UI is Jetpack Compose + Material 3
 * (see AalayamApp.kt, v2.0). This class stays Java so the launcher
 * entry point is unchanged across the v1.x -> v2.0 rebuild.
 */
public class MainActivity extends ComponentActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AalayamAppKt.setAalayamContent(this);
    }
}
