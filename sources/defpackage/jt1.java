package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jt1 implements Comparable {
    public static final jt1 b = new jt1();
    public final int a = 131604;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jt1 jt1Var = (jt1) obj;
        jt1Var.getClass();
        return this.a - jt1Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        jt1 jt1Var = obj instanceof jt1 ? (jt1) obj : null;
        return jt1Var != null && this.a == jt1Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.20";
    }
}
