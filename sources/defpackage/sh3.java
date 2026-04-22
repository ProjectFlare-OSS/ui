package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sh3 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final fk0 e;
    public final String f;
    public final String g;

    public sh3(String str, String str2, int i, long j, fk0 fk0Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = fk0Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh3)) {
            return false;
        }
        sh3 sh3Var = (sh3) obj;
        return um1.d(this.a, sh3Var.a) && um1.d(this.b, sh3Var.b) && this.c == sh3Var.c && this.d == sh3Var.d && this.e.equals(sh3Var.e) && this.f.equals(sh3Var.f) && um1.d(this.g, sh3Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + s82.k((this.e.hashCode() + pk4.h(pk4.e(this.c, s82.k(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31)) * 31, this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.a);
        sb.append(", firstSessionId=");
        sb.append(this.b);
        sb.append(", sessionIndex=");
        sb.append(this.c);
        sb.append(", eventTimestampUs=");
        sb.append(this.d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f);
        sb.append(", firebaseAuthenticationToken=");
        return s82.t(sb, this.g, ')');
    }
}
