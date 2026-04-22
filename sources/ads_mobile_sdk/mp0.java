package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mp0 extends ip0 {
    public final String c;
    public final h61 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(String str, h61 h61Var) {
        super(h61Var, 0);
        str.getClass();
        h61Var.getClass();
        this.c = str;
        this.d = h61Var;
    }

    @Override // ads_mobile_sdk.ip0
    public final h61 a() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp0)) {
            return false;
        }
        mp0 mp0Var = (mp0) obj;
        return defpackage.um1.d(this.c, mp0Var.c) && this.d == mp0Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "MessageError(message=" + this.c + ", internalErrorCode=" + this.d + ")";
    }

    public /* synthetic */ mp0(String str) {
        this(str, h61.INTERNAL_ERROR);
    }
}
