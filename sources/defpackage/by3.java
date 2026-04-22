package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class by3 {
    public float c;
    public float d;
    public final WeakReference f;
    public sx3 g;
    public final TextPaint a = new TextPaint(1);
    public final w20 b = new w20(1, this);
    public boolean e = true;

    public by3(ay3 ay3Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(ay3Var);
    }

    public final float a(String str) {
        if (!this.e) {
            return this.c;
        }
        b(str);
        return this.c;
    }

    public final void b(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void c(sx3 sx3Var, Context context) {
        if (this.g != sx3Var) {
            this.g = sx3Var;
            WeakReference weakReference = this.f;
            if (sx3Var != null) {
                TextPaint textPaint = this.a;
                w20 w20Var = this.b;
                sx3Var.e(context, textPaint, w20Var);
                ay3 ay3Var = (ay3) weakReference.get();
                if (ay3Var != null) {
                    textPaint.drawableState = ay3Var.getState();
                }
                sx3Var.d(context, textPaint, w20Var);
                this.e = true;
            }
            ay3 ay3Var2 = (ay3) weakReference.get();
            if (ay3Var2 != null) {
                ay3Var2.a();
                ay3Var2.onStateChange(ay3Var2.getState());
            }
        }
    }
}
