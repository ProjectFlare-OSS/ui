package defpackage;

import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 extends sl3 {
    public final us0 o;
    public final ECPoint p;
    public final my q;
    public final Integer r;

    public ct0(us0 us0Var, ECPoint eCPoint, my myVar, Integer num) {
        this.o = us0Var;
        this.p = eCPoint;
        this.q = myVar;
        this.r = num;
    }

    @Override // defpackage.sl3
    public final my G() {
        return this.q;
    }

    @Override // defpackage.jw
    public final Integer p() {
        return this.r;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        return this.o;
    }
}
