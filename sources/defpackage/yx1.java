package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yx1 {
    public final s42 a;

    public yx1(s42 s42Var) {
        s42Var.getClass();
        this.a = s42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yx1) && um1.d(this.a, ((yx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ListItemDataLoadFailed(retryClickListener=" + this.a + ")";
    }
}
