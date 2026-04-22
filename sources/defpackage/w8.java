package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w8 extends w7 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final v8 e;
    public final u8 f;

    public w8(int i, int i2, int i3, int i4, v8 v8Var, u8 u8Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = v8Var;
        this.f = u8Var;
    }

    public static q7 b() {
        q7 q7Var = new q7();
        q7Var.a = null;
        q7Var.b = null;
        q7Var.c = null;
        q7Var.d = null;
        q7Var.e = null;
        q7Var.f = v8.e;
        return q7Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.e != v8.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w8)) {
            return false;
        }
        w8 w8Var = (w8) obj;
        return w8Var.a == this.a && w8Var.b == this.b && w8Var.c == this.c && w8Var.d == this.d && w8Var.e == this.e && w8Var.f == this.f;
    }

    public final int hashCode() {
        return Objects.hash(w8.class, Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(this.e);
        sb.append(", hashType: ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.c);
        sb.append("-byte IV, and ");
        sb.append(this.d);
        sb.append("-byte tags, and ");
        sb.append(this.a);
        sb.append("-byte AES key, and ");
        return pk4.n(sb, this.b, "-byte HMAC key)");
    }
}
