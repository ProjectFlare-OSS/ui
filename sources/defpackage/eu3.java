package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eu3 {
    public final String a;
    public final gt3 b;

    public eu3(String str, gt3 gt3Var) {
        this.a = str;
        this.b = gt3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eu3) {
            eu3 eu3Var = (eu3) obj;
            return um1.d(this.a, eu3Var.a) && this.b == eu3Var.b;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "SuggestStyleData(title=null, summary=" + this.a + ", clickListener=" + this.b + ")";
    }
}
