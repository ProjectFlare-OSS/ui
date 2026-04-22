package ads_mobile_sdk;

import defpackage.e73;
import defpackage.mk5;
import defpackage.nq3;
import defpackage.qt4;
import defpackage.rj3;
import defpackage.ts4;
import defpackage.xv4;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db2 {
    public final defpackage.kf0 a;
    public final defpackage.kf0 b;
    public final e33 c;
    public final cm0 d;
    public final kk2 e;
    public final String f;
    public final rh2 g;
    public final defpackage.rr h;
    public final boolean i;
    public final String j;
    public final d01 k;
    public final rj3 l;
    public final AtomicBoolean m;
    public xv4 n;

    public db2(defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, e33 e33Var, cm0 cm0Var, kk2 kk2Var, String str, rh2 rh2Var, defpackage.rr rrVar, boolean z, String str2, d01 d01Var, rj3 rj3Var) {
        kf0Var.getClass();
        kf0Var2.getClass();
        e33Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        str.getClass();
        rh2Var.getClass();
        str2.getClass();
        d01Var.getClass();
        rj3Var.getClass();
        this.a = kf0Var;
        this.b = kf0Var2;
        this.c = e33Var;
        this.d = cm0Var;
        this.e = kk2Var;
        this.f = str;
        this.g = rh2Var;
        this.h = rrVar;
        this.i = z;
        this.j = str2;
        this.k = d01Var;
        this.l = rj3Var;
        this.m = new AtomicBoolean(false);
    }

    public abstract Object a(pa2 pa2Var);

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        if (r10.b(r0) == r7) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.db2.a(ee0):java.lang.Object");
    }

    public Object b(defpackage.ee0 ee0Var) {
        return y44.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (r1.collect(r10, r0) == r5) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.db2 r8, defpackage.xv4 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof ads_mobile_sdk.ra2
            if (r0 == 0) goto L16
            r0 = r10
            ads_mobile_sdk.ra2 r0 = (ads_mobile_sdk.ra2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f = r1
            goto L1b
        L16:
            ads_mobile_sdk.ra2 r0 = new ads_mobile_sdk.ra2
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            defpackage.wx4.L(r10)
            goto Lac
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L35:
            ye0 r8 = r0.c
            xv4 r9 = r0.b
            ads_mobile_sdk.db2 r1 = r0.a
            defpackage.wx4.L(r10)
            goto L82
        L3f:
            defpackage.wx4.L(r10)
            kf0 r10 = r8.b
            ye0 r10 = r10.j()
            ju0 r1 = defpackage.ju0.f
            we0 r10 = r10.get(r1)
            boolean r1 = r10 instanceof defpackage.bf0
            if (r1 == 0) goto L55
            bf0 r10 = (defpackage.bf0) r10
            goto L56
        L55:
            r10 = r4
        L56:
            if (r10 == 0) goto L5f
            java.lang.String r1 = "Publisher Callback"
            bf0 r10 = r10.X(r3, r1)
            goto L60
        L5f:
            r10 = r4
        L60:
            if (r10 == 0) goto L63
            goto L69
        L63:
            kf0 r10 = r8.b
            ye0 r10 = r10.j()
        L69:
            cg2 r1 = defpackage.cg2.b
            ye0 r10 = r10.plus(r1)
            r0.a = r8
            r0.b = r9
            r0.c = r10
            r0.f = r3
            java.lang.Object r1 = r8.a(r0)
            if (r1 != r5) goto L7e
            goto Lab
        L7e:
            r7 = r1
            r1 = r8
            r8 = r10
            r10 = r7
        L82:
            i31 r10 = (defpackage.i31) r10
            ads_mobile_sdk.ua2 r3 = new ads_mobile_sdk.ua2
            r3.<init>(r8, r9, r4)
            n31 r6 = new n31
            r6.<init>(r10, r3)
            ads_mobile_sdk.xa2 r10 = new ads_mobile_sdk.xa2
            r10.<init>(r1, r8, r9, r4)
            pt r1 = new pt
            r1.<init>(r6, r10, r2)
            ads_mobile_sdk.cb2 r10 = new ads_mobile_sdk.cb2
            r10.<init>(r8, r9)
            r0.a = r4
            r0.b = r4
            r0.c = r4
            r0.f = r2
            java.lang.Object r8 = r1.collect(r10, r0)
            if (r8 != r5) goto Lac
        Lab:
            return r5
        Lac:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.db2.a(ads_mobile_sdk.db2, xv4, ee0):java.lang.Object");
    }

    public final qt4 a(qt4 qt4Var, defpackage.h6 h6Var) {
        qt4Var.getClass();
        h6Var.getClass();
        return (qt4) ((qt4) ((qt4) ((qt4) ((qt4) ((qt4) ((qt4) ((qt4) ((qt4) qt4Var.a(this.c.a)).a(this.c.b)).a(this.g)).a(h6Var)).a(this.i)).a(this.k)).a(new ke2())).b(false)).a(new d6());
    }

    public static defpackage.zy1 a(ip0 ip0Var, e73 e73Var) {
        ip0Var.getClass();
        return new defpackage.zy1(ip0Var.a().a(), defpackage.nl1.e(ip0Var), e73Var);
    }

    public final e33 a() {
        return this.c;
    }

    public final Object a(c12 c12Var) {
        return a(this, c12Var);
    }

    public final void a(xv4 xv4Var, boolean z) {
        xv4Var.getClass();
        if (z) {
            this.m.set(true);
            this.n = xv4Var;
        }
        defpackage.kf0 kf0Var = this.a;
        ka2 ka2Var = new ka2(this, xv4Var, null);
        kf0Var.getClass();
        q33 q33Var = new q33(ka2Var, null);
        defpackage.zv0 zv0Var = defpackage.zv0.a;
        nq3 nq3VarT = mk5.T(kf0Var, zv0Var, q33Var, 2);
        defpackage.kf0 kf0Var2 = this.b;
        ia2 ia2Var = new ia2(this, nq3VarT, null);
        kf0Var2.getClass();
        mk5.T(kf0Var2, zv0Var, new q33(ia2Var, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.db2 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.ja2
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.ja2 r0 = (ads_mobile_sdk.ja2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.ja2 r0 = new ads_mobile_sdk.ja2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r7)
            return r7
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            defpackage.wx4.L(r7)
            goto L4c
        L35:
            defpackage.wx4.L(r7)
            r0.c = r4
            kf0 r7 = r6.a
            ye0 r7 = r7.j()
            ads_mobile_sdk.la2 r1 = new ads_mobile_sdk.la2
            r1.<init>(r6, r2)
            java.lang.Object r7 = defpackage.mk5.p0(r7, r1, r0)
            if (r7 != r5) goto L4c
            goto L56
        L4c:
            i31 r7 = (defpackage.i31) r7
            r0.c = r3
            java.lang.Object r6 = defpackage.ow.p(r7, r0)
            if (r6 != r5) goto L57
        L56:
            return r5
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.db2.a(ads_mobile_sdk.db2, ee0):java.lang.Object");
    }

    public Object a(ts4 ts4Var, ma2 ma2Var) {
        return y44.a;
    }
}
