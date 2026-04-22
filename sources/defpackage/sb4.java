package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb4 {
    public static final vb4 a;
    public static final c10 b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new wb4();
        } else {
            a = new vb4();
        }
        b = new c10(Float.class, "translationAlpha", 9);
        new c10(Rect.class, "clipBounds", 10);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.s0(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.t0(view, i);
    }
}
