package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qx3 extends ei4 {
    public final /* synthetic */ d55 k;
    public final /* synthetic */ sx3 l;

    public qx3(sx3 sx3Var, d55 d55Var) {
        this.l = sx3Var;
        this.k = d55Var;
    }

    @Override // defpackage.ei4
    public final void v(int i) {
        this.l.n = true;
        this.k.z(i);
    }

    @Override // defpackage.ei4
    public final void w(Typeface typeface) {
        sx3 sx3Var = this.l;
        Typeface typefaceCreate = Typeface.create(typeface, sx3Var.d);
        sx3Var.p = typefaceCreate;
        sx3Var.n = true;
        this.k.A(typefaceCreate, false);
    }
}
