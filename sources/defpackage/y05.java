package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y05 implements kr2 {
    public final /* synthetic */ nl1 a;
    public final /* synthetic */ hx3 b;
    public final /* synthetic */ lr2 c;

    public y05(nl1 nl1Var, hx3 hx3Var, lr2 lr2Var) {
        this.a = nl1Var;
        this.b = hx3Var;
        this.c = lr2Var;
    }

    @Override // defpackage.kr2
    public final void a(Status status) {
        int i = status.f;
        hx3 hx3Var = this.b;
        if (i <= 0) {
            hx3Var.a(this.c.c(this.a.j()));
        } else {
            hx3Var.a.o(jw.n(status));
        }
    }
}
