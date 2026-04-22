package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rk1 extends yf2 {
    public static final ve S;
    public final dx3 Q;
    public qk1 R;

    static {
        ve veVarA = mk5.a();
        int i = s50.g;
        veVarA.q(s50.c);
        veVarA.w(1.0f);
        veVarA.x(1);
        S = veVarA;
    }

    public rk1(du1 du1Var) {
        super(du1Var);
        dx3 dx3Var = new dx3();
        dx3Var.e = 0;
        this.Q = dx3Var;
        dx3Var.i = this;
        this.R = du1Var.j != null ? new qk1(this) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.yf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0(defpackage.uf2 r17, long r18, defpackage.hf1 r20, int r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk1.F0(uf2, long, hf1, int, boolean):void");
    }

    @Override // defpackage.yf2
    public final void P0(xz xzVar, mc1 mc1Var) {
        du1 du1Var = this.o;
        ed edVarM = rx.M(du1Var);
        wc2 wc2VarT = du1Var.t();
        Object[] objArr = wc2VarT.a;
        int i = wc2VarT.c;
        for (int i2 = 0; i2 < i; i2++) {
            du1 du1Var2 = (du1) objArr[i2];
            if (du1Var2.D()) {
                du1Var2.j(xzVar, mc1Var);
            }
        }
        if (edVarM.getShowLayoutBounds()) {
            long j = this.d;
            xzVar.c(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, S);
        }
    }

    @Override // defpackage.rs2
    public final void R(long j, float f, q81 q81Var) {
        Q0(j, f, q81Var);
        if (this.j) {
            return;
        }
        this.o.G.p.X();
    }

    @Override // defpackage.t02
    public final int V(vf1 vf1Var) {
        qk1 qk1Var = this.R;
        if (qk1Var != null) {
            return qk1Var.V(vf1Var);
        }
        t52 t52Var = this.o.G.p;
        eu1 eu1Var = t52Var.w;
        if (t52Var.g.d == au1.a) {
            eu1Var.f = true;
            if (eu1Var.b) {
                t52Var.u = true;
                t52Var.v = true;
            }
        } else {
            eu1Var.g = true;
        }
        rk1 rk1VarC = t52Var.c();
        boolean z = rk1VarC.k;
        rk1VarC.k = true;
        t52Var.y();
        rk1VarC.k = z;
        Integer num = (Integer) eu1Var.i.get(vf1Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.p52
    public final rs2 p(long j) {
        List listF;
        T(j);
        du1 du1Var = this.o;
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((du1) objArr[i2]).G.p.m = bu1.c;
        }
        u52 u52Var = du1Var.x;
        t52 t52Var = du1Var.G.p;
        wc2 wc2Var = t52Var.x;
        gu1 gu1Var = t52Var.g;
        gu1Var.a.W();
        if (t52Var.y) {
            du1 du1Var2 = gu1Var.a;
            wc2 wc2VarU2 = du1Var2.u();
            Object[] objArr2 = wc2VarU2.a;
            int i3 = wc2VarU2.c;
            for (int i4 = 0; i4 < i3; i4++) {
                du1 du1Var3 = (du1) objArr2[i4];
                if (wc2Var.c <= i4) {
                    wc2Var.b(du1Var3.G.p);
                } else {
                    t52 t52Var2 = du1Var3.G.p;
                    Object[] objArr3 = wc2Var.a;
                    Object obj = objArr3[i4];
                    objArr3[i4] = t52Var2;
                }
            }
            wc2Var.m(((tc2) du1Var2.l()).a.c, wc2Var.c);
            t52Var.y = false;
            listF = wc2Var.f();
        } else {
            listF = wc2Var.f();
        }
        T0(u52Var.a(this, listF, j));
        K0();
        return this;
    }

    @Override // defpackage.yf2
    public final void u0() {
        if (this.R == null) {
            this.R = new qk1(this);
        }
    }

    @Override // defpackage.yf2
    public final v02 x0() {
        return this.R;
    }

    @Override // defpackage.yf2
    public final w92 z0() {
        return this.Q;
    }
}
