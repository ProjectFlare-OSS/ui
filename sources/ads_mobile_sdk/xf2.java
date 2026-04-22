package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.js4;
import defpackage.mr4;
import defpackage.vl5;
import defpackage.yc2;
import defpackage.z15;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xf2 implements js4, z15 {
    public final defpackage.kf0 a;
    public final mr4 b;
    public final cm0 c;
    public AtomicBoolean d;
    public gc2 e;
    public final yc2 f;
    public defpackage.ep1 g;
    public defpackage.t70 h;
    public defpackage.t70 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;

    public xf2(defpackage.kf0 kf0Var, mr4 mr4Var, cm0 cm0Var) {
        kf0Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        this.a = kf0Var;
        this.b = mr4Var;
        this.c = cm0Var;
        this.d = new AtomicBoolean(false);
        this.f = defpackage.ll0.a();
        defpackage.gp1 gp1VarB = vl5.b();
        gp1VarB.a0();
        this.h = gp1VarB;
        defpackage.gp1 gp1VarB2 = vl5.b();
        gp1VarB2.a0();
        this.i = gp1VarB2;
        int i = defpackage.es0.d;
        this.m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = cm0Var.t();
        this.q = cm0Var.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[PHI: r9 r10 r11
      0x0047: PHI (r9v13 q81) = (r9v8 q81), (r9v16 q81) binds: [B:14:0x0040, B:48:0x0116] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r10v11 ads_mobile_sdk.xf2) = (r10v7 ads_mobile_sdk.xf2), (r10v14 ads_mobile_sdk.xf2) binds: [B:14:0x0040, B:48:0x0116] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r11v6 java.lang.Object) = (r11v1 java.lang.Object), (r11v12 java.lang.Object) binds: [B:14:0x0040, B:48:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[PHI: r1 r9 r10
      0x0069: PHI (r1v6 ads_mobile_sdk.xf2) = (r1v3 ads_mobile_sdk.xf2), (r1v8 ads_mobile_sdk.xf2) binds: [B:18:0x005e, B:33:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r9v18 ads_mobile_sdk.xf2) = (r9v5 ads_mobile_sdk.xf2), (r9v27 ads_mobile_sdk.xf2) binds: [B:18:0x005e, B:33:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r10v16 q81) = (r10v4 q81), (r10v20 q81) binds: [B:18:0x005e, B:33:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b A[PHI: r9 r10
      0x010b: PHI (r9v16 q81) = (r9v7 q81), (r9v17 q81) binds: [B:16:0x004c, B:45:0x0108] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r10v14 ads_mobile_sdk.xf2) = (r10v6 ads_mobile_sdk.xf2), (r10v15 ads_mobile_sdk.xf2) binds: [B:16:0x004c, B:45:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a2 A[EXC_TOP_SPLITTER, PHI: r1 r4 r9 r10
      0x00a2: PHI (r1v9 q81) = (r1v1 q81), (r1v11 q81) binds: [B:21:0x0079, B:25:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r4v6 ads_mobile_sdk.xf2) = (r4v0 ads_mobile_sdk.xf2), (r4v7 ads_mobile_sdk.xf2) binds: [B:21:0x0079, B:25:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r9v28 yc2) = (r9v1 yc2), (r9v32 yc2) binds: [B:21:0x0079, B:25:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r10v21 ads_mobile_sdk.xf2) = (r10v2 ads_mobile_sdk.xf2), (r10v24 ads_mobile_sdk.xf2) binds: [B:21:0x0079, B:25:0x009e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0125 -> B:23:0x008a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0156 -> B:83:0x0159). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.q81 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(q81, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z15
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(boolean r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.of2
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.of2 r0 = (ads_mobile_sdk.of2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.of2 r0 = new ads_mobile_sdk.of2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            boolean r7 = r0.c
            yc2 r6 = r0.b
            ads_mobile_sdk.xf2 r0 = r0.a
            defpackage.wx4.L(r8)
            r8 = r6
            r6 = r0
            goto L4a
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L34:
            defpackage.wx4.L(r8)
            yc2 r8 = r6.f
            r0.a = r6
            r0.b = r8
            r0.c = r7
            r0.f = r2
            java.lang.Object r0 = r8.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = 0
            if (r7 == 0) goto L52
            r6.j = r0     // Catch: java.lang.Throwable -> L50
            goto L54
        L50:
            r6 = move-exception
            goto L8b
        L52:
            r6.k = r0     // Catch: java.lang.Throwable -> L50
        L54:
            boolean r7 = r6.j     // Catch: java.lang.Throwable -> L50
            if (r7 != 0) goto L85
            boolean r7 = r6.k     // Catch: java.lang.Throwable -> L50
            if (r7 != 0) goto L85
            t70 r7 = r6.h     // Catch: java.lang.Throwable -> L50
            boolean r7 = r7.K()     // Catch: java.lang.Throwable -> L50
            if (r7 != 0) goto L85
            long r0 = r6.b()     // Catch: java.lang.Throwable -> L50
            long r4 = r6.m     // Catch: java.lang.Throwable -> L50
            long r0 = defpackage.es0.g(r0, r4)     // Catch: java.lang.Throwable -> L50
            long r4 = r6.o     // Catch: java.lang.Throwable -> L50
            long r4 = defpackage.es0.h(r4, r0)     // Catch: java.lang.Throwable -> L50
            r6.o = r4     // Catch: java.lang.Throwable -> L50
            long r4 = r6.n     // Catch: java.lang.Throwable -> L50
            long r0 = defpackage.es0.h(r4, r0)     // Catch: java.lang.Throwable -> L50
            r6.n = r0     // Catch: java.lang.Throwable -> L50
            t70 r6 = r6.h     // Catch: java.lang.Throwable -> L50
            gp1 r6 = (defpackage.gp1) r6     // Catch: java.lang.Throwable -> L50
            r6.a0()     // Catch: java.lang.Throwable -> L50
        L85:
            y44 r6 = defpackage.y44.a     // Catch: java.lang.Throwable -> L50
            r8.c(r3)
            return r6
        L8b:
            r8.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.b(boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.c(boolean, ee0):java.lang.Object");
    }

    public final long b() {
        int i = defpackage.es0.d;
        this.b.getClass();
        return as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:26:0x0069, B:28:0x006e), top: B:59:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.tf2
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.tf2 r0 = (ads_mobile_sdk.tf2) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.tf2 r0 = new ads_mobile_sdk.tf2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            yc2 r6 = r0.b
            ads_mobile_sdk.xf2 r0 = r0.a
            defpackage.wx4.L(r7)
            goto L69
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L35:
            yc2 r6 = r0.b
            ads_mobile_sdk.xf2 r1 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r1
            goto L51
        L3f:
            defpackage.wx4.L(r7)
            yc2 r7 = r6.f
            r0.a = r6
            r0.b = r7
            r0.e = r3
            java.lang.Object r1 = r7.b(r0)
            if (r1 != r5) goto L51
            goto L66
        L51:
            boolean r1 = r6.l     // Catch: java.lang.Throwable -> Lbc
            r7.c(r4)
            if (r1 != 0) goto Lb7
            yc2 r7 = r6.f
            r0.a = r6
            r0.b = r7
            r0.e = r2
            java.lang.Object r0 = r7.b(r0)
            if (r0 != r5) goto L67
        L66:
            return r5
        L67:
            r0 = r6
            r6 = r7
        L69:
            boolean r7 = r0.j     // Catch: java.lang.Throwable -> L74
            r1 = 0
            if (r7 != 0) goto L76
            boolean r7 = r0.k     // Catch: java.lang.Throwable -> L74
            if (r7 != 0) goto L76
            r7 = r3
            goto L77
        L74:
            r7 = move-exception
            goto Lb3
        L76:
            r7 = r1
        L77:
            r6.c(r4)
            if (r7 == 0) goto Lb1
            ads_mobile_sdk.gc2 r6 = r0.e
            if (r6 == 0) goto Lab
            ads_mobile_sdk.cd1 r7 = r6.v
            boolean r7 = r7.b()
            if (r7 != 0) goto L91
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.m
            boolean r7 = r7.get()
            if (r7 == 0) goto L91
            goto Lb7
        L91:
            ads_mobile_sdk.vh2 r7 = r6.b()
            android.view.ViewParent r7 = r7.getParent()
            boolean r7 = r7 instanceof android.view.View
            if (r7 != 0) goto L9e
            goto Lb1
        L9e:
            ads_mobile_sdk.gf0 r7 = r6.t
            ads_mobile_sdk.vh2 r6 = r6.b()
            boolean r6 = r7.a(r6, r1)
            if (r6 == 0) goto Lb1
            goto Lb7
        Lab:
            java.lang.String r6 = "adLoader"
            defpackage.um1.w(r6)
            throw r4
        Lb1:
            r3 = r1
            goto Lb7
        Lb3:
            r6.c(r4)
            throw r7
        Lb7:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
        Lbc:
            r6 = move-exception
            r7.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.c(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.js4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.co2 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.lf2
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.lf2 r0 = (ads_mobile_sdk.lf2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.lf2 r0 = new ads_mobile_sdk.lf2
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            yc2 r8 = r0.c
            ads_mobile_sdk.co2 r9 = r0.b
            ads_mobile_sdk.xf2 r0 = r0.a
            defpackage.wx4.L(r10)
            r10 = r8
            r8 = r0
            goto L4a
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r3
        L34:
            defpackage.wx4.L(r10)
            yc2 r10 = r8.f
            r0.a = r8
            r0.b = r9
            r0.c = r10
            r0.f = r2
            java.lang.Object r0 = r10.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            ads_mobile_sdk.yn2 r0 = r9.b     // Catch: java.lang.Throwable -> L6e
            ads_mobile_sdk.qs r0 = r0.b     // Catch: java.lang.Throwable -> L6e
            long r0 = r0.o     // Catch: java.lang.Throwable -> L6e
            r8.q = r0     // Catch: java.lang.Throwable -> L6e
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.d     // Catch: java.lang.Throwable -> L6e
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> L6e
            y44 r1 = defpackage.y44.a
            if (r0 == 0) goto L70
            ads_mobile_sdk.yn2 r0 = r9.b     // Catch: java.lang.Throwable -> L6e
            ads_mobile_sdk.qs r0 = r0.b     // Catch: java.lang.Throwable -> L6e
            long r4 = r0.n     // Catch: java.lang.Throwable -> L6e
            r6 = 0
            int r0 = defpackage.es0.c(r4, r6)     // Catch: java.lang.Throwable -> L6e
            if (r0 > 0) goto L70
            r10.c(r3)
            return r1
        L6e:
            r8 = move-exception
            goto L7c
        L70:
            ads_mobile_sdk.yn2 r9 = r9.b     // Catch: java.lang.Throwable -> L6e
            ads_mobile_sdk.qs r9 = r9.b     // Catch: java.lang.Throwable -> L6e
            long r4 = r9.n     // Catch: java.lang.Throwable -> L6e
            r8.p = r4     // Catch: java.lang.Throwable -> L6e
            r10.c(r3)
            return r1
        L7c:
            r10.c(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(ads_mobile_sdk.co2, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z15
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.mf2
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.mf2 r0 = (ads_mobile_sdk.mf2) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.mf2 r0 = new ads_mobile_sdk.mf2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L30
            if (r1 != r2) goto L2a
            yc2 r4 = r0.b
            ads_mobile_sdk.xf2 r0 = r0.a
            defpackage.wx4.L(r5)
            goto L46
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L30:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.f
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L44
            return r1
        L44:
            r0 = r4
            r4 = r5
        L46:
            r5 = 0
            r0.j = r5     // Catch: java.lang.Throwable -> L69
            r0.k = r5     // Catch: java.lang.Throwable -> L69
            r0.l = r2     // Catch: java.lang.Throwable -> L69
            long r1 = r0.b()     // Catch: java.lang.Throwable -> L69
            r0.n = r1     // Catch: java.lang.Throwable -> L69
            r0.o = r1     // Catch: java.lang.Throwable -> L69
            t70 r5 = r0.h     // Catch: java.lang.Throwable -> L69
            gp1 r5 = (defpackage.gp1) r5     // Catch: java.lang.Throwable -> L69
            r5.a0()     // Catch: java.lang.Throwable -> L69
            t70 r5 = r0.i     // Catch: java.lang.Throwable -> L69
            gp1 r5 = (defpackage.gp1) r5     // Catch: java.lang.Throwable -> L69
            r5.a0()     // Catch: java.lang.Throwable -> L69
            r4.c(r3)
            y44 r4 = defpackage.y44.a
            return r4
        L69:
            r5 = move-exception
            r4.c(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z15
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.nf2
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.nf2 r0 = (ads_mobile_sdk.nf2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.nf2 r0 = new ads_mobile_sdk.nf2
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            boolean r5 = r0.c
            yc2 r4 = r0.b
            ads_mobile_sdk.xf2 r0 = r0.a
            defpackage.wx4.L(r6)
            r6 = r4
            r4 = r0
            goto L4a
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L34:
            defpackage.wx4.L(r6)
            yc2 r6 = r4.f
            r0.a = r4
            r0.b = r6
            r0.c = r5
            r0.f = r2
            java.lang.Object r0 = r6.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            boolean r0 = r4.j     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L61
            boolean r0 = r4.k     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L61
            gp1 r0 = defpackage.vl5.b()     // Catch: java.lang.Throwable -> L5f
            r4.h = r0     // Catch: java.lang.Throwable -> L5f
            long r0 = r4.b()     // Catch: java.lang.Throwable -> L5f
            r4.m = r0     // Catch: java.lang.Throwable -> L5f
            goto L61
        L5f:
            r4 = move-exception
            goto L6e
        L61:
            if (r5 == 0) goto L66
            r4.j = r2     // Catch: java.lang.Throwable -> L5f
            goto L68
        L66:
            r4.k = r2     // Catch: java.lang.Throwable -> L5f
        L68:
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L5f
            r6.c(r3)
            return r4
        L6e:
            r6.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.gc2 r7, java.util.concurrent.atomic.AtomicBoolean r8, defpackage.rj3 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.pf2
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.pf2 r0 = (ads_mobile_sdk.pf2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.pf2 r0 = new ads_mobile_sdk.pf2
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            yc2 r6 = r0.c
            rj3 r7 = r0.b
            ads_mobile_sdk.xf2 r8 = r0.a
            defpackage.wx4.L(r10)
            goto L67
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r4
        L37:
            rj3 r9 = r0.b
            ads_mobile_sdk.xf2 r6 = r0.a
            defpackage.wx4.L(r10)
            goto L53
        L3f:
            defpackage.wx4.L(r10)
            r6.d = r8
            r6.e = r7
            r0.a = r6
            r0.b = r9
            r0.f = r3
            java.lang.Object r7 = r6.c(r3, r0)
            if (r7 != r5) goto L53
            goto L63
        L53:
            yc2 r7 = r6.f
            r0.a = r6
            r0.b = r9
            r0.c = r7
            r0.f = r2
            java.lang.Object r8 = r7.b(r0)
            if (r8 != r5) goto L64
        L63:
            return r5
        L64:
            r8 = r6
            r6 = r7
            r7 = r9
        L67:
            kf0 r9 = r8.a     // Catch: java.lang.Throwable -> L98
            ads_mobile_sdk.qf2 r10 = new ads_mobile_sdk.qf2     // Catch: java.lang.Throwable -> L98
            r10.<init>(r8, r4)     // Catch: java.lang.Throwable -> L98
            zv0 r0 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L98
            r9.getClass()     // Catch: java.lang.Throwable -> L98
            ads_mobile_sdk.q33 r1 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> L98
            r1.<init>(r10, r4)     // Catch: java.lang.Throwable -> L98
            nq3 r9 = defpackage.mk5.T(r9, r0, r1, r2)     // Catch: java.lang.Throwable -> L98
            r8.g = r9     // Catch: java.lang.Throwable -> L98
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> L98
            r6.c(r4)
            if (r7 == 0) goto L97
            kf0 r6 = r8.a
            ads_mobile_sdk.sf2 r10 = new ads_mobile_sdk.sf2
            r10.<init>(r8, r7, r4)
            r6.getClass()
            ads_mobile_sdk.q33 r7 = new ads_mobile_sdk.q33
            r7.<init>(r10, r4)
            defpackage.mk5.T(r6, r0, r7, r2)
        L97:
            return r9
        L98:
            r7 = move-exception
            r6.c(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(ads_mobile_sdk.gc2, java.util.concurrent.atomic.AtomicBoolean, rj3, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r12, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof ads_mobile_sdk.uf2
            if (r0 == 0) goto L13
            r0 = r14
            ads_mobile_sdk.uf2 r0 = (ads_mobile_sdk.uf2) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.uf2 r0 = new ads_mobile_sdk.uf2
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.d
            int r1 = r0.f
            y44 r2 = defpackage.y44.a
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L4a
            if (r1 == r5) goto L3e
            if (r1 == r4) goto L36
            if (r1 != r3) goto L30
            defpackage.wx4.L(r14)
            return r2
        L30:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            return r6
        L36:
            yc2 r11 = r0.b
            ads_mobile_sdk.xf2 r12 = r0.a
            defpackage.wx4.L(r14)
            goto L9d
        L3e:
            long r12 = r0.c
            yc2 r11 = r0.b
            ads_mobile_sdk.xf2 r1 = r0.a
            defpackage.wx4.L(r14)
            r14 = r11
            r11 = r1
            goto L67
        L4a:
            defpackage.wx4.L(r14)
            r8 = 0
            int r14 = defpackage.es0.c(r12, r8)
            if (r14 > 0) goto L56
            goto Laf
        L56:
            yc2 r14 = r11.f
            r0.a = r11
            r0.b = r14
            r0.c = r12
            r0.f = r5
            java.lang.Object r1 = r14.b(r0)
            if (r1 != r7) goto L67
            goto Lae
        L67:
            t70 r1 = r11.i     // Catch: java.lang.Throwable -> Lb5
            gp1 r1 = (defpackage.gp1) r1     // Catch: java.lang.Throwable -> Lb5
            r1.a0()     // Catch: java.lang.Throwable -> Lb5
            gp1 r1 = defpackage.vl5.b()     // Catch: java.lang.Throwable -> Lb5
            r11.i = r1     // Catch: java.lang.Throwable -> Lb5
            kf0 r1 = r11.a     // Catch: java.lang.Throwable -> Lb5
            ads_mobile_sdk.vf2 r5 = new ads_mobile_sdk.vf2     // Catch: java.lang.Throwable -> Lb5
            r5.<init>(r12, r11, r6)     // Catch: java.lang.Throwable -> Lb5
            zv0 r12 = defpackage.zv0.a     // Catch: java.lang.Throwable -> Lb5
            r1.getClass()     // Catch: java.lang.Throwable -> Lb5
            ads_mobile_sdk.q33 r13 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> Lb5
            r13.<init>(r5, r6)     // Catch: java.lang.Throwable -> Lb5
            defpackage.mk5.T(r1, r12, r13, r4)     // Catch: java.lang.Throwable -> Lb5
            r14.c(r6)
            yc2 r12 = r11.f
            r0.a = r11
            r0.b = r12
            r0.f = r4
            java.lang.Object r13 = r12.b(r0)
            if (r13 != r7) goto L9a
            goto Lae
        L9a:
            r10 = r12
            r12 = r11
            r11 = r10
        L9d:
            t70 r12 = r12.i     // Catch: java.lang.Throwable -> Lb0
            r11.c(r6)
            r0.a = r6
            r0.b = r6
            r0.f = r3
            java.lang.Object r11 = r12.p(r0)
            if (r11 != r7) goto Laf
        Lae:
            return r7
        Laf:
            return r2
        Lb0:
            r12 = move-exception
            r11.c(r6)
            throw r12
        Lb5:
            r11 = move-exception
            r14.c(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(long, ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f A[Catch: CancellationException -> 0x003c, PHI: r13
      0x008f: PHI (r13v30 ??) = (r13v32 ??), (r13v33 ??), (r13v34 ??) binds: [B:41:0x008c, B:76:0x013e, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x003c, blocks: (B:14:0x0038, B:42:0x008f, B:49:0x00ac, B:52:0x00b2, B:55:0x00c6, B:57:0x00ca, B:60:0x00dd, B:75:0x0131, B:83:0x014a, B:84:0x014d, B:86:0x014f, B:87:0x0152, B:32:0x0072, B:35:0x0079, B:45:0x009f), top: B:93:0x0028, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b2 A[Catch: CancellationException -> 0x003c, TryCatch #2 {CancellationException -> 0x003c, blocks: (B:14:0x0038, B:42:0x008f, B:49:0x00ac, B:52:0x00b2, B:55:0x00c6, B:57:0x00ca, B:60:0x00dd, B:75:0x0131, B:83:0x014a, B:84:0x014d, B:86:0x014f, B:87:0x0152, B:32:0x0072, B:35:0x0079, B:45:0x009f), top: B:93:0x0028, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca A[Catch: CancellationException -> 0x003c, TryCatch #2 {CancellationException -> 0x003c, blocks: (B:14:0x0038, B:42:0x008f, B:49:0x00ac, B:52:0x00b2, B:55:0x00c6, B:57:0x00ca, B:60:0x00dd, B:75:0x0131, B:83:0x014a, B:84:0x014d, B:86:0x014f, B:87:0x0152, B:32:0x0072, B:35:0x0079, B:45:0x009f), top: B:93:0x0028, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011e A[Catch: CancellationException -> 0x005d, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x005d, blocks: (B:64:0x00ff, B:69:0x0117, B:71:0x011e, B:78:0x0141, B:79:0x0144, B:81:0x0146, B:82:0x0149, B:24:0x0058, B:29:0x0068, B:68:0x0115), top: B:93:0x0028, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141 A[Catch: CancellationException -> 0x005d, TRY_ENTER, TryCatch #3 {CancellationException -> 0x005d, blocks: (B:64:0x00ff, B:69:0x0117, B:71:0x011e, B:78:0x0141, B:79:0x0144, B:81:0x0146, B:82:0x0149, B:24:0x0058, B:29:0x0068, B:68:0x0115), top: B:93:0x0028, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014a A[Catch: CancellationException -> 0x003c, TRY_ENTER, TryCatch #2 {CancellationException -> 0x003c, blocks: (B:14:0x0038, B:42:0x008f, B:49:0x00ac, B:52:0x00b2, B:55:0x00c6, B:57:0x00ca, B:60:0x00dd, B:75:0x0131, B:83:0x014a, B:84:0x014d, B:86:0x014f, B:87:0x0152, B:32:0x0072, B:35:0x0079, B:45:0x009f), top: B:93:0x0028, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x009f A[EXC_TOP_SPLITTER, PHI: r13 r14
      0x009f: PHI (r13v29 ??) = (r13v10 ??), (r13v35 ??) binds: [B:39:0x0086, B:43:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r14v16 yc2) = (r14v4 yc2), (r14v19 yc2) binds: [B:39:0x0086, B:43:0x009b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [ads_mobile_sdk.xf2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r13v28, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r13v29, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r13v30, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r9v7, types: [ads_mobile_sdk.xf2] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x013e -> B:42:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.xf2 r13, defpackage.ee0 r14) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xf2.a(ads_mobile_sdk.xf2, ee0):java.lang.Object");
    }
}
