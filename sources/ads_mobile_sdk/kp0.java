package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp0 extends ip0 {
    public final wv0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp0(wv0 wv0Var) {
        super(h61.NETWORK_ERROR, 0);
        wv0Var.getClass();
        this.c = wv0Var;
    }

    public final wv0 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kp0) && defpackage.um1.d(this.c, ((kp0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "HttpError(response=" + this.c + ")";
    }
}
