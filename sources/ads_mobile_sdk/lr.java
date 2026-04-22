package ads_mobile_sdk;

import defpackage.dy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lr {
    public final dy4 a;

    public lr(dy4 dy4Var) {
        this.a = dy4Var;
    }

    public final void a(String str) {
        str.getClass();
        dy4 dy4Var = this.a;
        dy4Var.b();
        y20 y20Var = (y20) dy4Var.b;
        y20Var.getClass();
        y20Var.bitField0_ |= 1;
        y20Var.clientVersion_ = str;
    }

    public final /* synthetic */ y20 a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (y20) ro0VarA;
    }

    public final void a(boolean z) {
        dy4 dy4Var = this.a;
        dy4Var.b();
        y20 y20Var = (y20) dy4Var.b;
        y20Var.bitField0_ |= 4;
        y20Var.isInstantApps_ = z;
    }
}
