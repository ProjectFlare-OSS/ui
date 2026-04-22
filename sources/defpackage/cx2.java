package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cx2 implements ng3 {
    public final String a;
    public final xw2 b;

    public cx2(String str, xw2 xw2Var) {
        xw2Var.getClass();
        this.a = str;
        this.b = xw2Var;
    }

    @Override // defpackage.ng3
    public final String a() {
        return this.a;
    }

    @Override // defpackage.ng3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ng3
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.ng3
    public final n52 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx2)) {
            return false;
        }
        cx2 cx2Var = (cx2) obj;
        return this.a.equals(cx2Var.a) && um1.d(this.b, cx2Var.b);
    }

    @Override // defpackage.ng3
    public final int f() {
        return 0;
    }

    @Override // defpackage.ng3
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.ng3
    public final List getAnnotations() {
        return cw0.a;
    }

    @Override // defpackage.ng3
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.ng3
    public final ng3 i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.ng3
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.ng3
    public final boolean j(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return s82.t(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
