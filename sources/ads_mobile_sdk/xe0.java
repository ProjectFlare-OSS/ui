package ads_mobile_sdk;

import defpackage.mr4;
import defpackage.vr4;
import defpackage.xk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xe0 implements vr4 {
    public final xk4 a;
    public final n33 b;
    public final mr4 c;
    public final long d;

    public xe0(xk4 xk4Var, n33 n33Var, mr4 mr4Var, long j) {
        this.a = xk4Var;
        this.b = n33Var;
        this.c = mr4Var;
        this.d = j;
    }

    @Override // defpackage.vr4
    public final boolean a(b92 b92Var) {
        if (b92Var == null || b92Var.equals(b92.q())) {
            this.b.b(zg0.EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_NOT_FOUND);
            return true;
        }
        if (b92Var.p() != this.a.get()) {
            this.b.b(zg0.EVENT_ID_DG_VALIDATOR_UPDATE_METADATA_ARCH_MISMATCH);
            return true;
        }
        long jQ = b92Var.r().q() * 1000;
        this.c.getClass();
        boolean z = jQ - System.currentTimeMillis() <= this.d;
        if (z) {
            this.b.b(zg0.EVENT_ID_DG_VALIDATOR_UPDATE_PROGRAM_ALMOST_EXPIRED);
        }
        return z;
    }

    @Override // defpackage.vr4
    public final boolean b(b92 b92Var) {
        if (b92Var == null || b92Var.equals(b92.q())) {
            this.b.b(zg0.EVENT_ID_DG_VALIDATOR_INIT_METADATA_NOT_FOUND);
            return false;
        }
        if (b92Var.p() == this.a.get()) {
            return true;
        }
        this.b.b(zg0.EVENT_ID_DG_VALIDATOR_INIT_METADATA_ARCH_MISMATCH);
        return false;
    }
}
