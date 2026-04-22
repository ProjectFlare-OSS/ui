package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class og3 implements ng3, ry {
    public final ng3 a;
    public final String b;
    public final Set c;

    public og3(ng3 ng3Var) {
        ng3Var.getClass();
        this.a = ng3Var;
        this.b = ng3Var.a() + '?';
        this.c = t83.e(ng3Var);
    }

    @Override // defpackage.ng3
    public final String a() {
        return this.b;
    }

    @Override // defpackage.ry
    public final Set b() {
        return this.c;
    }

    @Override // defpackage.ng3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ng3
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.ng3
    public final n52 e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof og3) {
            return um1.d(this.a, ((og3) obj).a);
        }
        return false;
    }

    @Override // defpackage.ng3
    public final int f() {
        return this.a.f();
    }

    @Override // defpackage.ng3
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.ng3
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.ng3
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.ng3
    public final ng3 i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.ng3
    public final boolean isInline() {
        return this.a.isInline();
    }

    @Override // defpackage.ng3
    public final boolean j(int i) {
        return this.a.j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
