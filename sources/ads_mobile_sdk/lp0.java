package ads_mobile_sdk;

import defpackage.g72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lp0 extends ip0 {
    public final g72 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp0(g72 g72Var) {
        super(h61.MEDIATION_NO_FILL, 0);
        g72Var.getClass();
        this.c = g72Var;
    }

    public final g72 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lp0) && defpackage.um1.d(this.c, ((lp0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "InternalMediationAdError(mediationAdError=" + this.c + ")";
    }
}
