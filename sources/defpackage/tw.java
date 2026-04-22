package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tw implements u52 {
    public final zs a;
    public final boolean b;

    public tw(zs zsVar, boolean z) {
        this.a = zsVar;
        this.b = z;
    }

    @Override // defpackage.u52
    public final s02 a(final t02 t02Var, final List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        dw0 dw0Var = dw0.a;
        if (zIsEmpty) {
            return t02Var.k0(dd0.g(j), dd0.f(j), dw0Var, new qw(0));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final p52 p52Var = (p52) list.get(0);
            p52Var.q();
            final rs2 rs2VarP = p52Var.p(j2);
            final int iMax = Math.max(dd0.g(j), rs2VarP.b);
            final int iMax2 = Math.max(dd0.f(j), rs2VarP.c);
            return t02Var.k0(iMax, iMax2, dw0Var, new q81() { // from class: rw
                @Override // defpackage.q81
                public final Object invoke(Object obj) {
                    pw.a((qs2) obj, rs2VarP, p52Var, t02Var.c0(), iMax, iMax2, this.a);
                    return y44.a;
                }
            });
        }
        final rs2[] rs2VarArr = new rs2[list.size()];
        final t33 t33Var = new t33();
        t33Var.a = dd0.g(j);
        final t33 t33Var2 = new t33();
        t33Var2.a = dd0.f(j);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            p52 p52Var2 = (p52) list.get(i);
            p52Var2.q();
            rs2 rs2VarP2 = p52Var2.p(j2);
            rs2VarArr[i] = rs2VarP2;
            t33Var.a = Math.max(t33Var.a, rs2VarP2.b);
            t33Var2.a = Math.max(t33Var2.a, rs2VarP2.c);
        }
        return t02Var.k0(t33Var.a, t33Var2.a, dw0Var, new q81() { // from class: sw
            @Override // defpackage.q81
            public final Object invoke(Object obj) {
                qs2 qs2Var = (qs2) obj;
                rs2[] rs2VarArr2 = rs2VarArr;
                int length = rs2VarArr2.length;
                int i2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i2;
                    rs2 rs2Var = rs2VarArr2[i3];
                    rs2Var.getClass();
                    pw.a(qs2Var, rs2Var, (p52) list.get(i4), t02Var.c0(), t33Var.a, t33Var2.a, this.a);
                    i3++;
                    i2 = i4 + 1;
                }
                return y44.a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw)) {
            return false;
        }
        tw twVar = (tw) obj;
        return this.a.equals(twVar.a) && this.b == twVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
