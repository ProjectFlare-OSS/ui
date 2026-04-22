package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nd0 {
    public final int a;
    public final long b;
    public final od0 c;
    public final vm2 d;

    public nd0(int i, long j, od0 od0Var, vm2 vm2Var) {
        this.a = i;
        this.b = j;
        this.c = od0Var;
        this.d = vm2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd0)) {
            return false;
        }
        nd0 nd0Var = (nd0) obj;
        return this.a == nd0Var.a && this.b == nd0Var.b && this.c == nd0Var.c && um1.d(this.d, nd0Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + pk4.h(Integer.hashCode(this.a) * 31, this.b, 31)) * 31;
        vm2 vm2Var = this.d;
        return iHashCode + (vm2Var == null ? 0 : vm2Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ')';
    }
}
