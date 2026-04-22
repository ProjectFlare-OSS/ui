package ads_mobile_sdk;

import android.content.Context;
import defpackage.d55;
import defpackage.fp4;
import defpackage.mk5;
import defpackage.rj2;
import defpackage.uy4;
import defpackage.vl4;
import defpackage.vl5;
import defpackage.wx4;
import defpackage.y44;
import defpackage.yc2;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xz implements vl4 {
    public final cm0 a;
    public final uy4 b;
    public final Context c;
    public final kk2 d;
    public final defpackage.kk1 e;
    public final jt f;
    public rp g;
    public fp4 h;
    public final yc2 i;
    public final AtomicReference j;
    public final AtomicReference k;
    public final defpackage.t70 l;
    public final defpackage.t70 m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final defpackage.kf0 p;

    public xz(cm0 cm0Var, kt ktVar, uy4 uy4Var, Context context, kk2 kk2Var, defpackage.kk1 kk1Var) {
        ktVar.getClass();
        uy4Var.getClass();
        context.getClass();
        this.a = cm0Var;
        this.b = uy4Var;
        this.c = context;
        this.d = kk2Var;
        this.e = kk1Var;
        jt jtVarA = ktVar.a();
        this.f = jtVarA;
        this.i = defpackage.ll0.a();
        this.j = new AtomicReference();
        this.k = new AtomicReference();
        this.l = vl5.b();
        this.m = vl5.b();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.p = wx4.e(new defpackage.yx0(jtVarA).plus(rj2.a()).plus(new l33()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0106, code lost:
    
        if (r14 == r4) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0229, code lost:
    
        if (r14.a(r2, r12, r3) == r4) goto L83;
     */
    /* JADX WARN: Path cross not found for [B:33:0x00d1, B:37:0x00dc], limit reached: 89 */
    /* JADX WARN: Path cross not found for [B:37:0x00dc, B:33:0x00d1], limit reached: 89 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154 A[LOOP:0: B:50:0x014e->B:52:0x0154, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0197 -> B:60:0x019e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.uv0 r20, org.chromium.net.CronetEngine r21, defpackage.ee0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(ads_mobile_sdk.uv0, org.chromium.net.CronetEngine, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final Object a(i71 i71Var) {
        boolean andSet = this.n.getAndSet(true);
        y44 y44Var = y44.a;
        if (andSet) {
            return y44Var;
        }
        defpackage.kf0 kf0Var = this.p;
        hz hzVar = new hz(this, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(hzVar, null), 2);
        return y44Var;
    }

    @Override // defpackage.vl4
    public final Object a(int i, long j, d4 d4Var) {
        boolean andSet = this.o.getAndSet(true);
        y44 y44Var = y44.a;
        if (andSet) {
            return y44Var;
        }
        defpackage.kf0 kf0Var = this.p;
        iz izVar = new iz(this, j, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(izVar, null), 2);
        return y44Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        if (r0.invoke(r7) == r2) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x010f, code lost:
    
        if (r0.invoke(r7) == r2) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:50:0x00ca, B:52:0x00d1, B:54:0x00d8, B:56:0x00dc, B:58:0x00e0, B:61:0x00e4, B:62:0x00e9, B:63:0x00ea, B:64:0x00f1, B:65:0x00f2, B:66:0x00f9, B:67:0x00fa), top: B:106:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:50:0x00ca, B:52:0x00d1, B:54:0x00d8, B:56:0x00dc, B:58:0x00e0, B:61:0x00e4, B:62:0x00e9, B:63:0x00ea, B:64:0x00f1, B:65:0x00f2, B:66:0x00f9, B:67:0x00fa), top: B:106:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f A[Catch: all -> 0x012f, TryCatch #7 {all -> 0x012f, blocks: (B:80:0x0118, B:82:0x011f, B:84:0x0126, B:86:0x012a, B:88:0x012e, B:91:0x0132, B:92:0x0137, B:93:0x0138, B:94:0x013f, B:95:0x0140, B:96:0x0147, B:97:0x0148), top: B:119:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0148 A[Catch: all -> 0x012f, TRY_LEAVE, TryCatch #7 {all -> 0x012f, blocks: (B:80:0x0118, B:82:0x011f, B:84:0x0126, B:86:0x012a, B:88:0x012e, B:91:0x0132, B:92:0x0137, B:93:0x0138, B:94:0x013f, B:95:0x0140, B:96:0x0147, B:97:0x0148), top: B:119:0x0118 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.concurrent.atomic.AtomicReference r15, defpackage.t70 r16, java.lang.Long r17, defpackage.ee0 r18) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(java.util.concurrent.atomic.AtomicReference, t70, java.lang.Long, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final void a(defpackage.lg0 lg0Var) {
        lg0Var.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, java.util.UUID r10, defpackage.fq1 r11, defpackage.ee0 r12) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "GoogleMobileAdsNetwork"
            java.lang.String r1 = "GMA Debug CONTENT "
            boolean r2 = r12 instanceof ads_mobile_sdk.oz
            if (r2 == 0) goto L17
            r2 = r12
            ads_mobile_sdk.oz r2 = (ads_mobile_sdk.oz) r2
            int r3 = r2.e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.e = r3
            goto L1c
        L17:
            ads_mobile_sdk.oz r2 = new ads_mobile_sdk.oz
            r2.<init>(r8, r12)
        L1c:
            java.lang.Object r12 = r2.c
            int r3 = r2.e
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L34
            if (r3 != r4) goto L2e
            yc2 r8 = r2.b
            fq1 r9 = r2.a
            defpackage.wx4.L(r12)
            goto L81
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L34:
            defpackage.wx4.L(r12)
            fq1 r12 = new fq1
            r12.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r6)
            java.lang.String r6 = "timestamp"
            r12.u(r3, r6)
            java.lang.String r3 = "event"
            r12.w(r3, r9)
            pp1 r9 = new pp1
            r9.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "network_request_"
            r3.<init>(r6)
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            r9.u(r10)
            java.lang.String r10 = "components"
            r12.t(r10, r9)
            java.lang.String r9 = "params"
            r12.t(r9, r11)
            yc2 r8 = r8.i
            r2.a = r12
            r2.b = r8
            r2.e = r4
            java.lang.Object r9 = r8.b(r2)
            lf0 r10 = defpackage.lf0.a
            if (r9 != r10) goto L80
            return r10
        L80:
            r9 = r12
        L81:
            java.lang.String r10 = "GMA Debug BEGIN"
            r11 = 2
            ads_mobile_sdk.fp0.a(r10, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La1
            r10.<init>(r1)     // Catch: java.lang.Throwable -> La1
            r10.append(r9)     // Catch: java.lang.Throwable -> La1
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> La1
            ads_mobile_sdk.fp0.a(r9, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            java.lang.String r9 = "GMA Debug FINISH"
            ads_mobile_sdk.fp0.a(r9, r5, r0, r11)     // Catch: java.lang.Throwable -> La1
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> La1
            r8.c(r5)
            return r9
        La1:
            r9 = move-exception
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(java.lang.String, java.util.UUID, fq1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f7, code lost:
    
        if (r0.a("onNetworkRequestError", r2, r3, r4) == r11) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.wv0 r18, java.util.UUID r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(ads_mobile_sdk.wv0, java.util.UUID, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, java.util.Map r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof ads_mobile_sdk.qz
            if (r0 == 0) goto L13
            r0 = r11
            ads_mobile_sdk.qz r0 = (ads_mobile_sdk.qz) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.qz r0 = new ads_mobile_sdk.qz
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.e
            int r1 = r0.g
            lf0 r2 = defpackage.lf0.a
            y44 r3 = defpackage.y44.a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L44
            if (r1 == r5) goto L34
            if (r1 != r4) goto L2e
            defpackage.wx4.L(r11)
            goto Lc1
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r6
        L34:
            java.lang.String r8 = r0.d
            ads_mobile_sdk.tv0 r9 = r0.c
            ads_mobile_sdk.tv0 r10 = r0.b
            ads_mobile_sdk.xz r1 = r0.a
            defpackage.wx4.L(r11)
            r7 = r11
            r11 = r8
            r8 = r1
            r1 = r7
            goto L93
        L44:
            defpackage.wx4.L(r11)
            ads_mobile_sdk.tv0 r11 = new ads_mobile_sdk.tv0
            r11.<init>()
            ads_mobile_sdk.tv0 r9 = r11.b(r9)
            java.lang.String r11 = "GET"
            ads_mobile_sdk.tv0 r9 = r9.a(r11, r6)
            if (r10 == 0) goto L7c
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L60:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L7c
            java.lang.Object r11 = r10.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r1 = r11.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r11 = r11.getValue()
            java.lang.String r11 = (java.lang.String) r11
            r9.a(r1, r11)
            goto L60
        L7c:
            uy4 r10 = r8.b
            r0.a = r8
            r0.b = r9
            r0.c = r9
            java.lang.String r11 = "User-Agent"
            r0.d = r11
            r0.g = r5
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r2) goto L91
            goto Lc0
        L91:
            r1 = r10
            r10 = r9
        L93:
            java.lang.String r1 = (java.lang.String) r1
            r9.a(r11, r1)
            ads_mobile_sdk.uv0 r9 = r10.a()
            java.util.UUID r10 = java.util.UUID.randomUUID()
            r10.getClass()
            r0.a = r6
            r0.b = r6
            r0.c = r6
            r0.d = r6
            r0.g = r4
            r8.getClass()
            fq1 r9 = defpackage.jg0.b(r9)
            java.lang.String r11 = "onNetworkRequest"
            java.lang.Object r8 = r8.a(r11, r10, r9, r0)
            if (r8 != r2) goto Lbd
            goto Lbe
        Lbd:
            r8 = r3
        Lbe:
            if (r8 != r2) goto Lc1
        Lc0:
            return r2
        Lc1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(java.lang.String, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final Object a(uv0 uv0Var, defpackage.es0 es0Var, lu1 lu1Var) {
        return vl4.a(this, uv0Var, es0Var, null, lu1Var, 4);
    }

    @Override // defpackage.vl4
    public final Object a(URL url, wi0 wi0Var, defpackage.ee0 ee0Var) {
        return vl4.a(this, new uv0(d55.d(url, wi0Var, this.a), "GET", defpackage.y32.P(new LinkedHashMap()), null, wi0Var), null, null, ee0Var, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.net.URL r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(java.net.URL, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ad, code lost:
    
        if (r2 != r9) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.vl4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.uv0 r19, defpackage.es0 r20, java.util.Map r21, boolean r22, defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(ads_mobile_sdk.uv0, es0, java.util.Map, boolean, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final Object a(URL url, defpackage.es0 es0Var, Map map, boolean z, defpackage.ee0 ee0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        url.getClass();
        return vl4.a(this, new uv0(url, "GET", defpackage.y32.P(linkedHashMap), null, null), es0Var, map, ee0Var, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.xz r7, org.chromium.net.CronetEngine.Builder r8, java.lang.Long r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.xz.a(ads_mobile_sdk.xz, org.chromium.net.CronetEngine$Builder, java.lang.Long, ee0):java.lang.Object");
    }

    @Override // defpackage.vl4
    public final void a(rp rpVar) {
        rpVar.getClass();
        this.g = rpVar;
    }

    @Override // defpackage.vl4
    public final void a(fp4 fp4Var) {
        fp4Var.getClass();
        this.h = fp4Var;
    }
}
