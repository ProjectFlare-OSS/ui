package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rx3 extends d55 {
    public final /* synthetic */ Context i;
    public final /* synthetic */ TextPaint j;
    public final /* synthetic */ d55 k;
    public final /* synthetic */ sx3 l;

    public rx3(sx3 sx3Var, Context context, TextPaint textPaint, d55 d55Var) {
        this.l = sx3Var;
        this.i = context;
        this.j = textPaint;
        this.k = d55Var;
    }

    @Override // defpackage.d55
    public final void A(Typeface typeface, boolean z) {
        this.l.f(this.i, this.j, typeface);
        this.k.A(typeface, z);
    }

    @Override // defpackage.d55
    public final void z(int i) {
        this.k.z(i);
    }
}
