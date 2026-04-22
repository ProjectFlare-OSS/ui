package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ex1 implements ng3 {
    public final ng3 a;
    public final ng3 b;

    public ex1(ng3 ng3Var, ng3 ng3Var2) {
        ng3Var.getClass();
        ng3Var2.getClass();
        this.a = ng3Var;
        this.b = ng3Var2;
    }

    @Override // defpackage.ng3
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.ng3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ng3
    public final int d(String str) {
        str.getClass();
        Integer numL = is3.L(str);
        if (numL != null) {
            return numL.intValue();
        }
        xw.l(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.ng3
    public final n52 e() {
        return ls3.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex1)) {
            return false;
        }
        ex1 ex1Var = (ex1) obj;
        return um1.d(this.a, ex1Var.a) && um1.d(this.b, ex1Var.b);
    }

    @Override // defpackage.ng3
    public final int f() {
        return 2;
    }

    @Override // defpackage.ng3
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.ng3
    public final List getAnnotations() {
        return cw0.a;
    }

    @Override // defpackage.ng3
    public final List h(int i) {
        if (i >= 0) {
            return cw0.a;
        }
        xw.o(pk4.l(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.ng3
    public final ng3 i(int i) {
        if (i < 0) {
            xw.o(pk4.l(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        xw.p("Unreached");
        return null;
    }

    @Override // defpackage.ng3
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.ng3
    public final boolean j(int i) {
        if (i >= 0) {
            return false;
        }
        xw.o(pk4.l(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
