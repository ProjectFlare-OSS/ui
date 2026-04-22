package ads_mobile_sdk;

import defpackage.hx3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do2 extends em2 {
    public final /* synthetic */ hx3 b;
    public final /* synthetic */ em2 c;
    public final /* synthetic */ jo2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do2(jo2 jo2Var, hx3 hx3Var, hx3 hx3Var2, b82 b82Var) {
        super(hx3Var);
        this.d = jo2Var;
        this.b = hx3Var2;
        this.c = b82Var;
    }

    @Override // ads_mobile_sdk.em2
    public final void a() {
        synchronized (this.d.f) {
            try {
                hx3 hx3Var = this.b;
                if (hx3Var != null) {
                    this.d.a(hx3Var);
                }
                if (this.d.l.getAndIncrement() > 0) {
                    this.d.b.a("Already connected to the service.", new Object[0]);
                }
                this.d.a(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
