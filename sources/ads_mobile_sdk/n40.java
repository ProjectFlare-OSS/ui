package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import defpackage.is3;
import defpackage.mr4;
import defpackage.s82;
import defpackage.yc2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n40 {
    public final defpackage.kf0 a;
    public final cm0 b;
    public final mr4 c;
    public final ki2 d;
    public final yc2 e;
    public final Map f;
    public final ArrayList g;
    public final LinkedHashMap h;

    public n40(defpackage.kf0 kf0Var, Context context, cm0 cm0Var, mr4 mr4Var, ki2 ki2Var, rh2 rh2Var, je0 je0Var, qs qsVar) {
        kf0Var.getClass();
        context.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        ki2Var.getClass();
        rh2Var.getClass();
        je0Var.getClass();
        qsVar.getClass();
        this.a = kf0Var;
        this.b = cm0Var;
        this.c = mr4Var;
        this.d = ki2Var;
        this.e = defpackage.ll0.a();
        defpackage.gm2 gm2Var = new defpackage.gm2("ad_format", rh2Var.a());
        defpackage.gm2 gm2Var2 = new defpackage.gm2("api_v", String.valueOf(Build.VERSION.SDK_INT));
        defpackage.gm2 gm2Var3 = new defpackage.gm2("app", context.getPackageName());
        defpackage.gm2 gm2Var4 = new defpackage.gm2("s", "gmob_sdk");
        defpackage.gm2 gm2Var5 = new defpackage.gm2("v", "3");
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        str2.getClass();
        str.getClass();
        defpackage.gm2[] gm2VarArr = {gm2Var, gm2Var2, gm2Var3, gm2Var4, gm2Var5, new defpackage.gm2("device", is3.K(str2, str, false) ? str2 : s82.y(str, " ", str2)), new defpackage.gm2("is_bstar", je0Var.b() ? "1" : "0"), new defpackage.gm2("is_lite_sdk", "0"), new defpackage.gm2("gqi", qsVar.h), new defpackage.gm2("os", Build.VERSION.RELEASE)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(defpackage.y32.L(10));
        defpackage.y32.N(linkedHashMap, gm2VarArr);
        this.f = linkedHashMap;
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n40.a(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.h40
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.h40 r0 = (ads_mobile_sdk.h40) r0
            int r1 = r0.h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.h = r1
            goto L18
        L13:
            ads_mobile_sdk.h40 r0 = new ads_mobile_sdk.h40
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f
            int r1 = r0.h
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            yc2 r6 = r0.e
            ads_mobile_sdk.u13 r7 = r0.d
            ads_mobile_sdk.u13 r1 = r0.c
            java.lang.String r2 = r0.b
            ads_mobile_sdk.n40 r0 = r0.a
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r2
            goto L6b
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L38:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.u13 r8 = new ads_mobile_sdk.u13
            int r1 = defpackage.es0.d
            mr4 r1 = r6.c
            r1.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            gs0 r1 = defpackage.gs0.MILLISECONDS
            long r4 = defpackage.as4.H(r4, r1)
            r8.<init>(r4, r7)
            yc2 r1 = r6.e
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.d = r8
            r0.e = r1
            r0.h = r2
            java.lang.Object r0 = r1.b(r0)
            lf0 r2 = defpackage.lf0.a
            if (r0 != r2) goto L68
            return r2
        L68:
            r0 = r6
            r6 = r1
            r1 = r8
        L6b:
            java.util.LinkedHashMap r0 = r0.h     // Catch: java.lang.Throwable -> L74
            r0.put(r7, r8)     // Catch: java.lang.Throwable -> L74
            r6.c(r3)
            return r1
        L74:
            r7 = move-exception
            r6.c(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n40.a(java.lang.String, ee0):java.lang.Object");
    }

    public final Uri a(String str, String str2, Map map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.b.r()).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return Uri.parse(builderBuildUpon.build().toString() + "&it=" + str + "&blat=" + str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r13, java.util.List r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r15 instanceof ads_mobile_sdk.g40
            if (r0 == 0) goto L13
            r0 = r15
            ads_mobile_sdk.g40 r0 = (ads_mobile_sdk.g40) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.g40 r0 = new ads_mobile_sdk.g40
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.e
            int r1 = r0.g
            y44 r2 = defpackage.y44.a
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3b
            if (r1 != r3) goto L35
            yc2 r12 = r0.d
            java.lang.String r13 = r0.c
            java.lang.String r14 = r0.b
            ads_mobile_sdk.n40 r0 = r0.a
            defpackage.wx4.L(r15)
            r15 = r14
            r14 = r13
            r13 = r15
            r15 = r12
            r12 = r0
            goto L86
        L35:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r12)
            return r4
        L3b:
            defpackage.wx4.L(r15)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r14 = r14.iterator()
        L47:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L5e
            java.lang.Object r15 = r14.next()
            r1 = r15
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L47
            r5.add(r15)
            goto L47
        L5e:
            boolean r14 = r5.isEmpty()
            if (r14 == 0) goto L65
            return r2
        L65:
            r10 = 0
            r11 = 62
            java.lang.String r6 = ","
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r14 = defpackage.l50.T(r5, r6, r7, r8, r9, r10, r11)
            yc2 r15 = r12.e
            r0.a = r12
            r0.b = r13
            r0.c = r14
            r0.d = r15
            r0.g = r3
            java.lang.Object r0 = r15.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L86
            return r1
        L86:
            java.util.Map r0 = r12.f     // Catch: java.lang.Throwable -> L96
            java.lang.Object r0 = r0.get(r13)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L96
            java.util.Map r12 = r12.f
            if (r0 != 0) goto L99
            r12.put(r13, r14)     // Catch: java.lang.Throwable -> L96
            goto Lb0
        L96:
            r0 = move-exception
            r12 = r0
            goto Lb4
        L99:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L96
            r1.append(r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = ","
            r1.append(r0)     // Catch: java.lang.Throwable -> L96
            r1.append(r14)     // Catch: java.lang.Throwable -> L96
            java.lang.String r14 = r1.toString()     // Catch: java.lang.Throwable -> L96
            r12.put(r13, r14)     // Catch: java.lang.Throwable -> L96
        Lb0:
            r15.c(r4)
            return r2
        Lb4:
            r15.c(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n40.a(java.lang.String, java.util.List, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, java.lang.String r6, boolean r7, defpackage.ee0 r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.l40
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.l40 r0 = (ads_mobile_sdk.l40) r0
            int r1 = r0.h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.h = r1
            goto L18
        L13:
            ads_mobile_sdk.l40 r0 = new ads_mobile_sdk.l40
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f
            int r1 = r0.h
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            boolean r7 = r0.e
            yc2 r4 = r0.d
            java.lang.String r6 = r0.c
            java.lang.String r5 = r0.b
            ads_mobile_sdk.n40 r0 = r0.a
            defpackage.wx4.L(r8)
            r8 = r4
            r4 = r0
            goto L52
        L32:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L38:
            defpackage.wx4.L(r8)
            yc2 r8 = r4.e
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.d = r8
            r0.e = r7
            r0.h = r2
            java.lang.Object r0 = r8.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L52
            return r1
        L52:
            if (r7 == 0) goto L5c
            java.util.Map r4 = r4.f     // Catch: java.lang.Throwable -> L5a
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L5a
            goto L61
        L5a:
            r4 = move-exception
            goto L67
        L5c:
            java.util.Map r4 = r4.f     // Catch: java.lang.Throwable -> L5a
            r4.putIfAbsent(r5, r6)     // Catch: java.lang.Throwable -> L5a
        L61:
            r8.c(r3)
            y44 r4 = defpackage.y44.a
            return r4
        L67:
            r8.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n40.a(java.lang.String, java.lang.String, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, java.lang.String r6, long r7, defpackage.ee0 r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.m40
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.m40 r0 = (ads_mobile_sdk.m40) r0
            int r1 = r0.h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.h = r1
            goto L18
        L13:
            ads_mobile_sdk.m40 r0 = new ads_mobile_sdk.m40
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f
            int r1 = r0.h
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            long r7 = r0.e
            yc2 r4 = r0.d
            java.lang.String r6 = r0.c
            java.lang.String r5 = r0.b
            ads_mobile_sdk.n40 r0 = r0.a
            defpackage.wx4.L(r9)
            r9 = r4
            r4 = r0
            goto L52
        L32:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L38:
            defpackage.wx4.L(r9)
            yc2 r9 = r4.e
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.d = r9
            r0.e = r7
            r0.h = r2
            java.lang.Object r0 = r9.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L52
            return r1
        L52:
            java.util.LinkedHashMap r0 = r4.h     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r0.get(r6)     // Catch: java.lang.Throwable -> L67
            ads_mobile_sdk.u13 r6 = (ads_mobile_sdk.u13) r6     // Catch: java.lang.Throwable -> L67
            if (r6 == 0) goto L69
            java.util.ArrayList r4 = r4.g     // Catch: java.lang.Throwable -> L67
            ads_mobile_sdk.e40 r0 = new ads_mobile_sdk.e40     // Catch: java.lang.Throwable -> L67
            r0.<init>(r5, r6, r7)     // Catch: java.lang.Throwable -> L67
            r4.add(r0)     // Catch: java.lang.Throwable -> L67
            goto L69
        L67:
            r4 = move-exception
            goto L6f
        L69:
            r9.c(r3)
            y44 r4 = defpackage.y44.a
            return r4
        L6f:
            r9.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n40.a(java.lang.String, java.lang.String, long, ee0):java.lang.Object");
    }
}
