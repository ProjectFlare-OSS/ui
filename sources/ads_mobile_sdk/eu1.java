package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import defpackage.as4;
import defpackage.mr4;
import defpackage.ru4;
import defpackage.tu4;
import defpackage.yc2;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eu1 implements ru4 {
    public final Context a;
    public final defpackage.kf0 b;
    public final mr4 c;
    public final tu4 d;
    public final Set e;
    public ConnectivityManager f;
    public yt1 g;
    public final yc2 h;
    public boolean i;
    public long j;
    public py2 k;
    public final AtomicBoolean l;
    public final AtomicInteger m;
    public final AtomicInteger n;

    public eu1(Context context, defpackage.kf0 kf0Var, mr4 mr4Var, tu4 tu4Var, Set set) {
        context.getClass();
        kf0Var.getClass();
        mr4Var.getClass();
        tu4Var.getClass();
        set.getClass();
        this.a = context;
        this.b = kf0Var;
        this.c = mr4Var;
        this.d = tu4Var;
        this.e = set;
        this.h = defpackage.ll0.a();
        this.i = true;
        int i = defpackage.es0.d;
        this.j = defpackage.es0.g(0L, as4.G(1, defpackage.gs0.SECONDS));
        this.l = new AtomicBoolean(true);
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x017c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0180 A[Catch: all -> 0x01ad, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01ad, blocks: (B:61:0x0174, B:65:0x0180, B:74:0x01b1), top: B:108:0x0174 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ee A[Catch: all -> 0x01f3, TryCatch #0 {all -> 0x01f3, blocks: (B:82:0x01df, B:84:0x01ee, B:88:0x01f6, B:90:0x01ff, B:92:0x0205), top: B:104:0x01df }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ff A[Catch: all -> 0x01f3, TryCatch #0 {all -> 0x01f3, blocks: (B:82:0x01df, B:84:0x01ee, B:88:0x01f6, B:90:0x01ff, B:92:0x0205), top: B:104:0x01df }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0219 A[LOOP:0: B:95:0x0213->B:97:0x0219, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r24, android.net.Network r26, android.net.NetworkCapabilities r27, boolean r28, defpackage.ee0 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.eu1.a(long, android.net.Network, android.net.NetworkCapabilities, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.eu1.b(ee0):java.lang.Object");
    }

    public final boolean c() {
        return this.l.get();
    }

    public final int b() {
        return this.n.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r12 instanceof ads_mobile_sdk.qt1
            if (r0 == 0) goto L13
            r0 = r12
            ads_mobile_sdk.qt1 r0 = (ads_mobile_sdk.qt1) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.qt1 r0 = new ads_mobile_sdk.qt1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r11 = r0.b
            ads_mobile_sdk.eu1 r0 = r0.a
            defpackage.wx4.L(r12)
            r12 = r11
            r11 = r0
            goto L46
        L2c:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            return r3
        L32:
            defpackage.wx4.L(r12)
            yc2 r12 = r11.h
            r0.a = r11
            r0.b = r12
            r0.e = r2
            java.lang.Object r0 = r12.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            ads_mobile_sdk.py2 r0 = r11.k     // Catch: java.lang.Throwable -> La6
            r12.c(r3)
            if (r0 != 0) goto La5
            ads_mobile_sdk.py2 r4 = new ads_mobile_sdk.py2
            android.content.Context r12 = r11.a
            r12.getClass()
            java.lang.Class<android.telephony.TelephonyManager> r0 = android.telephony.TelephonyManager.class
            java.lang.Object r12 = r12.getSystemService(r0)
            android.telephony.TelephonyManager r12 = (android.telephony.TelephonyManager) r12
            java.lang.String r5 = r12.getNetworkOperator()
            r5.getClass()
            android.content.Context r12 = r11.a
            int r6 = defpackage.jw.c(r12, r3)
            android.content.Context r12 = r11.a
            int r7 = defpackage.jw.f(r12)
            android.content.Context r12 = r11.a
            r12.getClass()
            java.lang.Object r12 = r12.getSystemService(r0)
            android.telephony.TelephonyManager r12 = (android.telephony.TelephonyManager) r12
            int r8 = r12.getPhoneType()
            android.content.Context r12 = r11.a
            r12.getClass()
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = defpackage.jw.e(r12, r0)
            if (r0 == 0) goto L99
            java.lang.Class<android.net.ConnectivityManager> r0 = android.net.ConnectivityManager.class
            java.lang.Object r12 = r12.getSystemService(r0)
            android.net.ConnectivityManager r12 = (android.net.ConnectivityManager) r12
            boolean r12 = r12.isActiveNetworkMetered()
        L97:
            r9 = r12
            goto L9b
        L99:
            r12 = 0
            goto L97
        L9b:
            android.content.Context r11 = r11.a
            int r10 = defpackage.jw.b(r11)
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        La5:
            return r0
        La6:
            r0 = move-exception
            r11 = r0
            r12.c(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.eu1.a(ee0):java.lang.Object");
    }

    public final int a() {
        return this.m.get();
    }
}
