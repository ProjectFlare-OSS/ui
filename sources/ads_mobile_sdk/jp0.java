package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp0 extends ip0 {
    public final Throwable c;
    public final h61 d;
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp0(Throwable th, h61 h61Var, String str) {
        super(h61Var, 0);
        th.getClass();
        h61Var.getClass();
        this.c = th;
        this.d = h61Var;
        this.e = str;
    }

    @Override // ads_mobile_sdk.ip0
    public final h61 a() {
        return this.d;
    }

    @Override // ads_mobile_sdk.ip0
    public final Throwable b() {
        return this.c;
    }

    public final Throwable c() {
        return this.c;
    }

    public final String d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp0)) {
            return false;
        }
        jp0 jp0Var = (jp0) obj;
        return defpackage.um1.d(this.c, jp0Var.c) && this.d == jp0Var.d && defpackage.um1.d(this.e, jp0Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + (this.c.hashCode() * 31)) * 31;
        String str = this.e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        Throwable th = this.c;
        h61 h61Var = this.d;
        String str = this.e;
        StringBuilder sb = new StringBuilder("ExceptionError(exception=");
        sb.append(th);
        sb.append(", internalErrorCode=");
        sb.append(h61Var);
        sb.append(", message=");
        return pk4.p(sb, str, ")");
    }

    public /* synthetic */ jp0(Throwable th, h61 h61Var, String str, int i) {
        this(th, (i & 2) != 0 ? h61.INTERNAL_ERROR : h61Var, (i & 4) != 0 ? null : str);
    }
}
