package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import com.google.android.material.slider.Slider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nm3 extends Slider {
    public final void setAccentColor(int i) {
        setTrackActiveTintList(ColorStateList.valueOf(i));
        setTrackInactiveTintList(ColorStateList.valueOf(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.5f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.5f * 255.0f), Color.red(i), Color.green(i), Color.blue(i))));
        setThumbTintList(ColorStateList.valueOf(i));
    }

    public final void setCornerRadius(float f) {
        int trackHeight = getTrackHeight() / 2;
        if (f <= trackHeight) {
            trackHeight = (int) f;
        }
        setTrackCornerSize(trackHeight);
        setTrackInsideCornerSize(trackHeight);
    }
}
