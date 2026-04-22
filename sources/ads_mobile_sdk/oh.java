package ads_mobile_sdk;

import defpackage.yc2;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh {
    public final ll0 a;
    public final yc2 b;
    public final LinkedHashMap c;
    public final AtomicInteger d;
    public final AtomicInteger e;
    public final AtomicReference f;
    public final AtomicBoolean g;

    public oh(ll0 ll0Var) {
        ll0Var.getClass();
        this.a = ll0Var;
        this.b = defpackage.ll0.a();
        this.c = new LinkedHashMap();
        this.d = new AtomicInteger(0);
        this.e = new AtomicInteger(0);
        this.f = new AtomicReference("");
        this.g = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.oh r4, java.lang.String r5, java.lang.String r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.mh
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.mh r0 = (ads_mobile_sdk.mh) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.mh r0 = new ads_mobile_sdk.mh
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.e
            int r1 = r0.g
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L36
            if (r1 != r2) goto L30
            yc2 r4 = r0.d
            java.lang.String r6 = r0.c
            java.lang.String r5 = r0.b
            ads_mobile_sdk.oh r0 = r0.a
            defpackage.wx4.L(r7)
            r7 = r4
            r4 = r0
            goto L4e
        L30:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L36:
            defpackage.wx4.L(r7)
            yc2 r7 = r4.b
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.d = r7
            r0.g = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4e
            return r1
        L4e:
            if (r6 == 0) goto L5f
            int r0 = r6.length()     // Catch: java.lang.Throwable -> L5d
            if (r0 != 0) goto L57
            goto L5f
        L57:
            java.util.LinkedHashMap r4 = r4.c     // Catch: java.lang.Throwable -> L5d
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L5d
            goto L64
        L5d:
            r4 = move-exception
            goto L6a
        L5f:
            java.util.LinkedHashMap r4 = r4.c     // Catch: java.lang.Throwable -> L5d
            r4.remove(r5)     // Catch: java.lang.Throwable -> L5d
        L64:
            r7.c(r3)
            y44 r4 = defpackage.y44.a
            return r4
        L6a:
            r7.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.oh.a(ads_mobile_sdk.oh, java.lang.String, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.oh r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.eh
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.eh r0 = (ads_mobile_sdk.eh) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.eh r0 = new ads_mobile_sdk.eh
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L30
            if (r1 != r2) goto L2a
            yc2 r4 = r0.b
            ads_mobile_sdk.oh r0 = r0.a
            defpackage.wx4.L(r5)
            goto L46
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L30:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.b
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
            java.util.LinkedHashMap r5 = r0.c     // Catch: java.lang.Throwable -> L50
            r4.c(r3)
            java.util.Map r4 = defpackage.y32.P(r5)
            return r4
        L50:
            r5 = move-exception
            r4.c(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.oh.a(ads_mobile_sdk.oh, ee0):java.lang.Object");
    }
}
