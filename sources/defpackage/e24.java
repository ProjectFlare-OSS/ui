package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e24 extends wl3 {
    public final /* synthetic */ xl b;
    public final /* synthetic */ f24 c;

    public e24(f24 f24Var, xl xlVar) {
        super(1);
        this.c = f24Var;
        this.b = xlVar;
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        ((ArrayList) this.b.get(this.c.b)).remove(d24Var);
        d24Var.z(this);
    }
}
