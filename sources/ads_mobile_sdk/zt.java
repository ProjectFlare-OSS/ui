package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.js4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.oq4;
import defpackage.tu4;
import defpackage.y44;
import defpackage.yc2;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt extends lz0 implements js4 {
    public final ye0 c;
    public final defpackage.kf0 d;
    public final Context e;
    public final String f;
    public final String g;
    public final oq4 h;
    public final nh i;
    public final n9 j;
    public final tu4 k;
    public final mr4 l;
    public final cm0 m;
    public final kk2 n;
    public final fw o;
    public final yc2 p;
    public boolean q;
    public long r;
    public long s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt(ye0 ye0Var, defpackage.kf0 kf0Var, Context context, String str, String str2, oq4 oq4Var, nh nhVar, n9 n9Var, tu4 tu4Var, mr4 mr4Var, cm0 cm0Var, kk2 kk2Var, fw fwVar) {
        super((iq0) null, 1);
        ye0Var.getClass();
        kf0Var.getClass();
        context.getClass();
        str.getClass();
        str2.getClass();
        oq4Var.getClass();
        nhVar.getClass();
        n9Var.getClass();
        tu4Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        fwVar.getClass();
        this.c = ye0Var;
        this.d = kf0Var;
        this.e = context;
        this.f = str;
        this.g = str2;
        this.h = oq4Var;
        this.i = nhVar;
        this.j = n9Var;
        this.k = tu4Var;
        this.l = mr4Var;
        this.m = cm0Var;
        this.n = kk2Var;
        this.o = fwVar;
        this.p = defpackage.ll0.a();
        int i = defpackage.es0.d;
        this.r = 0L;
        this.s = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (ads_mobile_sdk.nh.a(r13, r12, r9, r0) != r8) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fq1 r12, defpackage.ee0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zt.a(fq1, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        defpackage.kf0 kf0Var = this.d;
        xt xtVar = new xt(this, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(xtVar, null), 2);
        return new op0(y44.a);
    }

    public static final boolean a(zt ztVar) {
        if (ztVar.q) {
            return false;
        }
        boolean zD = defpackage.es0.d(ztVar.r, 0L);
        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
        if (!zD) {
            ztVar.l.getClass();
            long jG = defpackage.es0.g(as4.H(SystemClock.elapsedRealtime(), gs0Var), ztVar.r);
            cm0 cm0Var = ztVar.m;
            cm0Var.getClass();
            if (defpackage.es0.c(jG, ((defpackage.es0) cm0Var.a("gads:fetch_app_settings_using_cld:throttle_interval_ms", new defpackage.es0(as4.G(5, defpackage.gs0.SECONDS)), vl.j)).a) < 0) {
                return false;
            }
        }
        if (defpackage.es0.d(ztVar.s, 0L)) {
            return true;
        }
        ztVar.l.getClass();
        long jG2 = defpackage.es0.g(as4.H(SystemClock.elapsedRealtime(), gs0Var), ztVar.s);
        cm0 cm0Var2 = ztVar.m;
        cm0Var2.getClass();
        return defpackage.es0.c(jG2, ((defpackage.es0) cm0Var2.a("gads:fetch_app_settings_using_cld:refresh_interval_ms", new defpackage.es0(as4.G(2, defpackage.gs0.HOURS)), vl.j)).a) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.zt r17, boolean r18, java.lang.String r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zt.a(ads_mobile_sdk.zt, boolean, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.zt r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.st
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.st r0 = (ads_mobile_sdk.st) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.st r0 = new ads_mobile_sdk.st
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r6 = r0.b
            ads_mobile_sdk.zt r0 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r0
            goto L46
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L32:
            defpackage.wx4.L(r7)
            yc2 r7 = r6.p
            r0.a = r6
            r0.b = r7
            r0.e = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            long r0 = r6.s     // Catch: java.lang.Throwable -> L6b
            r4 = 0
            boolean r0 = defpackage.es0.d(r0, r4)     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L51
            goto L62
        L51:
            mr4 r0 = r6.l     // Catch: java.lang.Throwable -> L6b
            r0.getClass()     // Catch: java.lang.Throwable -> L6b
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L6b
            long r4 = r6.s     // Catch: java.lang.Throwable -> L6b
            long r4 = defpackage.es0.e(r4)     // Catch: java.lang.Throwable -> L6b
            long r4 = r0 - r4
        L62:
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Throwable -> L6b
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L6b
            r7.c(r3)
            return r6
        L6b:
            r6 = move-exception
            r7.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zt.a(ads_mobile_sdk.zt, ee0):java.lang.Object");
    }

    @Override // defpackage.js4
    public final Object a(defpackage.rr rrVar, defpackage.ee0 ee0Var) {
        return a(this, rrVar, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.zt r4, defpackage.rr r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.ut
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.ut r0 = (ads_mobile_sdk.ut) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.ut r0 = new ads_mobile_sdk.ut
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r6)
            goto L3e
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r6)
            java.lang.String r5 = r5.e()
            r0.c = r2
            java.lang.Object r6 = r4.a(r5, r0)
            lf0 r4 = defpackage.lf0.a
            if (r6 != r4) goto L3e
            return r4
        L3e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zt.a(ads_mobile_sdk.zt, rr, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.yt
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.yt r0 = (ads_mobile_sdk.yt) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.yt r0 = new ads_mobile_sdk.yt
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L39
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.wx4.L(r10)
            return r10
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L31:
            java.lang.String r9 = r0.b
            ads_mobile_sdk.zt r8 = r0.a
            defpackage.wx4.L(r10)
            goto L69
        L39:
            defpackage.wx4.L(r10)
            ads_mobile_sdk.cm0 r10 = r8.m
            r10.getClass()
            int r1 = defpackage.es0.d
            r1 = 60
            gs0 r6 = defpackage.gs0.SECONDS
            long r6 = defpackage.as4.G(r1, r6)
            es0 r1 = new es0
            r1.<init>(r6)
            ads_mobile_sdk.rl r6 = ads_mobile_sdk.vl.l
            java.lang.String r7 = "gads:cld_fetch_delay_on_cache_hit"
            java.lang.Object r10 = r10.a(r7, r1, r6)
            es0 r10 = (defpackage.es0) r10
            long r6 = r10.a
            r0.a = r8
            r0.b = r9
            r0.e = r3
            java.lang.Object r10 = defpackage.rx.t(r6, r0)
            if (r10 != r5) goto L69
            goto L7d
        L69:
            r0.a = r4
            r0.b = r4
            r0.e = r2
            ye0 r10 = r8.c
            ads_mobile_sdk.tt r1 = new ads_mobile_sdk.tt
            r2 = 0
            r1.<init>(r8, r2, r9, r4)
            java.lang.Object r8 = defpackage.mk5.p0(r10, r1, r0)
            if (r8 != r5) goto L7e
        L7d:
            return r5
        L7e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.zt.a(java.lang.String, ee0):java.lang.Object");
    }
}
