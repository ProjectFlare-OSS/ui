package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yl1 extends wl1 {
    public static final yl1 d = new yl1(1, 0, 1);

    @Override // defpackage.wl1
    public final boolean equals(Object obj) {
        if (!(obj instanceof yl1)) {
            return false;
        }
        if (isEmpty() && ((yl1) obj).isEmpty()) {
            return true;
        }
        yl1 yl1Var = (yl1) obj;
        return this.a == yl1Var.a && this.b == yl1Var.b;
    }

    @Override // defpackage.wl1
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    @Override // defpackage.wl1
    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // defpackage.wl1
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
