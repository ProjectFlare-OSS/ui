package ads_mobile_sdk;

import defpackage.ts4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fk implements defpackage.y5 {
    public final ts4 a;

    public fk(ts4 ts4Var) {
        ts4Var.getClass();
        this.a = ts4Var;
    }

    @Override // defpackage.y5
    public final void destroy() {
        this.a.destroy();
    }
}
