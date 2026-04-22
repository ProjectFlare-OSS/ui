package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gh0 {
    public final Throwable a;
    public final String b;
    public final e33 c;
    public final boolean d;
    public final long e;

    public gh0(Throwable th, String str, e33 e33Var, boolean z, long j) {
        th.getClass();
        str.getClass();
        this.a = th;
        this.b = str;
        this.c = e33Var;
        this.d = z;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh0)) {
            return false;
        }
        gh0 gh0Var = (gh0) obj;
        return defpackage.um1.d(this.a, gh0Var.a) && defpackage.um1.d(this.b, gh0Var.b) && defpackage.um1.d(this.c, gh0Var.c) && this.d == gh0Var.d && this.e == gh0Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final int hashCode() {
        int iC = defpackage.rd.c(this.b, this.a.hashCode() * 31);
        e33 e33Var = this.c;
        int iHashCode = (iC + (e33Var == null ? 0 : e33Var.hashCode())) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return Long.hashCode(this.e) + ((iHashCode + r1) * 31);
    }

    public final String toString() {
        Throwable th = this.a;
        String str = this.b;
        e33 e33Var = this.c;
        boolean z = this.d;
        long j = this.e;
        StringBuilder sb = new StringBuilder("ExceptionSnapshot(exception=");
        sb.append(th);
        sb.append(", label=");
        sb.append(str);
        sb.append(", activeTraceMeta=");
        sb.append(e33Var);
        sb.append(", trapped=");
        sb.append(z);
        sb.append(", timeMilliseconds=");
        return pk4.o(sb, j, ")");
    }
}
