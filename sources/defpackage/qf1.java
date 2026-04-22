package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qf1 extends l22 {
    public final int a;
    public final int b;
    public final pf1 c;
    public final of1 d;

    public qf1(int i, int i2, pf1 pf1Var, of1 of1Var) {
        this.a = i;
        this.b = i2;
        this.c = pf1Var;
        this.d = of1Var;
    }

    public static o14 b() {
        o14 o14Var = new o14(18, false);
        o14Var.b = null;
        o14Var.c = null;
        o14Var.d = null;
        o14Var.e = pf1.e;
        return o14Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.c != pf1.e;
    }

    public final int c() {
        pf1 pf1Var = pf1.e;
        int i = this.b;
        pf1 pf1Var2 = this.c;
        if (pf1Var2 == pf1Var) {
            return i;
        }
        if (pf1Var2 == pf1.b) {
            return i + 5;
        }
        if (pf1Var2 == pf1.c) {
            return i + 5;
        }
        if (pf1Var2 == pf1.d) {
            return i + 5;
        }
        xw.p("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qf1)) {
            return false;
        }
        qf1 qf1Var = (qf1) obj;
        return qf1Var.a == this.a && qf1Var.c() == c() && qf1Var.c == this.c && qf1Var.d == this.d;
    }

    public final int hashCode() {
        return Objects.hash(qf1.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.c);
        sb.append(", hashType: ");
        sb.append(this.d);
        sb.append(", ");
        sb.append(this.b);
        sb.append("-byte tags, and ");
        return pk4.n(sb, this.a, "-byte key)");
    }
}
