package defpackage;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sz3 {
    public View a;
    public float b = 1.0f;
    public int c;

    public abstract void a(Canvas canvas, float f, float f2);

    public final View b() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        um1.w("viewHolder");
        throw null;
    }

    public abstract void c(int i);
}
