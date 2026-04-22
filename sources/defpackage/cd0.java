package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cd0 {
    public static final cd0 i;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int a = 1;
    public long f = -1;
    public long g = -1;
    public ae0 h = new ae0();

    static {
        ae0 ae0Var = new ae0();
        cd0 cd0Var = new cd0();
        cd0Var.a = 1;
        cd0Var.f = -1L;
        cd0Var.g = -1L;
        new HashSet();
        cd0Var.b = false;
        cd0Var.c = false;
        cd0Var.a = 1;
        cd0Var.d = false;
        cd0Var.e = false;
        cd0Var.h = ae0Var;
        cd0Var.f = -1L;
        cd0Var.g = -1L;
        i = cd0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cd0.class != obj.getClass()) {
            return false;
        }
        cd0 cd0Var = (cd0) obj;
        if (this.b == cd0Var.b && this.c == cd0Var.c && this.d == cd0Var.d && this.e == cd0Var.e && this.f == cd0Var.f && this.g == cd0Var.g && this.a == cd0Var.a) {
            return this.h.equals(cd0Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iQ = ((((((((nm4.q(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iQ + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.a.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }
}
