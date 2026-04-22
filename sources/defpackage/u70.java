package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u70 {
    public final Object a;
    public final iz b;
    public final f91 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ u70(Object obj, iz izVar, f91 f91Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : izVar, (i & 4) != 0 ? null : f91Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static u70 a(u70 u70Var, iz izVar, Throwable th, int i) {
        Object obj = u70Var.a;
        if ((i & 2) != 0) {
            izVar = u70Var.b;
        }
        iz izVar2 = izVar;
        f91 f91Var = u70Var.c;
        Object obj2 = u70Var.d;
        if ((i & 16) != 0) {
            th = u70Var.e;
        }
        return new u70(obj, izVar2, f91Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        return um1.d(this.a, u70Var.a) && um1.d(this.b, u70Var.b) && um1.d(this.c, u70Var.c) && um1.d(this.d, u70Var.d) && um1.d(this.e, u70Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        iz izVar = this.b;
        int iHashCode2 = (iHashCode + (izVar == null ? 0 : izVar.hashCode())) * 31;
        f91 f91Var = this.c;
        int iHashCode3 = (iHashCode2 + (f91Var == null ? 0 : f91Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public u70(Object obj, iz izVar, f91 f91Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = izVar;
        this.c = f91Var;
        this.d = obj2;
        this.e = th;
    }
}
