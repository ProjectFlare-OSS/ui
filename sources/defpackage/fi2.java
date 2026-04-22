package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fi2 extends ce2 {
    public final ei2 a;
    public final bw1 b;

    public fi2(bw1 bw1Var, ei2 ei2Var) {
        ei2Var.getClass();
        this.a = ei2Var;
        this.b = bw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi2)) {
            return false;
        }
        fi2 fi2Var = (fi2) obj;
        return um1.d(this.a, fi2Var.a) && um1.d(this.b, fi2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bw1 bw1Var = this.b;
        return iHashCode + (bw1Var == null ? 0 : bw1Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.a + ", owner=" + this.b + ')';
    }
}
