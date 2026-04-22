package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import defpackage.as4;
import defpackage.ei4;
import defpackage.lj4;
import defpackage.mr4;
import defpackage.rt4;
import defpackage.vl5;
import defpackage.yc2;
import defpackage.ye0;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n9 {
    public static final List y = ei4.s("com.google.ads.mediation.admob.AdMobAdapter", "com.google.ads.mediation.admob.AdMobCustomTabsAdapter");
    public final defpackage.kf0 a;
    public final ye0 b;
    public final Context c;
    public final lj4 d;
    public final rt4 e;
    public final x f;
    public final nh g;
    public final mr4 h;
    public final cm0 i;
    public final kk2 j;
    public final defpackage.kk1 k;
    public final yc2 l;
    public final LinkedHashSet m;
    public final yc2 n;
    public final LinkedHashMap o;
    public final LinkedHashMap p;
    public long q;
    public defpackage.x6 r;
    public long s;
    public long t;
    public int u;
    public long v;
    public final AtomicBoolean w;
    public final defpackage.t70 x;

    public n9(defpackage.kf0 kf0Var, ye0 ye0Var, Context context, lj4 lj4Var, rt4 rt4Var, x xVar, nh nhVar, mr4 mr4Var, cm0 cm0Var, kk2 kk2Var, defpackage.kk1 kk1Var) {
        kf0Var.getClass();
        ye0Var.getClass();
        context.getClass();
        lj4Var.getClass();
        rt4Var.getClass();
        xVar.getClass();
        nhVar.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        kk1Var.getClass();
        this.a = kf0Var;
        this.b = ye0Var;
        this.c = context;
        this.d = lj4Var;
        this.e = rt4Var;
        this.f = xVar;
        this.g = nhVar;
        this.h = mr4Var;
        this.i = cm0Var;
        this.j = kk2Var;
        this.k = kk1Var;
        this.l = defpackage.ll0.a();
        this.m = new LinkedHashSet();
        this.n = defpackage.ll0.a();
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        int i = defpackage.es0.d;
        this.q = 0L;
        this.r = defpackage.rd.g(null, null, 7);
        this.s = 0L;
        this.t = 0L;
        this.v = 0L;
        this.w = new AtomicBoolean(false);
        this.x = vl5.b();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0371 A[Catch: all -> 0x0381, TryCatch #1 {all -> 0x0381, blocks: (B:101:0x036a, B:103:0x0371, B:105:0x0378, B:107:0x037c, B:109:0x0380, B:112:0x0384, B:113:0x0389, B:114:0x038a, B:115:0x0391, B:116:0x0392, B:117:0x0399, B:118:0x039a), top: B:204:0x036a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x039a A[Catch: all -> 0x0381, TRY_LEAVE, TryCatch #1 {all -> 0x0381, blocks: (B:101:0x036a, B:103:0x0371, B:105:0x0378, B:107:0x037c, B:109:0x0380, B:112:0x0384, B:113:0x0389, B:114:0x038a, B:115:0x0391, B:116:0x0392, B:117:0x0399, B:118:0x039a), top: B:204:0x036a }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e0 A[Catch: all -> 0x03f4, TRY_LEAVE, TryCatch #10 {all -> 0x03f4, blocks: (B:128:0x03d4, B:130:0x03e0), top: B:220:0x03d4, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x041e A[Catch: all -> 0x00d6, TryCatch #11 {all -> 0x00d6, blocks: (B:23:0x00c1, B:134:0x03f8, B:136:0x041e, B:137:0x0423, B:139:0x0438, B:140:0x0440, B:177:0x056c, B:178:0x056f, B:128:0x03d4, B:130:0x03e0), top: B:222:0x00c1, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0438 A[Catch: all -> 0x00d6, TryCatch #11 {all -> 0x00d6, blocks: (B:23:0x00c1, B:134:0x03f8, B:136:0x041e, B:137:0x0423, B:139:0x0438, B:140:0x0440, B:177:0x056c, B:178:0x056f, B:128:0x03d4, B:130:0x03e0), top: B:222:0x00c1, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0491 A[Catch: all -> 0x04e8, TryCatch #5 {all -> 0x04e8, blocks: (B:148:0x0487, B:149:0x048b, B:151:0x0491, B:154:0x04a2, B:156:0x04b6), top: B:211:0x0487, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x052a A[Catch: all -> 0x0560, TRY_LEAVE, TryCatch #0 {all -> 0x0560, blocks: (B:13:0x005c, B:162:0x04f2, B:164:0x052a, B:172:0x0562, B:173:0x0565, B:148:0x0487, B:149:0x048b, B:151:0x0491, B:154:0x04a2, B:156:0x04b6), top: B:203:0x005c, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0579 A[Catch: all -> 0x0589, TryCatch #7 {all -> 0x0589, blocks: (B:181:0x0572, B:183:0x0579, B:185:0x0580, B:187:0x0584, B:189:0x0588, B:192:0x058c, B:193:0x0591, B:194:0x0592, B:195:0x0599, B:196:0x059a, B:197:0x05a1, B:198:0x05a2), top: B:215:0x0572 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05a2 A[Catch: all -> 0x0589, TRY_LEAVE, TryCatch #7 {all -> 0x0589, blocks: (B:181:0x0572, B:183:0x0579, B:185:0x0580, B:187:0x0584, B:189:0x0588, B:192:0x058c, B:193:0x0591, B:194:0x0592, B:195:0x0599, B:196:0x059a, B:197:0x05a1, B:198:0x05a2), top: B:215:0x0572 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01de A[Catch: all -> 0x01f2, TRY_LEAVE, TryCatch #9 {all -> 0x01f2, blocks: (B:50:0x01d0, B:52:0x01de), top: B:218:0x01d0, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021c A[Catch: all -> 0x035c, TryCatch #13 {all -> 0x035c, blocks: (B:30:0x00fb, B:84:0x02ee, B:86:0x0326, B:94:0x035e, B:95:0x0361, B:33:0x012b, B:66:0x0265, B:38:0x0161, B:56:0x01f6, B:58:0x021c, B:59:0x0221, B:61:0x0236, B:62:0x023e, B:97:0x0364, B:98:0x0367, B:70:0x0283, B:71:0x0287, B:73:0x028d, B:76:0x029e, B:78:0x02b4, B:50:0x01d0, B:52:0x01de), top: B:225:0x0035, inners: #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0236 A[Catch: all -> 0x035c, TryCatch #13 {all -> 0x035c, blocks: (B:30:0x00fb, B:84:0x02ee, B:86:0x0326, B:94:0x035e, B:95:0x0361, B:33:0x012b, B:66:0x0265, B:38:0x0161, B:56:0x01f6, B:58:0x021c, B:59:0x0221, B:61:0x0236, B:62:0x023e, B:97:0x0364, B:98:0x0367, B:70:0x0283, B:71:0x0287, B:73:0x028d, B:76:0x029e, B:78:0x02b4, B:50:0x01d0, B:52:0x01de), top: B:225:0x0035, inners: #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028d A[Catch: all -> 0x02e6, TryCatch #3 {all -> 0x02e6, blocks: (B:70:0x0283, B:71:0x0287, B:73:0x028d, B:76:0x029e, B:78:0x02b4), top: B:207:0x0283, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0326 A[Catch: all -> 0x035c, TRY_LEAVE, TryCatch #13 {all -> 0x035c, blocks: (B:30:0x00fb, B:84:0x02ee, B:86:0x0326, B:94:0x035e, B:95:0x0361, B:33:0x012b, B:66:0x0265, B:38:0x0161, B:56:0x01f6, B:58:0x021c, B:59:0x0221, B:61:0x0236, B:62:0x023e, B:97:0x0364, B:98:0x0367, B:70:0x0283, B:71:0x0287, B:73:0x028d, B:76:0x029e, B:78:0x02b4, B:50:0x01d0, B:52:0x01de), top: B:225:0x0035, inners: #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0356  */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v19, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r14v23, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.n9 r30, defpackage.xh2 r31, defpackage.ee0 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, xh2, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.n9 r8, java.util.Set r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.b(ads_mobile_sdk.n9, java.util.Set, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.n9 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof ads_mobile_sdk.i9
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.i9 r0 = (ads_mobile_sdk.i9) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.i9 r0 = new ads_mobile_sdk.i9
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r6 = r0.b
            ads_mobile_sdk.n9 r0 = r0.a
            defpackage.wx4.L(r7)
            r7 = r6
            r6 = r0
            goto L55
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L32:
            defpackage.wx4.L(r7)
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.w
            boolean r7 = r7.getAndSet(r2)
            if (r7 != 0) goto L44
            t70 r7 = r6.x
            gp1 r7 = (defpackage.gp1) r7
            r7.a0()
        L44:
            yc2 r7 = r6.l
            r0.a = r6
            r0.b = r7
            r0.e = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L55
            return r1
        L55:
            java.util.LinkedHashSet r0 = r6.m     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L7d
        L5b:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L85
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L7f
            kf0 r1 = r6.a     // Catch: java.lang.Throwable -> L7d
            ads_mobile_sdk.j9 r2 = new ads_mobile_sdk.j9     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L7d
            zv0 r4 = defpackage.zv0.a     // Catch: java.lang.Throwable -> L7d
            r1.getClass()     // Catch: java.lang.Throwable -> L7d
            ads_mobile_sdk.q33 r5 = new ads_mobile_sdk.q33     // Catch: java.lang.Throwable -> L7d
            r5.<init>(r2, r3)     // Catch: java.lang.Throwable -> L7d
            r2 = 2
            defpackage.mk5.T(r1, r4, r5, r2)     // Catch: java.lang.Throwable -> L7d
            goto L5b
        L7d:
            r6 = move-exception
            goto L8b
        L7f:
            java.lang.ClassCastException r6 = new java.lang.ClassCastException     // Catch: java.lang.Throwable -> L7d
            r6.<init>()     // Catch: java.lang.Throwable -> L7d
            throw r6     // Catch: java.lang.Throwable -> L7d
        L85:
            y44 r6 = defpackage.y44.a     // Catch: java.lang.Throwable -> L7d
            r7.c(r3)
            return r6
        L8b:
            r7.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.b(ads_mobile_sdk.n9, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.m9
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.m9 r0 = (ads_mobile_sdk.m9) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.m9 r0 = new ads_mobile_sdk.m9
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r8 = r0.b
            ads_mobile_sdk.n9 r0 = r0.a
            defpackage.wx4.L(r9)
            r9 = r8
            r8 = r0
            goto L46
        L2c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r3
        L32:
            defpackage.wx4.L(r9)
            yc2 r9 = r8.n
            r0.a = r8
            r0.b = r9
            r0.e = r2
            java.lang.Object r0 = r9.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            int r0 = r8.u     // Catch: java.lang.Throwable -> L6a
            if (r0 != r2) goto L6c
            long r0 = r8.t     // Catch: java.lang.Throwable -> L6a
            int r2 = defpackage.es0.d     // Catch: java.lang.Throwable -> L6a
            mr4 r2 = r8.h     // Catch: java.lang.Throwable -> L6a
            r2.getClass()     // Catch: java.lang.Throwable -> L6a
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L6a
            gs0 r2 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> L6a
            long r4 = defpackage.as4.H(r4, r2)     // Catch: java.lang.Throwable -> L6a
            long r6 = r8.v     // Catch: java.lang.Throwable -> L6a
            long r4 = defpackage.es0.g(r4, r6)     // Catch: java.lang.Throwable -> L6a
            long r0 = defpackage.es0.h(r0, r4)     // Catch: java.lang.Throwable -> L6a
            r8.t = r0     // Catch: java.lang.Throwable -> L6a
            goto L6c
        L6a:
            r8 = move-exception
            goto L78
        L6c:
            int r0 = r8.u     // Catch: java.lang.Throwable -> L6a
            int r0 = r0 + (-1)
            r8.u = r0     // Catch: java.lang.Throwable -> L6a
            r9.c(r3)
            y44 r8 = defpackage.y44.a
            return r8
        L78:
            r9.c(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.b(ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022e A[Catch: all -> 0x0232, TryCatch #1 {all -> 0x0232, blocks: (B:103:0x0224, B:105:0x022e, B:109:0x0236), top: B:145:0x0224, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0261 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:15:0x004a, B:111:0x0254, B:114:0x025d, B:116:0x0261, B:112:0x0259, B:113:0x025c, B:22:0x0062, B:94:0x01f7, B:96:0x01fe, B:97:0x0205, B:99:0x0209, B:103:0x0224, B:105:0x022e, B:109:0x0236), top: B:144:0x0034, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108 A[Catch: all -> 0x007f, TryCatch #9 {all -> 0x007f, blocks: (B:25:0x0078, B:56:0x015f, B:59:0x0168, B:61:0x016c, B:57:0x0164, B:58:0x0167, B:30:0x008a, B:39:0x0101, B:41:0x0108, B:42:0x010f, B:44:0x0113, B:48:0x012f, B:50:0x0139, B:54:0x0141), top: B:144:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0113 A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #9 {all -> 0x007f, blocks: (B:25:0x0078, B:56:0x015f, B:59:0x0168, B:61:0x016c, B:57:0x0164, B:58:0x0167, B:30:0x008a, B:39:0x0101, B:41:0x0108, B:42:0x010f, B:44:0x0113, B:48:0x012f, B:50:0x0139, B:54:0x0141), top: B:144:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[Catch: all -> 0x013d, TryCatch #6 {all -> 0x013d, blocks: (B:48:0x012f, B:50:0x0139, B:54:0x0141), top: B:153:0x012f, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016c A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #9 {all -> 0x007f, blocks: (B:25:0x0078, B:56:0x015f, B:59:0x0168, B:61:0x016c, B:57:0x0164, B:58:0x0167, B:30:0x008a, B:39:0x0101, B:41:0x0108, B:42:0x010f, B:44:0x0113, B:48:0x012f, B:50:0x0139, B:54:0x0141), top: B:144:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0183 A[Catch: all -> 0x0193, TryCatch #2 {all -> 0x0193, blocks: (B:67:0x017c, B:69:0x0183, B:71:0x018a, B:73:0x018e, B:75:0x0192, B:78:0x0196, B:79:0x019b, B:80:0x019c, B:81:0x01a3, B:82:0x01a4, B:83:0x01ab, B:84:0x01ac), top: B:147:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ac A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #2 {all -> 0x0193, blocks: (B:67:0x017c, B:69:0x0183, B:71:0x018a, B:73:0x018e, B:75:0x0192, B:78:0x0196, B:79:0x019b, B:80:0x019c, B:81:0x01a3, B:82:0x01a4, B:83:0x01ab, B:84:0x01ac), top: B:147:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fe A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:15:0x004a, B:111:0x0254, B:114:0x025d, B:116:0x0261, B:112:0x0259, B:113:0x025c, B:22:0x0062, B:94:0x01f7, B:96:0x01fe, B:97:0x0205, B:99:0x0209, B:103:0x0224, B:105:0x022e, B:109:0x0236), top: B:144:0x0034, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0209 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:15:0x004a, B:111:0x0254, B:114:0x025d, B:116:0x0261, B:112:0x0259, B:113:0x025c, B:22:0x0062, B:94:0x01f7, B:96:0x01fe, B:97:0x0205, B:99:0x0209, B:103:0x0224, B:105:0x022e, B:109:0x0236), top: B:144:0x0034, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ads_mobile_sdk.k8] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [long] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r5v5, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r7v11, types: [sj4] */
    /* JADX WARN: Type inference failed for: r7v6, types: [sj4] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.n9 r17, java.lang.String r18, ads_mobile_sdk.k8 r19, long r20, defpackage.ee0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, java.lang.String, ads_mobile_sdk.k8, long, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x01cd, code lost:
    
        if (defpackage.t83.z((java.util.List) r0, r2) == r10) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184 A[Catch: all -> 0x01a6, TRY_LEAVE, TryCatch #0 {all -> 0x01a6, blocks: (B:61:0x0176, B:63:0x0184), top: B:75:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0175 -> B:75:0x0176). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.n9 r17, java.util.Set r18, defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, java.util.Set, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.n9 r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.u8
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.u8 r0 = (ads_mobile_sdk.u8) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.u8 r0 = new ads_mobile_sdk.u8
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.n9 r0 = r0.a
            defpackage.wx4.L(r5)
            r5 = r4
            r4 = r0
            goto L46
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r3
        L32:
            defpackage.wx4.L(r5)
            yc2 r5 = r4.n
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            java.util.LinkedHashMap r4 = r4.o     // Catch: java.lang.Throwable -> L50
            java.util.Map r4 = defpackage.y32.P(r4)     // Catch: java.lang.Throwable -> L50
            r5.c(r3)
            return r4
        L50:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, ee0):java.lang.Object");
    }

    public final long a() {
        int i = this.u;
        long jH = this.t;
        if (i != 0) {
            int i2 = defpackage.es0.d;
            this.h.getClass();
            jH = defpackage.es0.h(jH, defpackage.es0.g(as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS), this.v));
        }
        return defpackage.es0.e(jH);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c9, code lost:
    
        if (r4.b(r3) != r11) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.n9 r18, java.lang.String r19, ads_mobile_sdk.k8 r20, defpackage.ee0 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, java.lang.String, ads_mobile_sdk.k8, ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060 A[PHI: r0 r4 r5 r6 r7 r11 r12 r13
      0x0060: PHI (r0v14 long) = (r0v13 long), (r0v23 long) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r4v15 yc2) = (r4v13 yc2), (r4v20 yc2) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v7 java.lang.String) = (r5v5 java.lang.String), (r5v9 java.lang.String) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r6v3 w6) = (r6v2 w6), (r6v7 w6) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r7v6 ev4) = (r7v5 ev4), (r7v12 ev4) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r11v5 y6) = (r11v4 y6), (r11v14 y6) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v9 java.lang.String) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r13v4 ads_mobile_sdk.n9) = (r13v3 ads_mobile_sdk.n9), (r13v8 ads_mobile_sdk.n9) binds: [B:44:0x0174, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.zs4 r20, java.lang.String r21, ads_mobile_sdk.k8 r22, defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(zs4, java.lang.String, ads_mobile_sdk.k8, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.n9 r6, ads_mobile_sdk.r8 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof ads_mobile_sdk.k9
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.k9 r0 = (ads_mobile_sdk.k9) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.k9 r0 = new ads_mobile_sdk.k9
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            yc2 r6 = r0.c
            x6 r7 = r0.b
            ads_mobile_sdk.n9 r0 = r0.a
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
            yc2 r8 = r6.n
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r2
            java.lang.Object r0 = r8.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r6.r = r7     // Catch: java.lang.Throwable -> L6b
            int r7 = defpackage.es0.d     // Catch: java.lang.Throwable -> L6b
            mr4 r7 = r6.h     // Catch: java.lang.Throwable -> L6b
            r7.getClass()     // Catch: java.lang.Throwable -> L6b
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L6b
            gs0 r7 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> L6b
            long r0 = defpackage.as4.H(r0, r7)     // Catch: java.lang.Throwable -> L6b
            long r4 = r6.q     // Catch: java.lang.Throwable -> L6b
            long r0 = defpackage.es0.g(r0, r4)     // Catch: java.lang.Throwable -> L6b
            r6.s = r0     // Catch: java.lang.Throwable -> L6b
            y44 r6 = defpackage.y44.a     // Catch: java.lang.Throwable -> L6b
            r8.c(r3)
            return r6
        L6b:
            r6 = move-exception
            r8.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ads_mobile_sdk.n9, ads_mobile_sdk.r8, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ads_mobile_sdk.l9
            if (r0 == 0) goto L13
            r0 = r7
            ads_mobile_sdk.l9 r0 = (ads_mobile_sdk.l9) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.l9 r0 = new ads_mobile_sdk.l9
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r6 = r0.b
            ads_mobile_sdk.n9 r0 = r0.a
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
            yc2 r7 = r6.n
            r0.a = r6
            r0.b = r7
            r0.e = r2
            java.lang.Object r0 = r7.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            int r0 = r6.u     // Catch: java.lang.Throwable -> L59
            if (r0 != 0) goto L6c
            long r0 = r6.v     // Catch: java.lang.Throwable -> L59
            r4 = 0
            boolean r0 = defpackage.es0.d(r0, r4)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L5b
            long r0 = r6.q     // Catch: java.lang.Throwable -> L59
            r6.v = r0     // Catch: java.lang.Throwable -> L59
            goto L6c
        L59:
            r6 = move-exception
            goto L77
        L5b:
            mr4 r0 = r6.h     // Catch: java.lang.Throwable -> L59
            r0.getClass()     // Catch: java.lang.Throwable -> L59
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L59
            gs0 r4 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> L59
            long r0 = defpackage.as4.H(r0, r4)     // Catch: java.lang.Throwable -> L59
            r6.v = r0     // Catch: java.lang.Throwable -> L59
        L6c:
            int r0 = r6.u     // Catch: java.lang.Throwable -> L59
            int r0 = r0 + r2
            r6.u = r0     // Catch: java.lang.Throwable -> L59
            r7.c(r3)
            y44 r6 = defpackage.y44.a
            return r6
        L77:
            r7.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n9.a(ee0):java.lang.Object");
    }
}
