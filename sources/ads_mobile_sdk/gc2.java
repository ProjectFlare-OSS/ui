package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.jc2;
import defpackage.nv4;
import defpackage.rj3;
import defpackage.ts4;
import defpackage.y44;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 extends db2 {
    public static final /* synthetic */ defpackage.dr1[] y;
    public final Context o;
    public final ye0 p;
    public final ye0 q;
    public final nv4 r;
    public final xf2 s;
    public final gf0 t;
    public final defpackage.lq u;
    public final cd1 v;
    public final oy2 w;
    public vh2 x;

    static {
        jc2 jc2Var = new jc2(gc2.class, "refreshCallback", "getRefreshCallback()Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdRefreshCallback;", 0);
        defpackage.x33.a.getClass();
        y = new defpackage.dr1[]{jc2Var};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc2(Context context, ye0 ye0Var, ye0 ye0Var2, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, cw4 cw4Var, xf2 xf2Var, gf0 gf0Var, defpackage.lq lqVar, e33 e33Var, cm0 cm0Var, kk2 kk2Var, String str, rh2 rh2Var, String str2, boolean z, d01 d01Var, rj3 rj3Var) {
        super(kf0Var, kf0Var2, e33Var, cm0Var, kk2Var, str, rh2Var, lqVar, z, str2, d01Var, rj3Var);
        context.getClass();
        ye0Var.getClass();
        ye0Var2.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        cw4Var.getClass();
        xf2Var.getClass();
        gf0Var.getClass();
        lqVar.getClass();
        e33Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        str.getClass();
        rh2Var.getClass();
        str2.getClass();
        d01Var.getClass();
        rj3Var.getClass();
        this.o = context;
        this.p = ye0Var;
        this.q = ye0Var2;
        this.r = cw4Var;
        this.s = xf2Var;
        this.t = gf0Var;
        this.u = lqVar;
        this.v = new cd1();
        this.w = new oy2(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.gc2 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.rb2
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.rb2 r0 = (ads_mobile_sdk.rb2) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.rb2 r0 = new ads_mobile_sdk.rb2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 0
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r7)
            return r7
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L31:
            ads_mobile_sdk.gc2 r6 = r0.b
            ads_mobile_sdk.gc2 r1 = r0.a
            defpackage.wx4.L(r7)
            goto L55
        L39:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.vh2 r7 = r6.x
            if (r7 != 0) goto L61
            ye0 r7 = r6.p
            ads_mobile_sdk.sb2 r1 = new ads_mobile_sdk.sb2
            r1.<init>(r6, r3)
            r0.a = r6
            r0.b = r6
            r0.e = r4
            java.lang.Object r7 = defpackage.mk5.p0(r7, r1, r0)
            if (r7 != r5) goto L54
            goto Lc3
        L54:
            r1 = r6
        L55:
            ads_mobile_sdk.vh2 r7 = (ads_mobile_sdk.vh2) r7
            r6.getClass()
            r7.getClass()
            r6.x = r7
            r4 = 0
            r6 = r1
        L61:
            ads_mobile_sdk.e33 r7 = r6.c
            r7.getClass()
            ads_mobile_sdk.e91 r1 = new ads_mobile_sdk.e91
            r1.<init>()
            r7.b = r1
            ads_mobile_sdk.eg2 r1 = new ads_mobile_sdk.eg2
            r1.<init>()
            r7.c = r1
            ads_mobile_sdk.o6 r1 = new ads_mobile_sdk.o6
            r1.<init>()
            r7.d = r1
            nv4 r7 = r6.r
            java.lang.Object r7 = r7.get()
            r7.getClass()
            qt4 r7 = (defpackage.qt4) r7
            lq r1 = r6.u
            qt4 r7 = r6.a(r7, r1)
            ads_mobile_sdk.o80 r7 = (ads_mobile_sdk.o80) r7
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r7.m = r1
            ads_mobile_sdk.ag2 r1 = new ads_mobile_sdk.ag2
            ads_mobile_sdk.xf2 r4 = r6.s
            r1.<init>(r4)
            r7.l = r1
            ads_mobile_sdk.xf2 r1 = r6.s
            r1.getClass()
            r7.k = r1
            lq r6 = r6.u
            r6.getClass()
            r7.n = r6
            ads_mobile_sdk.p80 r6 = r7.a()
            cw4 r6 = r6.z0
            java.lang.Object r6 = r6.get()
            ads_mobile_sdk.g51 r6 = (ads_mobile_sdk.g51) r6
            r0.a = r3
            r0.b = r3
            r0.e = r2
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r5) goto Lc4
        Lc3:
            return r5
        Lc4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc2.b(ads_mobile_sdk.gc2, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ev4 r11, defpackage.e73 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof ads_mobile_sdk.wb2
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.wb2 r0 = (ads_mobile_sdk.wb2) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.wb2 r0 = new ads_mobile_sdk.wb2
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.c
            int r1 = r0.e
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            y44 r6 = defpackage.y44.a
            r7 = 0
            lf0 r8 = defpackage.lf0.a
            if (r1 == 0) goto L4e
            if (r1 == r5) goto L46
            if (r1 == r4) goto L3e
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            defpackage.wx4.L(r13)
            goto Lbe
        L34:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r7
        L3a:
            defpackage.wx4.L(r13)
            goto La5
        L3e:
            ev4 r10 = r0.b
            ads_mobile_sdk.gc2 r11 = r0.a
            defpackage.wx4.L(r13)
            goto L8d
        L46:
            ev4 r11 = r0.b
            ads_mobile_sdk.gc2 r10 = r0.a
            defpackage.wx4.L(r13)
            goto L76
        L4e:
            defpackage.wx4.L(r13)
            boolean r13 = r11 instanceof ads_mobile_sdk.op0
            if (r13 == 0) goto La6
            ads_mobile_sdk.e33 r12 = r10.c
            r13 = r11
            ads_mobile_sdk.op0 r13 = (ads_mobile_sdk.op0) r13
            java.lang.Object r1 = r13.b
            ads_mobile_sdk.a61 r1 = (ads_mobile_sdk.a61) r1
            ads_mobile_sdk.e33 r1 = r1.a()
            r12.a(r1)
            java.lang.Object r12 = r13.b
            ads_mobile_sdk.a61 r12 = (ads_mobile_sdk.a61) r12
            r0.a = r10
            r0.b = r11
            r0.e = r5
            java.lang.Object r12 = r12.a(r0)
            if (r12 != r8) goto L76
            goto Lbd
        L76:
            r12 = r11
            ads_mobile_sdk.op0 r12 = (ads_mobile_sdk.op0) r12
            java.lang.Object r12 = r12.b
            ads_mobile_sdk.a61 r12 = (ads_mobile_sdk.a61) r12
            r0.a = r10
            r0.b = r11
            r0.e = r4
            java.lang.Object r12 = r10.a(r12, r0)
            if (r12 != r8) goto L8a
            goto Lbd
        L8a:
            r9 = r11
            r11 = r10
            r10 = r9
        L8d:
            kf0 r12 = r11.b
            ye0 r12 = r12.j()
            ads_mobile_sdk.ac2 r13 = new ads_mobile_sdk.ac2
            r13.<init>(r11, r10, r7)
            r0.a = r7
            r0.b = r7
            r0.e = r3
            java.lang.Object r10 = defpackage.mk5.p0(r12, r13, r0)
            if (r10 != r8) goto La5
            goto Lbd
        La5:
            return r6
        La6:
            boolean r13 = r11 instanceof ads_mobile_sdk.ip0
            if (r13 == 0) goto Lbe
            kf0 r13 = r10.b
            ye0 r13 = r13.j()
            ads_mobile_sdk.dc2 r1 = new ads_mobile_sdk.dc2
            r1.<init>(r12, r10, r11, r7)
            r0.e = r2
            java.lang.Object r10 = defpackage.mk5.p0(r13, r1, r0)
            if (r10 != r8) goto Lbe
        Lbd:
            return r8
        Lbe:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc2.a(ev4, e73, ee0):java.lang.Object");
    }

    public final cd1 c() {
        return this.v;
    }

    @Override // ads_mobile_sdk.db2
    public final Object a(pa2 pa2Var) {
        return b(this, pa2Var);
    }

    @Override // ads_mobile_sdk.db2
    public final Object a(ts4 ts4Var, ma2 ma2Var) {
        return a(this, (a61) ts4Var, ma2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.gc2 r8, ads_mobile_sdk.a61 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ads_mobile_sdk.vb2
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.vb2 r0 = (ads_mobile_sdk.vb2) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.vb2 r0 = new ads_mobile_sdk.vb2
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L3a
            if (r1 == r5) goto L34
            if (r1 != r4) goto L2e
            defpackage.wx4.L(r10)
            goto L87
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r6
        L34:
            ads_mobile_sdk.gc2 r8 = r0.a
            defpackage.wx4.L(r10)
            goto L73
        L3a:
            defpackage.wx4.L(r10)
            java.util.concurrent.atomic.AtomicBoolean r10 = r8.m
            r10.set(r3)
            r8.n = r6
            ads_mobile_sdk.cd1 r10 = r8.v
            boolean r10 = r10.b()
            if (r10 == 0) goto L57
            ads_mobile_sdk.cd1 r10 = r8.v
            java.lang.String r1 = "The backing field has not yet been initialized."
            java.lang.Object r10 = r10.a(r1)
            ads_mobile_sdk.a61 r10 = (ads_mobile_sdk.a61) r10
            goto L58
        L57:
            r10 = r6
        L58:
            ads_mobile_sdk.cd1 r1 = r8.v
            r1.a(r9)
            r0.a = r8
            r0.d = r5
            ye0 r1 = r8.p
            ads_mobile_sdk.fc2 r5 = new ads_mobile_sdk.fc2
            r5.<init>(r10, r8, r9, r6)
            java.lang.Object r9 = defpackage.mk5.p0(r1, r5, r0)
            if (r9 != r7) goto L6f
            goto L70
        L6f:
            r9 = r2
        L70:
            if (r9 != r7) goto L73
            goto L86
        L73:
            ads_mobile_sdk.xf2 r9 = r8.s
            rj3 r10 = r8.l
            r0.a = r6
            r0.d = r4
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>(r3)
            java.lang.Object r8 = r9.a(r8, r1, r10, r0)
            if (r8 != r7) goto L87
        L86:
            return r7
        L87:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc2.a(ads_mobile_sdk.gc2, ads_mobile_sdk.a61, ee0):java.lang.Object");
    }

    public final vh2 b() {
        vh2 vh2Var = this.x;
        if (vh2Var != null) {
            return vh2Var;
        }
        defpackage.um1.w("adFrame");
        throw null;
    }

    @Override // ads_mobile_sdk.db2
    public final Object b(defpackage.ee0 ee0Var) {
        Object objA;
        return (this.m.get() && this.n != null && (objA = this.s.a(this, this.m, this.l, ee0Var)) == defpackage.lf0.a) ? objA : y44.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r8 == r6) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.gc2 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof ads_mobile_sdk.ub2
            if (r0 == 0) goto L16
            r0 = r8
            ads_mobile_sdk.ub2 r0 = (ads_mobile_sdk.ub2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.c = r1
            goto L1b
        L16:
            ads_mobile_sdk.ub2 r0 = new ads_mobile_sdk.ub2
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            defpackage.wx4.L(r8)     // Catch: java.lang.Exception -> L2f
            goto L52
        L2f:
            r7 = move-exception
            goto L62
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r5
        L37:
            defpackage.wx4.L(r8)     // Catch: java.lang.Exception -> L2f
            goto L47
        L3b:
            defpackage.wx4.L(r8)
            r0.c = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = b(r7, r0)     // Catch: java.lang.Exception -> L2f
            if (r8 != r6) goto L47
            goto L51
        L47:
            i31 r8 = (defpackage.i31) r8     // Catch: java.lang.Exception -> L2f
            r0.c = r3     // Catch: java.lang.Exception -> L2f
            java.lang.Object r8 = defpackage.ow.p(r8, r0)     // Catch: java.lang.Exception -> L2f
            if (r8 != r6) goto L52
        L51:
            return r6
        L52:
            gm2 r8 = (defpackage.gm2) r8     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = r8.a     // Catch: java.lang.Exception -> L2f
            ev4 r7 = (defpackage.ev4) r7     // Catch: java.lang.Exception -> L2f
            boolean r0 = r7 instanceof ads_mobile_sdk.ip0     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L61
            ads_mobile_sdk.ip0 r7 = (ads_mobile_sdk.ip0) r7     // Catch: java.lang.Exception -> L2f
            ads_mobile_sdk.r33.a(r7, r2)     // Catch: java.lang.Exception -> L2f
        L61:
            return r8
        L62:
            ads_mobile_sdk.p23 r8 = ads_mobile_sdk.c33.a()
            ads_mobile_sdk.h32 r0 = r8.e()
            r0.m = r2
            r8.a(r7)
            gm2 r8 = new gm2
            ads_mobile_sdk.jp0 r0 = new ads_mobile_sdk.jp0
            r1 = 6
            r0.<init>(r7, r5, r5, r1)
            r8.<init>(r0, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc2.a(ads_mobile_sdk.gc2, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.a61 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.ec2
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.ec2 r0 = (ads_mobile_sdk.ec2) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.ec2 r0 = new ads_mobile_sdk.ec2
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L31
            if (r2 != r3) goto L2b
            ads_mobile_sdk.a61 r8 = r0.a
            defpackage.wx4.L(r10)
            goto La2
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L31:
            defpackage.wx4.L(r10)
            ads_mobile_sdk.cd1 r10 = r8.v
            boolean r10 = r10.b()
            if (r10 == 0) goto L47
            ads_mobile_sdk.cd1 r10 = r8.v
            java.lang.String r2 = "The backing field has not yet been initialized."
            java.lang.Object r10 = r10.a(r2)
            ads_mobile_sdk.a61 r10 = (ads_mobile_sdk.a61) r10
            goto L48
        L47:
            r10 = r4
        L48:
            ads_mobile_sdk.cd1 r2 = r8.v
            r2.a(r9)
            if (r10 == 0) goto L8a
            ads_mobile_sdk.t32 r2 = r10.c()
            java.util.concurrent.atomic.AtomicLong r2 = r2.a
            long r5 = r2.get()
            ads_mobile_sdk.cd1 r2 = r8.v
            java.lang.String r7 = "The backing field has not yet been initialized."
            java.lang.Object r2 = r2.a(r7)
            ads_mobile_sdk.a61 r2 = (ads_mobile_sdk.a61) r2
            ads_mobile_sdk.t32 r2 = r2.c()
            java.util.concurrent.atomic.AtomicLong r2 = r2.a
            r2.set(r5)
            ads_mobile_sdk.pd0 r2 = r10.h()
            monitor-enter(r2)
            monitor-exit(r2)
            ads_mobile_sdk.pd0 r2 = r10.h()
            r2.a(r4)
            ads_mobile_sdk.cd1 r2 = r8.v
            java.lang.String r5 = "The backing field has not yet been initialized."
            java.lang.Object r2 = r2.a(r5)
            ads_mobile_sdk.a61 r2 = (ads_mobile_sdk.a61) r2
            ads_mobile_sdk.pd0 r2 = r2.h()
            r2.a(r4)
        L8a:
            r0.a = r10
            r0.d = r3
            ye0 r2 = r8.p
            ads_mobile_sdk.fc2 r3 = new ads_mobile_sdk.fc2
            r3.<init>(r10, r8, r9, r4)
            java.lang.Object r8 = defpackage.mk5.p0(r2, r3, r0)
            if (r8 != r1) goto L9c
            goto L9e
        L9c:
            y44 r8 = defpackage.y44.a
        L9e:
            if (r8 != r1) goto La1
            return r1
        La1:
            r8 = r10
        La2:
            if (r8 == 0) goto La7
            r8.destroy()
        La7:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.gc2.a(ads_mobile_sdk.a61, ee0):java.lang.Object");
    }
}
