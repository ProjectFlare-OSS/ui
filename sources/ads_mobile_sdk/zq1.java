package ads_mobile_sdk;

import defpackage.ax4;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zq1 implements hw4 {
    public final cw4 a;

    public zq1(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ax4 ax4Var = (ax4) this.a.get();
        ax4Var.getClass();
        return new uq1(ax4Var);
    }
}
