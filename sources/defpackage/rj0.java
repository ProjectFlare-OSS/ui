package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rj0 {
    public final kz2 a;
    public final boolean b;

    public rj0(kz2 kz2Var, boolean z) {
        this.a = kz2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rj0) {
            rj0 rj0Var = (rj0) obj;
            if (rj0Var.a.equals(this.a) && rj0Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
