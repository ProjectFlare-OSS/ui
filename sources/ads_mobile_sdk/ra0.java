package ads_mobile_sdk;

import defpackage.ol3;
import defpackage.tj4;
import defpackage.xi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra0 implements xi4 {
    public final b80 a;
    public ol3 b;
    public defpackage.rr c;
    public Boolean d;
    public Boolean e;

    public ra0(b80 b80Var) {
        this.a = b80Var;
    }

    @Override // defpackage.xi4
    public final tj4 a() {
        defpackage.cf1.d(ol3.class, this.b);
        defpackage.cf1.d(defpackage.rr.class, this.c);
        defpackage.cf1.d(Boolean.class, this.d);
        defpackage.cf1.d(Boolean.class, this.e);
        return new sa0(this.a, this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.xi4
    public final xi4 b() {
        this.e = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.xi4
    public final xi4 c() {
        this.d = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.xi4
    public final xi4 a(defpackage.rr rrVar) {
        rrVar.getClass();
        this.c = rrVar;
        return this;
    }

    @Override // defpackage.xi4
    public final xi4 a(ol3 ol3Var) {
        ol3Var.getClass();
        this.b = ol3Var;
        return this;
    }
}
