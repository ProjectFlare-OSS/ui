package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qj extends ei4 {
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ WeakReference m;
    public final /* synthetic */ vj n;

    public qj(vj vjVar, int i, int i2, WeakReference weakReference) {
        this.n = vjVar;
        this.k = i;
        this.l = i2;
        this.m = weakReference;
    }

    @Override // defpackage.ei4
    public final void v(int i) {
    }

    @Override // defpackage.ei4
    public final void w(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.k) != -1) {
            typeface = uj.a(typeface, i, (this.l & 2) != 0);
        }
        vj vjVar = this.n;
        if (vjVar.m) {
            vjVar.l = typeface;
            TextView textView = (TextView) this.m.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = vjVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new rj(textView, i2, 0, typeface));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}
