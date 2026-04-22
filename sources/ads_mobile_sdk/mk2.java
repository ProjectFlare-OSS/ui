package ads_mobile_sdk;

import defpackage.bl4;
import defpackage.ez4;
import defpackage.ok4;
import defpackage.tk3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mk2 extends ez4 {
    public final ok2 a;
    public ok4 b = b();

    public mk2(pk2 pk2Var) {
        this.a = new ok2(pk2Var);
    }

    @Override // defpackage.ok4
    public final byte a() {
        ok4 ok4Var = this.b;
        if (ok4Var == null) {
            tk3.h();
            return (byte) 0;
        }
        byte bA = ok4Var.a();
        if (!this.b.hasNext()) {
            this.b = b();
        }
        return bA;
    }

    public final xn b() {
        if (!this.a.hasNext()) {
            return null;
        }
        bl4 next = this.a.next();
        next.getClass();
        return new xn(next);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }
}
