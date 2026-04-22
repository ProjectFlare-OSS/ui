package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class r6 implements o91, Serializable {
    public final Object a;
    public final Class b;
    public final String c;
    public final String d;
    public final boolean e = false;
    public final int f;
    public final int g;

    public r6(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.a = obj;
        this.b = cls;
        this.c = str;
        this.d = str2;
        this.f = i;
        this.g = i2 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6)) {
            return false;
        }
        r6 r6Var = (r6) obj;
        return this.e == r6Var.e && this.f == r6Var.f && this.g == r6Var.g && um1.d(this.a, r6Var.a) && this.b.equals(r6Var.b) && this.c.equals(r6Var.c) && this.d.equals(r6Var.d);
    }

    @Override // defpackage.o91
    public final int getArity() {
        return this.f;
    }

    public final int hashCode() {
        Object obj = this.a;
        return ((((s82.k(s82.k((this.b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, this.c, 31), this.d, 31) + (this.e ? 1231 : 1237)) * 31) + this.f) * 31) + this.g;
    }

    public final String toString() {
        x33.a.getClass();
        return y33.a(this);
    }
}
