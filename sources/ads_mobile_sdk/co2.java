package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class co2 {
    public final un2 a;
    public final yn2 b;

    public co2(un2 un2Var, yn2 yn2Var) {
        un2Var.getClass();
        yn2Var.getClass();
        this.a = un2Var;
        this.b = yn2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co2)) {
            return false;
        }
        co2 co2Var = (co2) obj;
        return defpackage.um1.d(this.a, co2Var.a) && defpackage.um1.d(this.b, co2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "ServerTransaction(serverRequest=" + this.a + ", serverResponse=" + this.b + ")";
    }
}
