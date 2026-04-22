package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sr2 {
    public final int a;
    public final int b;
    public final int c;
    public final Runnable d;
    public final rr2 e;

    public sr2(int i, int i2, int i3, Runnable runnable, rr2 rr2Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = runnable;
        this.e = rr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr2)) {
            return false;
        }
        sr2 sr2Var = (sr2) obj;
        return this.a == sr2Var.a && this.b == sr2Var.b && this.c == sr2Var.c && this.d.equals(sr2Var.d) && this.e.equals(sr2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbV = s82.v(this.a, this.b, "PermissionInfo(icon=", ", title=", ", summary=");
        sbV.append(this.c);
        sbV.append(", onClick=");
        sbV.append(this.d);
        sbV.append(", grantedCheck=");
        sbV.append(this.e);
        sbV.append(")");
        return sbV.toString();
    }
}
