package ads_mobile_sdk;

import defpackage.i04;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pp0 extends ip0 {
    public final String c;
    public final Throwable d;

    public /* synthetic */ pp0(i04 i04Var, int i) {
        this(th0.d.a(), (i & 2) != 0 ? null : i04Var);
    }

    @Override // ads_mobile_sdk.ip0
    public final Throwable b() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp0)) {
            return false;
        }
        pp0 pp0Var = (pp0) obj;
        return defpackage.um1.d(this.c, pp0Var.c) && defpackage.um1.d(this.d, pp0Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Throwable th = this.d;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "TimeoutError(message=" + this.c + ", exception=" + this.d + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp0(String str, Throwable th) {
        super(h61.TIMEOUT, 0);
        str.getClass();
        this.c = str;
        this.d = th;
    }
}
