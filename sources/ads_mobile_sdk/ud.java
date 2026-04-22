package ads_mobile_sdk;

import defpackage.ir4;
import defpackage.j10;
import defpackage.mr4;
import defpackage.vl4;
import defpackage.wi4;
import defpackage.yc2;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ud extends lz0 implements ir4 {
    public final defpackage.kf0 c;
    public final defpackage.kf0 d;
    public final cm0 e;
    public final mr4 f;
    public final vl4 g;
    public final pc h;
    public final xc i;
    public final kk2 j;
    public long k;
    public long l;
    public long m;
    public final AtomicBoolean n;
    public defpackage.ep1 o;
    public defpackage.ep1 p;
    public cd q;
    public final wi4 r;
    public xp0 s;
    public String t;
    public final yc2 u;
    public long v;
    public final j10 w;
    public final yc2 x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, cm0 cm0Var, mr4 mr4Var, vl4 vl4Var, pc pcVar, xc xcVar, kk2 kk2Var) {
        super((iq0) null, 1);
        kf0Var.getClass();
        kf0Var2.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        vl4Var.getClass();
        pcVar.getClass();
        xcVar.getClass();
        kk2Var.getClass();
        this.c = kf0Var;
        this.d = kf0Var2;
        this.e = cm0Var;
        this.f = mr4Var;
        this.g = vl4Var;
        this.h = pcVar;
        this.i = xcVar;
        this.j = kk2Var;
        int i = defpackage.es0.d;
        this.k = 0L;
        this.l = 0L;
        this.m = 0L;
        this.n = new AtomicBoolean(false);
        this.q = cd.NO_ANR;
        this.r = dq0.o();
        this.u = defpackage.ll0.a();
        this.v = 0L;
        this.w = defpackage.nl1.a(0, 7, null);
        this.x = defpackage.ll0.a();
        this.y = true;
        this.z = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[PHI: r2
      0x004c: PHI (r2v4 ads_mobile_sdk.ud) = (r2v2 ads_mobile_sdk.ud), (r2v5 ads_mobile_sdk.ud) binds: [B:14:0x0035, B:31:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[PHI: r2
      0x00ba: PHI (r2v5 ads_mobile_sdk.ud) = (r2v3 ads_mobile_sdk.ud), (r2v7 ads_mobile_sdk.ud) binds: [B:28:0x00b7, B:17:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00c2 -> B:19:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(ads_mobile_sdk.ud r19, defpackage.ee0 r20) {
        /*
            r0 = r20
            r19.getClass()
            boolean r1 = r0 instanceof ads_mobile_sdk.rd
            if (r1 == 0) goto L1a
            r1 = r0
            ads_mobile_sdk.rd r1 = (ads_mobile_sdk.rd) r1
            int r2 = r1.d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1a
            int r2 = r2 - r3
            r1.d = r2
            r2 = r19
            goto L21
        L1a:
            ads_mobile_sdk.rd r1 = new ads_mobile_sdk.rd
            r2 = r19
            r1.<init>(r2, r0)
        L21:
            java.lang.Object r0 = r1.b
            int r3 = r1.d
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            lf0 r8 = defpackage.lf0.a
            if (r3 == 0) goto L35
            if (r3 == r7) goto L46
            if (r3 == r6) goto L3f
            if (r3 != r5) goto L39
            ads_mobile_sdk.ud r2 = r1.a
        L35:
            defpackage.wx4.L(r0)
            goto L4c
        L39:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            return r4
        L3f:
            ads_mobile_sdk.ud r2 = r1.a
            defpackage.wx4.L(r0)
            goto Lba
        L46:
            ads_mobile_sdk.ud r2 = r1.a
            defpackage.wx4.L(r0)
            goto L5f
        L4c:
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.n
            boolean r0 = r0.get()
            if (r0 == 0) goto Lc5
            r1.a = r2
            r1.d = r7
            java.lang.Object r0 = r2.g(r1)
            if (r0 != r8) goto L5f
            goto Lc4
        L5f:
            es0 r0 = (defpackage.es0) r0
            long r9 = r0.a
            hf3 r12 = new hf3
            ye0 r0 = r1.getContext()
            r12.<init>(r0)
            hu4 r0 = new hu4
            r0.<init>(r7, r4, r7)
            long r9 = defpackage.rx.N(r9)
            defpackage.a74.u(r12, r9, r0)
            j10 r0 = r2.w
            l92 r0 = r0.f()
            lf r3 = new lf
            r9 = 4
            r3.<init>(r6, r4, r9)
            ff3 r11 = new ff3
            java.lang.Object r9 = r0.b
            r13 = r9
            lx r13 = (defpackage.lx) r13
            jx r14 = defpackage.jx.a
            kx r15 = defpackage.kx.a
            java.lang.Object r0 = r0.c
            r18 = r0
            f91 r18 = (defpackage.f91) r18
            r16 = 0
            r17 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r0 = 0
            r12.f(r11, r0)
            r1.a = r2
            r1.d = r6
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.hf3.f
            java.lang.Object r0 = r0.get(r12)
            boolean r0 = r0 instanceof defpackage.ff3
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r12.c(r1)
            goto Lb7
        Lb3:
            java.lang.Object r0 = r12.d(r1)
        Lb7:
            if (r0 != r8) goto Lba
            goto Lc4
        Lba:
            r1.a = r2
            r1.d = r5
            java.lang.Object r0 = r2.h(r1)
            if (r0 != r8) goto L4c
        Lc4:
            return r8
        Lc5:
            y44 r0 = defpackage.y44.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.c(ads_mobile_sdk.ud, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
    
        if (r9 == r6) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, ads_mobile_sdk.xp0 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.kd
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.kd r0 = (ads_mobile_sdk.kd) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.kd r0 = new ads_mobile_sdk.kd
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 2
            r5 = 1
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L36
            if (r1 != r4) goto L30
            ads_mobile_sdk.ud r8 = r0.a
            defpackage.wx4.L(r11)
            goto Lb2
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r3
        L36:
            java.lang.String r9 = r0.b
            ads_mobile_sdk.ud r8 = r0.a
            defpackage.wx4.L(r11)
            goto L8a
        L3e:
            defpackage.wx4.L(r11)
            r10.getClass()
            wi4 r11 = r8.r
            rj4 r1 = ads_mobile_sdk.cq0.o()
            r1.getClass()
            r1.b()
            ads_mobile_sdk.ro0 r7 = r1.b
            ads_mobile_sdk.cq0 r7 = (ads_mobile_sdk.cq0) r7
            r7.getClass()
            ads_mobile_sdk.cq0.q(r7, r10)
            int r10 = ads_mobile_sdk.cq0.o(r7)
            r10 = r10 | r5
            ads_mobile_sdk.cq0.p(r7, r10)
            ads_mobile_sdk.ro0 r10 = r1.a()
            r10.getClass()
            ads_mobile_sdk.cq0 r10 = (ads_mobile_sdk.cq0) r10
            r11.e(r10)
            wi4 r10 = r8.r
            ads_mobile_sdk.ro0 r10 = r10.a()
            ads_mobile_sdk.dq0 r10 = (ads_mobile_sdk.dq0) r10
            byte[] r10 = r10.a()
            r10.getClass()
            r0.a = r8
            r0.b = r9
            r0.e = r5
            java.lang.Object r11 = r8.a(r10, r0)
            if (r11 != r6) goto L8a
            goto Lb1
        L8a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            if (r10 == 0) goto Lb2
            ads_mobile_sdk.xc r10 = r8.i
            r0.a = r8
            r0.b = r3
            r0.e = r4
            xk4 r10 = r10.a
            java.lang.Object r10 = r10.get()
            kk0 r10 = (defpackage.kk0) r10
            ads_mobile_sdk.vc r11 = new ads_mobile_sdk.vc
            r11.<init>(r9, r3)
            java.lang.Object r9 = r10.a(r11, r0)
            if (r9 != r6) goto Lae
            goto Laf
        Lae:
            r9 = r2
        Laf:
            if (r9 != r6) goto Lb2
        Lb1:
            return r6
        Lb2:
            wi4 r8 = r8.r
            r8.b()
            ads_mobile_sdk.ro0 r8 = r8.b
            ads_mobile_sdk.dq0 r8 = (ads_mobile_sdk.dq0) r8
            r8.getClass()
            ads_mobile_sdk.s92 r9 = ads_mobile_sdk.s92.e
            ads_mobile_sdk.dq0.s(r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.a(java.lang.String, ads_mobile_sdk.xp0, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ir4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r11, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof ads_mobile_sdk.gd
            if (r0 == 0) goto L13
            r0 = r13
            ads_mobile_sdk.gd r0 = (ads_mobile_sdk.gd) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.gd r0 = new ads_mobile_sdk.gd
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.d
            int r1 = r0.f
            y44 r2 = defpackage.y44.a
            r3 = 2
            r4 = 1
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L47
            if (r1 == r4) goto L39
            if (r1 != r3) goto L33
            java.lang.Object r10 = r0.a
            yc2 r10 = (defpackage.yc2) r10
            defpackage.wx4.L(r13)     // Catch: java.lang.Throwable -> L31
            goto L7c
        L31:
            r11 = move-exception
            goto L82
        L33:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r5
        L39:
            long r11 = r0.c
            yc2 r10 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.ud r1 = (ads_mobile_sdk.ud) r1
            defpackage.wx4.L(r13)
            r13 = r10
            r10 = r1
            goto L5b
        L47:
            defpackage.wx4.L(r13)
            yc2 r13 = r10.x
            r0.a = r10
            r0.b = r13
            r0.c = r11
            r0.f = r4
            java.lang.Object r1 = r13.b(r0)
            if (r1 != r6) goto L5b
            goto L78
        L5b:
            long r7 = r10.z     // Catch: java.lang.Throwable -> L84
            int r1 = defpackage.es0.c(r11, r7)     // Catch: java.lang.Throwable -> L84
            if (r1 <= 0) goto L89
            boolean r1 = r10.y     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L68
            goto L89
        L68:
            r10.y = r4     // Catch: java.lang.Throwable -> L84
            r10.z = r11     // Catch: java.lang.Throwable -> L84
            r0.a = r13     // Catch: java.lang.Throwable -> L84
            r0.b = r5     // Catch: java.lang.Throwable -> L87
            r0.f = r3     // Catch: java.lang.Throwable -> L84
            java.lang.Object r10 = r10.e(r0)     // Catch: java.lang.Throwable -> L84
            if (r10 != r6) goto L79
        L78:
            return r6
        L79:
            r9 = r13
            r13 = r10
            r10 = r9
        L7c:
            ev4 r13 = (defpackage.ev4) r13     // Catch: java.lang.Throwable -> L31
            r10.c(r5)
            return r2
        L82:
            r13 = r10
            goto L8d
        L84:
            r10 = move-exception
            r11 = r10
            goto L8d
        L87:
            r11 = move-exception
            goto L8d
        L89:
            r13.c(r5)
            return r2
        L8d:
            r13.c(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.b(long, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ir4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r5, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.fd
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.fd r0 = (ads_mobile_sdk.fd) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.fd r0 = new ads_mobile_sdk.fd
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r5 = r0.c
            yc2 r4 = r0.b
            ads_mobile_sdk.ud r0 = r0.a
            defpackage.wx4.L(r7)
            r7 = r4
            r4 = r0
            goto L4a
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L34:
            defpackage.wx4.L(r7)
            yc2 r7 = r4.x
            r0.a = r4
            r0.b = r7
            r0.c = r5
            r0.f = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            long r0 = r4.z     // Catch: java.lang.Throwable -> L6b
            int r0 = defpackage.es0.c(r5, r0)     // Catch: java.lang.Throwable -> L6b
            y44 r1 = defpackage.y44.a
            if (r0 <= 0) goto L7d
            boolean r0 = r4.y     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L59
            goto L7d
        L59:
            r0 = 0
            r4.y = r0     // Catch: java.lang.Throwable -> L6b
            r4.z = r5     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.n     // Catch: java.lang.Throwable -> L6b
            r5.set(r0)     // Catch: java.lang.Throwable -> L6b
            ep1 r5 = r4.o     // Catch: java.lang.Throwable -> L6b
            if (r5 == 0) goto L6d
            r5.c(r3)     // Catch: java.lang.Throwable -> L6b
            goto L6d
        L6b:
            r4 = move-exception
            goto L81
        L6d:
            ep1 r4 = r4.p     // Catch: java.lang.Throwable -> L6b
            if (r4 == 0) goto L74
            r4.c(r3)     // Catch: java.lang.Throwable -> L6b
        L74:
            java.lang.String r4 = "ANR watchdog stopped"
            ads_mobile_sdk.fp0.b(r4, r3)     // Catch: java.lang.Throwable -> L6b
            r7.c(r3)
            return r1
        L7d:
            r7.c(r3)
            return r1
        L81:
            r7.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.d(long, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ads_mobile_sdk.lz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.e(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.dd
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.dd r0 = (ads_mobile_sdk.dd) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.dd r0 = new ads_mobile_sdk.dd
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.c
            int r1 = r0.e
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2d
            ads_mobile_sdk.ud r5 = r0.b
            ads_mobile_sdk.ud r0 = r0.a
            defpackage.wx4.L(r6)
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L4a
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L34:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.pc r6 = r5.h
            r0.a = r5
            r0.b = r5
            r0.e = r2
            java.lang.Object r6 = r6.a(r0)
            lf0 r0 = defpackage.lf0.a
            if (r6 != r0) goto L48
            return r0
        L48:
            r0 = r6
            r6 = r5
        L4a:
            ads_mobile_sdk.xp0 r0 = (ads_mobile_sdk.xp0) r0
            r6.s = r0
            java.util.UUID r6 = java.util.UUID.randomUUID()
            java.lang.String r6 = r6.toString()
            r5.t = r6
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.f(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.ed
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.ed r0 = (ads_mobile_sdk.ed) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.ed r0 = new ads_mobile_sdk.ed
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r4 = r0.c
            yc2 r6 = r0.b
            ads_mobile_sdk.ud r0 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r0
            goto L5b
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L34:
            defpackage.wx4.L(r7)
            int r7 = defpackage.es0.d
            mr4 r7 = r6.f
            r7.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            gs0 r7 = defpackage.gs0.MILLISECONDS
            long r4 = defpackage.as4.H(r4, r7)
            yc2 r7 = r6.u
            r0.a = r6
            r0.b = r7
            r0.c = r4
            r0.f = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L5b
            return r1
        L5b:
            long r0 = r6.v     // Catch: java.lang.Throwable -> L99
            r7.c(r3)
            long r0 = defpackage.es0.g(r4, r0)
            ads_mobile_sdk.cd r7 = r6.q
            int r7 = r7.ordinal()
            if (r7 == 0) goto L7f
            if (r7 == r2) goto L78
            r0 = 2
            if (r7 != r0) goto L74
            long r6 = r6.m
            goto L85
        L74:
            defpackage.ki4.a()
            return r3
        L78:
            long r6 = r6.l
            long r6 = defpackage.es0.g(r6, r0)
            goto L85
        L7f:
            long r6 = r6.k
            long r6 = defpackage.es0.g(r6, r0)
        L85:
            es0 r0 = new es0
            r1 = 0
            r0.<init>(r1)
            es0 r1 = new es0
            r1.<init>(r6)
            int r6 = r0.compareTo(r1)
            if (r6 < 0) goto L98
            return r0
        L98:
            return r1
        L99:
            r6 = move-exception
            r7.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.g(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01da A[Catch: all -> 0x01ea, TryCatch #6 {all -> 0x01ea, blocks: (B:105:0x01d3, B:107:0x01da, B:109:0x01e1, B:111:0x01e5, B:113:0x01e9, B:116:0x01ed, B:117:0x01f2, B:118:0x01f3, B:119:0x01fa, B:120:0x01fb, B:121:0x0202, B:122:0x0203), top: B:147:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0203 A[Catch: all -> 0x01ea, TRY_LEAVE, TryCatch #6 {all -> 0x01ea, blocks: (B:105:0x01d3, B:107:0x01da, B:109:0x01e1, B:111:0x01e5, B:113:0x01e9, B:116:0x01ed, B:117:0x01f2, B:118:0x01f3, B:119:0x01fa, B:120:0x01fb, B:121:0x0202, B:122:0x0203), top: B:147:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187 A[Catch: all -> 0x0197, TryCatch #5 {all -> 0x0197, blocks: (B:74:0x0180, B:76:0x0187, B:78:0x018e, B:80:0x0192, B:82:0x0196, B:85:0x019a, B:86:0x019f, B:87:0x01a0, B:88:0x01a7, B:89:0x01a8, B:90:0x01af, B:91:0x01b0), top: B:146:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b0 A[Catch: all -> 0x0197, TRY_LEAVE, TryCatch #5 {all -> 0x0197, blocks: (B:74:0x0180, B:76:0x0187, B:78:0x018e, B:80:0x0192, B:82:0x0196, B:85:0x019a, B:86:0x019f, B:87:0x01a0, B:88:0x01a7, B:89:0x01a8, B:90:0x01af, B:91:0x01b0), top: B:146:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.ee0 r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.h(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r7 == r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(ads_mobile_sdk.ud r6, defpackage.ee0 r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof ads_mobile_sdk.qd
            if (r0 == 0) goto L16
            r0 = r7
            ads_mobile_sdk.qd r0 = (ads_mobile_sdk.qd) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f = r1
            goto L1b
        L16:
            ads_mobile_sdk.qd r0 = new ads_mobile_sdk.qd
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r1 == 0) goto L40
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L33
            java.util.Iterator r6 = r0.c
            java.util.Map r1 = r0.b
            ads_mobile_sdk.ud r3 = r0.a
            defpackage.wx4.L(r7)
            goto L5f
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L3a:
            ads_mobile_sdk.ud r6 = r0.a
            defpackage.wx4.L(r7)
            goto L50
        L40:
            defpackage.wx4.L(r7)
            ads_mobile_sdk.xc r7 = r6.i
            r0.a = r6
            r0.f = r3
            java.lang.Object r7 = r7.a(r0)
            if (r7 != r4) goto L50
            goto L85
        L50:
            r1 = r7
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L86
            java.util.Set r7 = r1.entrySet()
            java.util.Iterator r7 = r7.iterator()
            r3 = r6
            r6 = r7
        L5f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L86
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r5 = r7.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r7.getValue()
            ads_mobile_sdk.xp0 r7 = (ads_mobile_sdk.xp0) r7
            r0.a = r3
            r0.b = r1
            r0.c = r6
            r0.f = r2
            java.lang.Object r7 = r3.a(r5, r7, r0)
            if (r7 != r4) goto L5f
        L85:
            return r4
        L86:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.b(ads_mobile_sdk.ud, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.ud r6, defpackage.ee0 r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof ads_mobile_sdk.hd
            if (r0 == 0) goto L16
            r0 = r7
            ads_mobile_sdk.hd r0 = (ads_mobile_sdk.hd) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.d = r1
            goto L1b
        L16:
            ads_mobile_sdk.hd r0 = new ads_mobile_sdk.hd
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 != r3) goto L2b
            ads_mobile_sdk.ud r6 = r0.a
        L27:
            defpackage.wx4.L(r7)
            goto L31
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.n
            boolean r7 = r7.get()
            if (r7 == 0) goto L53
            kf0 r7 = r6.d
            ads_mobile_sdk.id r1 = new ads_mobile_sdk.id
            r1.<init>(r6, r2)
            r4 = 3
            defpackage.mk5.T(r7, r2, r1, r4)
            long r4 = r6.m
            r0.a = r6
            r0.d = r3
            java.lang.Object r7 = defpackage.rx.t(r4, r0)
            lf0 r1 = defpackage.lf0.a
            if (r7 != r1) goto L31
            return r1
        L53:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.a(ads_mobile_sdk.ud, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(byte[] r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.pd
            if (r0 == 0) goto L14
            r0 = r9
            ads_mobile_sdk.pd r0 = (ads_mobile_sdk.pd) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.c = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            ads_mobile_sdk.pd r0 = new ads_mobile_sdk.pd
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r5.a
            int r0 = r5.c
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L27
            defpackage.wx4.L(r9)     // Catch: java.lang.Exception -> L65
            goto L5c
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.tv0 r9 = new ads_mobile_sdk.tv0     // Catch: java.lang.Exception -> L65
            r9.<init>()     // Catch: java.lang.Exception -> L65
            ads_mobile_sdk.cm0 r0 = r7.e     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = r0.b0()     // Catch: java.lang.Exception -> L65
            ads_mobile_sdk.tv0 r9 = r9.b(r0)     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = "application/x-protobuf"
            ads_mobile_sdk.tv0 r8 = r9.b(r0, r8)     // Catch: java.lang.Exception -> L65
            ads_mobile_sdk.uv0 r2 = r8.a()     // Catch: java.lang.Exception -> L65
            vl4 r7 = r7.g     // Catch: java.lang.Exception -> L65
            r5.c = r1     // Catch: java.lang.Exception -> L65
            r3 = 0
            r4 = 0
            r6 = 14
            r1 = r7
            java.lang.Object r9 = defpackage.vl4.a(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L65
            lf0 r7 = defpackage.lf0.a
            if (r9 != r7) goto L5c
            return r7
        L5c:
            ev4 r9 = (defpackage.ev4) r9     // Catch: java.lang.Exception -> L65
            boolean r7 = r9 instanceof ads_mobile_sdk.op0     // Catch: java.lang.Exception -> L65
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Exception -> L65
            return r7
        L65:
            r0 = move-exception
            r7 = r0
            sp3 r8 = ads_mobile_sdk.fp0.a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to ping RCS payload: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            ads_mobile_sdk.fp0.b(r7)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ud.a(byte[], ee0):java.lang.Object");
    }
}
