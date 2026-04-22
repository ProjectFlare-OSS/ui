package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo0 {
    public final String a;
    public final yd3 b;
    public boolean c;

    public xo0(String str, yd3 yd3Var, boolean z) {
        this.a = str;
        this.b = yd3Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo0)) {
            return false;
        }
        xo0 xo0Var = (xo0) obj;
        return this.a.equals(xo0Var.a) && this.b.equals(xo0Var.b) && this.c == xo0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean z = this.c;
        StringBuilder sb = new StringBuilder("AnimatorData(animatorKey=");
        sb.append(this.a);
        sb.append(", screenAnimator=");
        sb.append(this.b);
        sb.append(", requiresRewardedAd=");
        return s82.u(sb, z, ")");
    }
}
