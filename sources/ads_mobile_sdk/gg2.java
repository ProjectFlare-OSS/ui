package ads_mobile_sdk;

import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gg2 {
    public final h1 a;
    public fg2 b;
    public final long c;
    public final Integer d;

    public gg2(h1 h1Var, fg2 fg2Var, long j, Integer num) {
        h1Var.getClass();
        fg2Var.getClass();
        this.a = h1Var;
        this.b = fg2Var;
        this.c = j;
        this.d = num;
    }

    public final String toString() {
        String strY = this.a.n + "." + this.b.a() + "." + defpackage.es0.e(this.c);
        if (this.a.k0.length() > 0) {
            strY = s82.y(strY, ".", this.a.k0);
            Integer num = this.d;
            if (num != null) {
                return strY + "." + num;
            }
        }
        return strY;
    }
}
