package ads_mobile_sdk;

import android.content.Context;
import defpackage.gr4;
import defpackage.m81;
import defpackage.mk5;
import defpackage.sj4;
import defpackage.tu4;
import defpackage.wx4;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p21 extends vn0 {
    public final t11 D;
    public final defpackage.vh2 E;
    public final x F;
    public final bs0 G;
    public int H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p21(t11 t11Var, bs0 bs0Var, defpackage.vh2 vh2Var, x xVar, Context context, defpackage.kf0 kf0Var, ye0 ye0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, tu4 tu4Var, String str, dr0 dr0Var, gr4 gr4Var) {
        super(context, kf0Var, ye0Var, kf0Var2, cm0Var, tu4Var, str, dr0Var, gr4Var);
        t11Var.getClass();
        bs0Var.getClass();
        vh2Var.getClass();
        xVar.getClass();
        context.getClass();
        kf0Var.getClass();
        ye0Var.getClass();
        kf0Var2.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        str.getClass();
        dr0Var.getClass();
        gr4Var.getClass();
        this.D = t11Var;
        this.E = vh2Var;
        this.F = xVar;
        this.G = bs0Var;
        this.H = -1;
        a(bs0Var);
        m();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.vn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.k21
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.k21 r0 = (ads_mobile_sdk.k21) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.k21 r0 = new ads_mobile_sdk.k21
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 1
            y44 r4 = defpackage.y44.a
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ads_mobile_sdk.p21 r5 = r0.a
            defpackage.wx4.L(r6)
            goto L42
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L30:
            defpackage.wx4.L(r6)
            r0.a = r5
            r0.d = r3
            ads_mobile_sdk.bs0 r6 = r5.j()
            r6.m = r2
            lf0 r6 = defpackage.lf0.a
            if (r4 != r6) goto L42
            return r6
        L42:
            java.util.concurrent.atomic.AtomicBoolean r6 = r5.n
            boolean r6 = r6.get()
            if (r6 == 0) goto L75
            sj4 r6 = ads_mobile_sdk.dr0.f
            cg2 r6 = defpackage.cg2.b
            ye0 r0 = r0.getContext()
            ye0 r6 = r6.plus(r0)
            sp4 r0 = ads_mobile_sdk.l33.b
            ye0 r6 = r6.minusKey(r0)
            tx r0 = defpackage.tx.q
            ye0 r6 = r6.minusKey(r0)
            tx r0 = defpackage.tx.y
            ye0 r6 = r6.minusKey(r0)
            ce0 r6 = defpackage.wx4.e(r6)
            ads_mobile_sdk.j21 r0 = new ads_mobile_sdk.j21
            r0.<init>(r5, r2)
            r5 = 3
            defpackage.mk5.T(r6, r2, r0, r5)
        L75:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.p21.a(ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.vn0
    public final Object c(defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new m21(this, null), 3);
        return y44.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r7.a(r8, r0) == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.n21
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.n21 r0 = (ads_mobile_sdk.n21) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.n21 r0 = new ads_mobile_sdk.n21
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r8)
            goto L67
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L31:
            com.google.gson.a r7 = r0.b
            ads_mobile_sdk.p21 r1 = r0.a
            defpackage.wx4.L(r8)
            r6 = r8
            r8 = r7
            r7 = r1
            r1 = r6
            goto L54
        L3d:
            defpackage.wx4.L(r8)
            com.google.gson.a r8 = new com.google.gson.a
            r8.<init>()
            ads_mobile_sdk.t11 r1 = r7.D
            r0.a = r7
            r0.b = r8
            r0.e = r4
            java.lang.Object r1 = r1.i(r0)
            if (r1 != r5) goto L54
            goto L66
        L54:
            java.lang.String r8 = r8.i(r1)
            ads_mobile_sdk.bs0 r7 = r7.G
            r0.a = r2
            r0.b = r2
            r0.e = r3
            java.lang.Object r7 = r7.a(r8, r0)
            if (r7 != r5) goto L67
        L66:
            return r5
        L67:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.p21.d(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.o21
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.o21 r0 = (ads_mobile_sdk.o21) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.o21 r0 = new ads_mobile_sdk.o21
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ads_mobile_sdk.p21 r4 = r0.a
            defpackage.wx4.L(r5)
            goto L3e
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r5)
            r0.a = r4
            r0.d = r2
            java.lang.Object r5 = r4.d(r0)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L3e
            return r0
        L3e:
            ads_mobile_sdk.x r5 = r4.F
            android.app.Activity r5 = r5.b()
            if (r5 == 0) goto L47
            goto L49
        L47:
            android.content.Context r5 = r4.a
        L49:
            boolean r4 = r4.a(r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.p21.e(ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.vn0
    public final bs0 j() {
        return this.G;
    }

    @Override // ads_mobile_sdk.vn0
    public final int k() {
        return this.H;
    }

    @Override // ads_mobile_sdk.vn0
    public final void a(int i) {
        this.H = i;
    }

    @Override // ads_mobile_sdk.vn0, defpackage.nz4
    public final Object a(m81 m81Var, defpackage.ee0 ee0Var) {
        sj4 sj4Var = dr0.f;
        mk5.T(wx4.e(defpackage.cg2.b.plus(ee0Var.getContext()).minusKey(l33.b).minusKey(defpackage.tx.q).minusKey(defpackage.tx.y)), null, new l21(this, null), 3);
        return y44.a;
    }
}
