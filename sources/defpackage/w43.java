package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w43 extends rd {
    public final rd o;
    public final int p;

    public w43(rd rdVar, int i) {
        this.o = rdVar;
        this.p = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w43)) {
            return false;
        }
        w43 w43Var = (w43) obj;
        return w43Var.o.equals(this.o) && w43Var.p == this.p;
    }

    public final int hashCode() {
        return this.o.hashCode() + (this.p * 31);
    }
}
