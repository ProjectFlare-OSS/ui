package ads_mobile_sdk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.ad2;
import defpackage.ay4;
import defpackage.cw4;
import defpackage.e6;
import defpackage.ev4;
import defpackage.fp4;
import defpackage.kt4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.nv4;
import defpackage.ul4;
import defpackage.vl4;
import defpackage.yc2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t11 extends lz0 implements fp4, ay4, ul4 {
    public static final e6 I = new e6(4, "Ad inspector cannot be opened because it is already open.");
    public static final e6 J = new e6(2, "Ad inspector failed to load.");
    public static final e6 K = new e6(1, "Ad inspector had an internal error.");
    public static final e6 L = new e6(3, "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
    public defpackage.fq1 A;
    public p01 B;
    public final yc2 C;
    public long D;
    public final LinkedHashMap E;
    public final LinkedHashMap F;
    public final yc2 G;
    public WeakReference H;
    public final Context c;
    public final defpackage.kf0 d;
    public final String e;
    public final nv4 f;
    public final nv4 g;
    public final com.google.gson.a h;
    public final cm0 i;
    public final mr4 j;
    public final vl4 k;
    public final a31 l;
    public final ge m;
    public final nh n;
    public final kt4 o;
    public final z93 p;
    public final kk2 q;
    public final eh2 r;
    public final nv4 s;
    public final g01 t;
    public final fw u;
    public final ng v;
    public final yc2 w;
    public y21 x;
    public boolean y;
    public defpackage.fq1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t11(Context context, defpackage.kf0 kf0Var, String str, cw4 cw4Var, cw4 cw4Var2, com.google.gson.a aVar, cm0 cm0Var, mr4 mr4Var, vl4 vl4Var, a31 a31Var, ge geVar, nh nhVar, kt4 kt4Var, z93 z93Var, kk2 kk2Var, eh2 eh2Var, cw4 cw4Var3, g01 g01Var, fw fwVar, ng ngVar) {
        super(iq0.CUI_NAME_SDKINIT_INIT_AD_INSPECTOR, false);
        context.getClass();
        kf0Var.getClass();
        str.getClass();
        cw4Var.getClass();
        cw4Var2.getClass();
        aVar.getClass();
        cm0Var.getClass();
        mr4Var.getClass();
        vl4Var.getClass();
        a31Var.getClass();
        geVar.getClass();
        nhVar.getClass();
        kt4Var.getClass();
        z93Var.getClass();
        kk2Var.getClass();
        eh2Var.getClass();
        cw4Var3.getClass();
        g01Var.getClass();
        fwVar.getClass();
        ngVar.getClass();
        this.c = context;
        this.d = kf0Var;
        this.e = str;
        this.f = cw4Var;
        this.g = cw4Var2;
        this.h = aVar;
        this.i = cm0Var;
        this.j = mr4Var;
        this.k = vl4Var;
        this.l = a31Var;
        this.m = geVar;
        this.n = nhVar;
        this.o = kt4Var;
        this.p = z93Var;
        this.q = kk2Var;
        this.r = eh2Var;
        this.s = cw4Var3;
        this.t = g01Var;
        this.u = fwVar;
        this.v = ngVar;
        this.w = new ad2(false);
        this.z = new defpackage.fq1();
        this.A = new defpackage.fq1();
        this.B = p01.UNKNOWN;
        this.C = new ad2(false);
        this.E = new LinkedHashMap();
        this.F = new LinkedHashMap();
        this.G = new ad2(false);
        this.H = new WeakReference(null);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03d1 A[Catch: all -> 0x044a, TRY_LEAVE, TryCatch #18 {all -> 0x044a, blocks: (B:127:0x03cb, B:129:0x03d1, B:135:0x0409), top: B:335:0x03cb }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0409 A[Catch: all -> 0x044a, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x044a, blocks: (B:127:0x03cb, B:129:0x03d1, B:135:0x0409), top: B:335:0x03cb }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0433 A[Catch: all -> 0x043c, TRY_LEAVE, TryCatch #7 {all -> 0x043c, blocks: (B:40:0x0130, B:139:0x042b, B:141:0x0433), top: B:322:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0476 A[Catch: all -> 0x0486, TryCatch #15 {all -> 0x0486, blocks: (B:172:0x046f, B:174:0x0476, B:176:0x047d, B:178:0x0481, B:180:0x0485, B:183:0x0489, B:184:0x048e, B:185:0x048f, B:186:0x0496, B:187:0x0497, B:188:0x049e, B:189:0x049f), top: B:331:0x046f }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x049f A[Catch: all -> 0x0486, TRY_LEAVE, TryCatch #15 {all -> 0x0486, blocks: (B:172:0x046f, B:174:0x0476, B:176:0x047d, B:178:0x0481, B:180:0x0485, B:183:0x0489, B:184:0x048e, B:185:0x048f, B:186:0x0496, B:187:0x0497, B:188:0x049e, B:189:0x049f), top: B:331:0x046f }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04d7 A[Catch: all -> 0x0507, TRY_LEAVE, TryCatch #16 {all -> 0x0507, blocks: (B:201:0x04d2, B:203:0x04d7, B:208:0x050a, B:210:0x0512, B:213:0x0542, B:286:0x06d8, B:287:0x06db, B:199:0x04cb), top: B:332:0x04cb, inners: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x050a A[Catch: all -> 0x0507, TRY_ENTER, TryCatch #16 {all -> 0x0507, blocks: (B:201:0x04d2, B:203:0x04d7, B:208:0x050a, B:210:0x0512, B:213:0x0542, B:286:0x06d8, B:287:0x06db, B:199:0x04cb), top: B:332:0x04cb, inners: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f8 A[Catch: all -> 0x06c4, PHI: r0 r1 r2 r3 r7 r8 r12 r15
      0x05f8: PHI (r0v132 ??) = (r0v162 ??), (r0v163 ??) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r1v80 ??) = (r1v103 ??), (r1v104 ??) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r2v58 ??) = (r2v76 ??), (r2v77 ??) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r3v52 java.lang.String) = (r3v42 java.lang.String), (r3v53 java.lang.String) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r7v57 ??) = (r7v74 ??), (r7v75 ??) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r8v39 java.lang.Object) = (r8v37 java.lang.Object), (r8v41 java.lang.Object) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r12v10 ads_mobile_sdk.t11) = (r12v8 ads_mobile_sdk.t11), (r12v11 ads_mobile_sdk.t11) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x05f8: PHI (r15v14 java.lang.Object) = (r15v12 java.lang.Object), (r15v15 java.lang.Object) binds: [B:236:0x05f4, B:27:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x06c4, blocks: (B:245:0x0620, B:26:0x00ad, B:238:0x05f8, B:240:0x0608), top: B:327:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0644 A[Catch: all -> 0x06c0, PHI: r0 r1 r2 r3 r7 r9 r12
      0x0644: PHI (r0v144 ads_mobile_sdk.bs0) = (r0v141 ads_mobile_sdk.bs0), (r0v155 ads_mobile_sdk.bs0) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r1v88 ??) = (r1v99 ??), (r1v100 ??) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r2v64 ??) = (r2v72 ??), (r2v73 ??) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r3v59 java.lang.Object) = (r3v57 java.lang.Object), (r3v1 java.lang.Object) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r7v65 ??) = (r7v70 ??), (r7v71 ??) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r9v50 ??) = (r9v57 ??), (r9v58 ??) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0644: PHI (r12v14 ads_mobile_sdk.t11) = (r12v12 ads_mobile_sdk.t11), (r12v15 ads_mobile_sdk.t11) binds: [B:246:0x0641, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #10 {all -> 0x06c0, blocks: (B:248:0x0644, B:250:0x064a, B:256:0x0681, B:239:0x0606, B:241:0x0616, B:223:0x0589, B:225:0x0593, B:227:0x0597, B:229:0x059d, B:235:0x05d5), top: B:326:0x0589 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x064a A[Catch: all -> 0x06c0, TRY_LEAVE, TryCatch #10 {all -> 0x06c0, blocks: (B:248:0x0644, B:250:0x064a, B:256:0x0681, B:239:0x0606, B:241:0x0616, B:223:0x0589, B:225:0x0593, B:227:0x0597, B:229:0x059d, B:235:0x05d5), top: B:326:0x0589 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0681 A[Catch: all -> 0x06c0, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x06c0, blocks: (B:248:0x0644, B:250:0x064a, B:256:0x0681, B:239:0x0606, B:241:0x0616, B:223:0x0589, B:225:0x0593, B:227:0x0597, B:229:0x059d, B:235:0x05d5), top: B:326:0x0589 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06ab A[Catch: all -> 0x06b4, TRY_LEAVE, TryCatch #4 {all -> 0x06b4, blocks: (B:260:0x06a3, B:262:0x06ab), top: B:319:0x06a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06e5 A[Catch: all -> 0x06f5, TryCatch #5 {all -> 0x06f5, blocks: (B:290:0x06de, B:292:0x06e5, B:294:0x06ec, B:296:0x06f0, B:298:0x06f4, B:301:0x06f8, B:302:0x06fd, B:303:0x06fe, B:304:0x0705, B:305:0x0706, B:306:0x070d, B:307:0x070e), top: B:321:0x06de }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x070e A[Catch: all -> 0x06f5, TRY_LEAVE, TryCatch #5 {all -> 0x06f5, blocks: (B:290:0x06de, B:292:0x06e5, B:294:0x06ec, B:296:0x06f0, B:298:0x06f4, B:301:0x06f8, B:302:0x06fd, B:303:0x06fe, B:304:0x0705, B:305:0x0706, B:306:0x070d, B:307:0x070e), top: B:321:0x06de }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ad A[PHI: r0 r2 r3 r7 r8 r17 r18 r19
      0x01ad: PHI (r0v57 yc2) = (r0v53 yc2), (r0v64 yc2) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r2v21 ??) = (r2v89 ??), (r2v90 ??) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r3v13 java.io.Closeable) = (r3v70 java.io.Closeable), (r3v16 java.io.Closeable) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r7v19 ??) = (r7v83 ??), (r7v84 ??) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r8v13 ads_mobile_sdk.t11) = (r8v9 ads_mobile_sdk.t11), (r8v15 ads_mobile_sdk.t11) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r17v5 java.lang.Object) = (r17v3 java.lang.Object), (r17v6 java.lang.Object) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r18v5 java.lang.String) = (r18v3 java.lang.String), (r18v6 java.lang.String) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r19v5 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String) binds: [B:94:0x02fb, B:56:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0255 A[Catch: all -> 0x0285, TRY_LEAVE, TryCatch #12 {all -> 0x0285, blocks: (B:75:0x0250, B:77:0x0255, B:82:0x0288, B:84:0x0290, B:87:0x02c0, B:168:0x0469, B:169:0x046c, B:73:0x024b), top: B:314:0x024b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0288 A[Catch: all -> 0x0285, TRY_ENTER, TryCatch #12 {all -> 0x0285, blocks: (B:75:0x0250, B:77:0x0255, B:82:0x0288, B:84:0x0290, B:87:0x02c0, B:168:0x0469, B:169:0x046c, B:73:0x024b), top: B:314:0x024b, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r0v117, types: [ads_mobile_sdk.p01] */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.lang.Object, vh2] */
    /* JADX WARN: Type inference failed for: r0v131 */
    /* JADX WARN: Type inference failed for: r0v132, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v163 */
    /* JADX WARN: Type inference failed for: r0v164 */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v50, types: [ads_mobile_sdk.p01] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.lang.Object, vh2] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v101 */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106 */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v12, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object, yc2] */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object, yc2] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v59, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v75, types: [java.lang.Object, yc2] */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v80, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v82, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v85, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v88, types: [java.lang.Object, yc2] */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v92, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v94, types: [yc2] */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, vh2] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.lang.Object, vh2] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v67, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28, types: [ads_mobile_sdk.r21] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v62, types: [ads_mobile_sdk.r21] */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v43, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v59, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r7v6, types: [ads_mobile_sdk.p23, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v26, types: [vh2] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50, types: [vh2] */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r21, ads_mobile_sdk.p01 r22, defpackage.vh2 r23, defpackage.ee0 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, ads_mobile_sdk.p01, vh2, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (a(r0, null, null, null, null, null, null, null, r11, r12, 127) == r15) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [yc2] */
    /* JADX WARN: Type inference failed for: r2v8, types: [yc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.t11 r16, java.lang.String r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof ads_mobile_sdk.q11
            if (r2 == 0) goto L18
            r2 = r1
            ads_mobile_sdk.q11 r2 = (ads_mobile_sdk.q11) r2
            int r3 = r2.f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f = r3
        L16:
            r12 = r2
            goto L1e
        L18:
            ads_mobile_sdk.q11 r2 = new ads_mobile_sdk.q11
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r12.d
            int r2 = r12.f
            r3 = 2
            r4 = 1
            r14 = 0
            lf0 r15 = defpackage.lf0.a
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L38
            java.lang.Object r0 = r12.a
            r2 = r0
            yc2 r2 = (defpackage.yc2) r2
            defpackage.wx4.L(r1)     // Catch: java.lang.Throwable -> L36
            goto L7e
        L36:
            r0 = move-exception
            goto L84
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            return r14
        L3e:
            yc2 r0 = r12.c
            java.lang.String r2 = r12.b
            java.lang.Object r4 = r12.a
            ads_mobile_sdk.t11 r4 = (ads_mobile_sdk.t11) r4
            defpackage.wx4.L(r1)
            r11 = r2
            r2 = r0
            r0 = r4
            goto L65
        L4d:
            defpackage.wx4.L(r1)
            yc2 r1 = r0.w
            r12.a = r0
            r2 = r17
            r12.b = r2
            r12.c = r1
            r12.f = r4
            java.lang.Object r4 = r1.b(r12)
            if (r4 != r15) goto L63
            goto L7d
        L63:
            r11 = r2
            r2 = r1
        L65:
            r12.a = r2     // Catch: java.lang.Throwable -> L36
            r12.b = r14     // Catch: java.lang.Throwable -> L36
            r12.c = r14     // Catch: java.lang.Throwable -> L36
            r12.f = r3     // Catch: java.lang.Throwable -> L36
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r13 = 127(0x7f, float:1.78E-43)
            r3 = r0
            java.lang.Object r0 = a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L36
            if (r0 != r15) goto L7e
        L7d:
            return r15
        L7e:
            y44 r0 = defpackage.y44.a     // Catch: java.lang.Throwable -> L36
            r2.c(r14)
            return r0
        L84:
            r2.c(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.b(ads_mobile_sdk.t11, java.lang.String, ee0):java.lang.Object");
    }

    public final void c() {
        if (this.y) {
            return;
        }
        ((yo2) this.f.get()).i = this;
        gm0 gm0Var = (gm0) this.g.get();
        gm0Var.getClass();
        gm0Var.m = this;
        this.y = true;
        y21 y21Var = this.x;
        if (y21Var == null) {
            defpackage.um1.w("storedInspectorSettings");
            throw null;
        }
        k01 k01VarR = y21Var.r();
        k01VarR.getClass();
        a(k01VarR);
        ev4 ev4VarA = this.m.a();
        if (ev4VarA instanceof op0) {
            this.A = (defpackage.fq1) ((op0) ev4VarA).b;
        }
    }

    public final boolean d() {
        y21 y21Var = this.x;
        if (y21Var == null) {
            defpackage.um1.w("storedInspectorSettings");
            throw null;
        }
        if (y21Var.t()) {
            return true;
        }
        y21 y21Var2 = this.x;
        if (y21Var2 == null) {
            defpackage.um1.w("storedInspectorSettings");
            throw null;
        }
        if (!y21Var2.s()) {
            return false;
        }
        cm0 cm0Var = this.i;
        cm0Var.getClass();
        return ((Boolean) cm0Var.a("gads:inspector:linked_device_enable_inspector", Boolean.TRUE, vl.b)).booleanValue();
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return b(this, ee0Var);
    }

    public final Object f(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.v01
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.v01 r0 = (ads_mobile_sdk.v01) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.v01 r0 = new ads_mobile_sdk.v01
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r5)
            goto L3a
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r5)
            r0.c = r2
            java.lang.String r5 = r4.b()
            lf0 r4 = defpackage.lf0.a
            if (r5 != r4) goto L3a
            return r4
        L3a:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "{}"
            boolean r4 = defpackage.um1.d(r5, r4)
            if (r4 == 0) goto L47
            java.lang.String r4 = ""
            return r4
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.g(ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098 A[Catch: all -> 0x005b, TRY_ENTER, TryCatch #1 {all -> 0x005b, blocks: (B:22:0x0057, B:34:0x008f, B:37:0x0098, B:39:0x00a0, B:50:0x00dd, B:51:0x00e0, B:52:0x00e1, B:53:0x00e4, B:31:0x0082), top: B:59:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:22:0x0057, B:34:0x008f, B:37:0x0098, B:39:0x00a0, B:50:0x00dd, B:51:0x00e0, B:52:0x00e1, B:53:0x00e4, B:31:0x0082), top: B:59:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [yc2] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [yc2] */
    /* JADX WARN: Type inference failed for: r2v9, types: [yc2] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.h(ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0241, code lost:
    
        r1 = r2;
        r2 = r3;
        r3 = r7;
        r7 = r9;
        r9 = r10;
        r10 = r11;
        r11 = r12;
        r12 = r13;
        r13 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0483 A[Catch: all -> 0x0078, TryCatch #6 {all -> 0x0078, blocks: (B:13:0x0062, B:123:0x04a4, B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:141:0x04f9, B:142:0x04fe, B:134:0x04d3, B:135:0x04d7, B:136:0x04d8, B:138:0x04eb, B:139:0x04f3, B:118:0x0470, B:120:0x0483, B:121:0x048b, B:21:0x00af, B:25:0x00ea, B:89:0x037e, B:81:0x032e, B:83:0x0336, B:85:0x0342, B:146:0x0534, B:147:0x0538, B:148:0x0539, B:149:0x053f), top: B:166:0x0029, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04a4 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #6 {all -> 0x0078, blocks: (B:13:0x0062, B:123:0x04a4, B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:141:0x04f9, B:142:0x04fe, B:134:0x04d3, B:135:0x04d7, B:136:0x04d8, B:138:0x04eb, B:139:0x04f3, B:118:0x0470, B:120:0x0483, B:121:0x048b, B:21:0x00af, B:25:0x00ea, B:89:0x037e, B:81:0x032e, B:83:0x0336, B:85:0x0342, B:146:0x0534, B:147:0x0538, B:148:0x0539, B:149:0x053f), top: B:166:0x0029, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04b4 A[Catch: all -> 0x0078, Exception -> 0x04d1, TryCatch #9 {Exception -> 0x04d1, blocks: (B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:134:0x04d3, B:135:0x04d7), top: B:169:0x04ab, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04d3 A[Catch: all -> 0x0078, Exception -> 0x04d1, TryCatch #9 {Exception -> 0x04d1, blocks: (B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:134:0x04d3, B:135:0x04d7), top: B:169:0x04ab, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0539 A[Catch: all -> 0x0078, TryCatch #6 {all -> 0x0078, blocks: (B:13:0x0062, B:123:0x04a4, B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:141:0x04f9, B:142:0x04fe, B:134:0x04d3, B:135:0x04d7, B:136:0x04d8, B:138:0x04eb, B:139:0x04f3, B:118:0x0470, B:120:0x0483, B:121:0x048b, B:21:0x00af, B:25:0x00ea, B:89:0x037e, B:81:0x032e, B:83:0x0336, B:85:0x0342, B:146:0x0534, B:147:0x0538, B:148:0x0539, B:149:0x053f), top: B:166:0x0029, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0336 A[Catch: all -> 0x0078, TryCatch #6 {all -> 0x0078, blocks: (B:13:0x0062, B:123:0x04a4, B:125:0x04ab, B:127:0x04b4, B:131:0x04c2, B:141:0x04f9, B:142:0x04fe, B:134:0x04d3, B:135:0x04d7, B:136:0x04d8, B:138:0x04eb, B:139:0x04f3, B:118:0x0470, B:120:0x0483, B:121:0x048b, B:21:0x00af, B:25:0x00ea, B:89:0x037e, B:81:0x032e, B:83:0x0336, B:85:0x0342, B:146:0x0534, B:147:0x0538, B:148:0x0539, B:149:0x053f), top: B:166:0x0029, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x028d -> B:69:0x0296). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02c1 -> B:75:0x02c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.ee0 r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.i(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ads_mobile_sdk.y01
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.y01 r0 = (ads_mobile_sdk.y01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.y01 r0 = new ads_mobile_sdk.y01
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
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
            yc2 r5 = r4.w
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            ads_mobile_sdk.y21 r4 = r4.x     // Catch: java.lang.Throwable -> L54
            if (r4 == 0) goto L4e
            r5.c(r3)
            return r4
        L4e:
            java.lang.String r4 = "storedInspectorSettings"
            defpackage.um1.w(r4)     // Catch: java.lang.Throwable -> L54
            throw r3     // Catch: java.lang.Throwable -> L54
        L54:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.j(ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:16:0x003a, B:21:0x004c, B:25:0x005c, B:38:0x00a6, B:40:0x00aa, B:41:0x00b1, B:43:0x00c3, B:45:0x00c9, B:34:0x0088), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c3 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:16:0x003a, B:21:0x004c, B:25:0x005c, B:38:0x00a6, B:40:0x00aa, B:41:0x00b1, B:43:0x00c3, B:45:0x00c9, B:34:0x0088), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4 A[Catch: all -> 0x012b, TryCatch #1 {all -> 0x012b, blocks: (B:58:0x0121, B:51:0x00f0, B:53:0x00f4, B:55:0x0101, B:61:0x0127, B:62:0x012a, B:47:0x00e6, B:65:0x012d, B:66:0x0131), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127 A[Catch: all -> 0x012b, TRY_ENTER, TryCatch #1 {all -> 0x012b, blocks: (B:58:0x0121, B:51:0x00f0, B:53:0x00f4, B:55:0x0101, B:61:0x0127, B:62:0x012a, B:47:0x00e6, B:65:0x012d, B:66:0x0131), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d A[Catch: all -> 0x012b, TryCatch #1 {all -> 0x012b, blocks: (B:58:0x0121, B:51:0x00f0, B:53:0x00f4, B:55:0x0101, B:61:0x0127, B:62:0x012a, B:47:0x00e6, B:65:0x012d, B:66:0x0131), top: B:69:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20, types: [ads_mobile_sdk.t11, java.lang.Throwable, yc2] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r2v10, types: [yc2] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, yc2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
    	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:508)
    	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.k(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:35:0x0087, B:37:0x008d), top: B:49:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.a11
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.a11 r0 = (ads_mobile_sdk.a11) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.a11 r0 = new ads_mobile_sdk.a11
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            y44 r2 = defpackage.y44.a
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L48
            if (r1 == r5) goto L42
            if (r1 == r4) goto L3a
            if (r1 != r3) goto L34
            yc2 r8 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
            defpackage.wx4.L(r9)
            goto L87
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r6
        L3a:
            yc2 r8 = r0.b
            ads_mobile_sdk.t11 r1 = r0.a
            defpackage.wx4.L(r9)
            goto L6f
        L42:
            ads_mobile_sdk.t11 r8 = r0.a
            defpackage.wx4.L(r9)
            goto L56
        L48:
            defpackage.wx4.L(r9)
            r0.a = r8
            r0.e = r5
            java.lang.Object r9 = r8.k(r0)
            if (r9 != r7) goto L56
            goto L85
        L56:
            ads_mobile_sdk.cm0 r9 = r8.i
            boolean r9 = r9.M()
            if (r9 == 0) goto La0
            yc2 r9 = r8.w
            r0.a = r8
            r0.b = r9
            r0.e = r4
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r7) goto L6d
            goto L85
        L6d:
            r1 = r8
            r8 = r9
        L6f:
            boolean r9 = r1.y     // Catch: java.lang.Throwable -> L9b
            r8.c(r6)
            if (r9 == 0) goto L77
            goto La0
        L77:
            yc2 r8 = r1.w
            r0.a = r1
            r0.b = r8
            r0.e = r3
            java.lang.Object r9 = r8.b(r0)
            if (r9 != r7) goto L86
        L85:
            return r7
        L86:
            r0 = r1
        L87:
            boolean r9 = r0.d()     // Catch: java.lang.Throwable -> L91
            if (r9 == 0) goto L93
            r0.c()     // Catch: java.lang.Throwable -> L91
            goto L93
        L91:
            r9 = move-exception
            goto L97
        L93:
            r8.c(r6)
            return r2
        L97:
            r8.c(r6)
            throw r9
        L9b:
            r9 = move-exception
            r8.c(r6)
            throw r9
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.l(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.ee0 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.b11
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.b11 r0 = (ads_mobile_sdk.b11) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.b11 r0 = new ads_mobile_sdk.b11
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.c
            int r1 = r0.e
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r7 = r0.a
            yc2 r7 = (defpackage.yc2) r7
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2f
            goto L6d
        L2f:
            r8 = move-exception
            goto L7b
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r4
        L37:
            yc2 r7 = r0.b
            java.lang.Object r1 = r0.a
            ads_mobile_sdk.t11 r1 = (ads_mobile_sdk.t11) r1
            defpackage.wx4.L(r8)
            r8 = r7
            r7 = r1
            goto L55
        L43:
            defpackage.wx4.L(r8)
            yc2 r8 = r7.G
            r0.a = r7
            r0.b = r8
            r0.e = r3
            java.lang.Object r1 = r8.b(r0)
            if (r1 != r5) goto L55
            goto L6b
        L55:
            java.lang.ref.WeakReference r7 = r7.H     // Catch: java.lang.Throwable -> L70
            java.lang.Object r7 = r7.get()     // Catch: java.lang.Throwable -> L70
            ads_mobile_sdk.p21 r7 = (ads_mobile_sdk.p21) r7     // Catch: java.lang.Throwable -> L70
            if (r7 == 0) goto L75
            r0.a = r8     // Catch: java.lang.Throwable -> L70
            r0.b = r4     // Catch: java.lang.Throwable -> L70
            r0.e = r2     // Catch: java.lang.Throwable -> L70
            java.lang.Object r7 = r7.d(r0)     // Catch: java.lang.Throwable -> L70
            if (r7 != r5) goto L6c
        L6b:
            return r5
        L6c:
            r7 = r8
        L6d:
            y44 r8 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2f
            goto L77
        L70:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            goto L7b
        L75:
            r7 = r8
            r8 = r4
        L77:
            r7.c(r4)
            return r8
        L7b:
            r7.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.m(ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.t11 r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.j11
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.j11 r0 = (ads_mobile_sdk.j11) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.j11 r0 = new ads_mobile_sdk.j11
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            ads_mobile_sdk.t11 r4 = r0.a
            defpackage.wx4.L(r5)
            goto L3e
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L2e:
            defpackage.wx4.L(r5)
            r0.a = r4
            r0.d = r3
            java.lang.Object r5 = r4.l(r0)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L3e
            return r0
        L3e:
            kf0 r5 = r4.d
            ads_mobile_sdk.k11 r0 = new ads_mobile_sdk.k11
            r0.<init>(r4, r2)
            r5.getClass()
            ads_mobile_sdk.q33 r4 = new ads_mobile_sdk.q33
            r4.<init>(r0, r2)
            r0 = 2
            zv0 r1 = defpackage.zv0.a
            defpackage.mk5.T(r5, r1, r4, r0)
            ads_mobile_sdk.op0 r4 = new ads_mobile_sdk.op0
            y44 r5 = defpackage.y44.a
            r4.<init>(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.b(ads_mobile_sdk.t11, ee0):java.lang.Object");
    }

    public final String b() {
        if (!d()) {
            return "{}";
        }
        y21 y21Var = this.x;
        if (y21Var != null) {
            if (y21Var.v() > 0) {
                y21 y21Var2 = this.x;
                if (y21Var2 == null) {
                    defpackage.um1.w("storedInspectorSettings");
                    throw null;
                }
                long jV = y21Var2.v();
                this.j.getClass();
                if (jV < System.currentTimeMillis() / 1000) {
                    mk5.T(this.d, null, new u01(this, null), 3);
                    return "{}";
                }
            }
            y21 y21Var3 = this.x;
            if (y21Var3 == null) {
                defpackage.um1.w("storedInspectorSettings");
                throw null;
            }
            String strU = y21Var3.u();
            strU.getClass();
            return strU;
        }
        defpackage.um1.w("storedInspectorSettings");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, java.lang.String r7, defpackage.fq1 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.r01
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.r01 r0 = (ads_mobile_sdk.r01) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ads_mobile_sdk.r01 r0 = new ads_mobile_sdk.r01
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.h
            int r1 = r0.j
            r2 = 1
            if (r1 == 0) goto L41
            if (r1 != r2) goto L3a
            android.net.Uri$Builder r5 = r0.g
            java.lang.String r6 = r0.f
            android.net.Uri$Builder r7 = r0.e
            android.net.Uri$Builder r8 = r0.d
            fq1 r1 = r0.c
            java.lang.String r2 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
            defpackage.wx4.L(r9)
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r8
            r8 = r1
            r1 = r9
            r9 = r4
            goto L6b
        L3a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L41:
            defpackage.wx4.L(r9)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            android.net.Uri$Builder r6 = r6.buildUpon()
            r0.a = r5
            r0.b = r7
            r0.c = r8
            r0.d = r6
            r0.e = r6
            java.lang.String r9 = "linkedDeviceId"
            r0.f = r9
            r0.g = r6
            r0.j = r2
            java.lang.Object r0 = r5.j(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L67
            return r1
        L67:
            r2 = r7
            r1 = r0
            r7 = r6
            r0 = r7
        L6b:
            ads_mobile_sdk.y21 r1 = (ads_mobile_sdk.y21) r1
            java.lang.String r1 = r1.q()
            r6.appendQueryParameter(r9, r1)
            java.lang.String r6 = "adSlotPath"
            r7.appendQueryParameter(r6, r2)
            java.lang.String r5 = r5.e
            java.lang.String r6 = "afmaVersion"
            r7.appendQueryParameter(r6, r5)
            if (r8 == 0) goto L8b
            java.lang.String r5 = r8.toString()
            java.lang.String r6 = "debugData"
            r7.appendQueryParameter(r6, r5)
        L8b:
            android.net.Uri r5 = r0.build()
            r5.getClass()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(java.lang.String, java.lang.String, fq1, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x03d5, code lost:
    
        if (a((ads_mobile_sdk.t11) r5, (java.lang.String) r4, r9) != r15) goto L168;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0283 A[Catch: all -> 0x0293, TryCatch #8 {all -> 0x0293, blocks: (B:102:0x027c, B:104:0x0283, B:106:0x028a, B:108:0x028e, B:110:0x0292, B:113:0x0296, B:114:0x029b, B:115:0x029c, B:116:0x02a3, B:117:0x02a4, B:118:0x02ab, B:119:0x02ac), top: B:214:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ac A[Catch: all -> 0x0293, TRY_LEAVE, TryCatch #8 {all -> 0x0293, blocks: (B:102:0x027c, B:104:0x0283, B:106:0x028a, B:108:0x028e, B:110:0x0292, B:113:0x0296, B:114:0x029b, B:115:0x029c, B:116:0x02a3, B:117:0x02a4, B:118:0x02ab, B:119:0x02ac), top: B:214:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x034a A[Catch: all -> 0x0356, TRY_LEAVE, TryCatch #13 {all -> 0x0356, blocks: (B:133:0x0344, B:135:0x034a, B:141:0x035b, B:158:0x039e, B:171:0x03e0, B:142:0x0364, B:144:0x0368, B:149:0x0373, B:152:0x037d, B:155:0x0390), top: B:222:0x0344, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0404 A[Catch: all -> 0x0414, TryCatch #10 {all -> 0x0414, blocks: (B:179:0x03fd, B:181:0x0404, B:183:0x040b, B:185:0x040f, B:187:0x0413, B:190:0x0417, B:191:0x041c, B:192:0x041d, B:193:0x0424, B:194:0x0425, B:195:0x042c, B:196:0x042d), top: B:217:0x03fd }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x042d A[Catch: all -> 0x0414, TRY_LEAVE, TryCatch #10 {all -> 0x0414, blocks: (B:179:0x03fd, B:181:0x0404, B:183:0x040b, B:185:0x040f, B:187:0x0413, B:190:0x0417, B:191:0x041c, B:192:0x041d, B:193:0x0424, B:194:0x0425, B:195:0x042c, B:196:0x042d), top: B:217:0x03fd }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c5 A[Catch: all -> 0x01d0, TRY_LEAVE, TryCatch #5 {all -> 0x01d0, blocks: (B:91:0x0257, B:88:0x023f, B:56:0x01bf, B:58:0x01c5, B:63:0x01d4, B:81:0x021c, B:94:0x025f, B:64:0x01dd, B:66:0x01e1, B:71:0x01ec, B:74:0x01f6, B:78:0x020b), top: B:211:0x01bf, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4 A[Catch: all -> 0x01d0, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01d0, blocks: (B:91:0x0257, B:88:0x023f, B:56:0x01bf, B:58:0x01c5, B:63:0x01d4, B:81:0x021c, B:94:0x025f, B:64:0x01dd, B:66:0x01e1, B:71:0x01ec, B:74:0x01f6, B:78:0x020b), top: B:211:0x01bf, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0255  */
    /* JADX WARN: Type inference failed for: r0v0, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v37, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v6, types: [ads_mobile_sdk.p23, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [fq1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33, types: [ads_mobile_sdk.p23, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v52, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v54, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v22, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v45, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.gson.a] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v25, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v37, types: [com.google.gson.a] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v44, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [ads_mobile_sdk.t11, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.fq1 r20, java.lang.String r21, defpackage.ee0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(fq1, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r4, defpackage.ee0 r5) {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.t01
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.t01 r0 = (ads_mobile_sdk.t01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ads_mobile_sdk.t01 r0 = new ads_mobile_sdk.t01
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.c
            int r1 = r0.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            yc2 r4 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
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
            yc2 r5 = r4.w
            r0.a = r4
            r0.b = r5
            r0.e = r2
            java.lang.Object r0 = r5.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L46
            return r1
        L46:
            boolean r4 = r4.d()     // Catch: java.lang.Throwable -> L52
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L52
            r5.c(r3)
            return r4
        L52:
            r4 = move-exception
            r5.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r7, ads_mobile_sdk.d01 r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.q01
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.q01 r0 = (ads_mobile_sdk.q01) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.q01 r0 = new ads_mobile_sdk.q01
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.e
            int r1 = r0.g
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L36
            if (r1 != r2) goto L30
            yc2 r6 = r0.d
            ads_mobile_sdk.d01 r8 = r0.c
            java.lang.String r7 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
            defpackage.wx4.L(r9)
            r9 = r6
            r6 = r0
            goto L4e
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L36:
            defpackage.wx4.L(r9)
            yc2 r9 = r6.C
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.d = r9
            r0.g = r2
            java.lang.Object r0 = r9.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4e
            return r1
        L4e:
            java.util.LinkedHashMap r0 = r6.E     // Catch: java.lang.Throwable -> L7a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L7a
            ads_mobile_sdk.cm0 r1 = r6.i     // Catch: java.lang.Throwable -> L7a
            r1.getClass()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = "gads:inspector:max_ad_life_cycles"
            r4 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L7a
            ads_mobile_sdk.kl r5 = ads_mobile_sdk.vl.f     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = r1.a(r2, r4, r5)     // Catch: java.lang.Throwable -> L7a
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L7a
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L7a
            y44 r2 = defpackage.y44.a
            if (r0 < r1) goto L7c
            java.lang.String r6 = "Maximum number of stored ad requests reached. Dropping the current request."
            ads_mobile_sdk.fp0.c(r6, r3)     // Catch: java.lang.Throwable -> L7a
            r9.c(r3)
            return r2
        L7a:
            r6 = move-exception
            goto L9e
        L7c:
            java.util.LinkedHashMap r0 = r6.F     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L7a
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L7a
            if (r0 != 0) goto L90
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7a
            r0.<init>()     // Catch: java.lang.Throwable -> L7a
            java.util.LinkedHashMap r1 = r6.F     // Catch: java.lang.Throwable -> L7a
            r1.put(r7, r0)     // Catch: java.lang.Throwable -> L7a
        L90:
            r0.add(r8)     // Catch: java.lang.Throwable -> L7a
            java.util.LinkedHashMap r6 = r6.E     // Catch: java.lang.Throwable -> L7a
            java.lang.String r7 = r8.d     // Catch: java.lang.Throwable -> L7a
            r6.put(r7, r8)     // Catch: java.lang.Throwable -> L7a
            r9.c(r3)
            return r2
        L9e:
            r9.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(java.lang.String, ads_mobile_sdk.d01, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (a(r0, null, null, null, null, null, null, r10, null, r12, 191) == r15) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [yc2] */
    /* JADX WARN: Type inference failed for: r2v8, types: [yc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r16, java.lang.String r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof ads_mobile_sdk.l11
            if (r2 == 0) goto L18
            r2 = r1
            ads_mobile_sdk.l11 r2 = (ads_mobile_sdk.l11) r2
            int r3 = r2.f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f = r3
        L16:
            r12 = r2
            goto L1e
        L18:
            ads_mobile_sdk.l11 r2 = new ads_mobile_sdk.l11
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r12.d
            int r2 = r12.f
            r3 = 2
            r4 = 1
            r14 = 0
            lf0 r15 = defpackage.lf0.a
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L38
            java.lang.Object r0 = r12.a
            r2 = r0
            yc2 r2 = (defpackage.yc2) r2
            defpackage.wx4.L(r1)     // Catch: java.lang.Throwable -> L36
            goto L7e
        L36:
            r0 = move-exception
            goto L84
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r0)
            return r14
        L3e:
            yc2 r0 = r12.c
            java.lang.String r2 = r12.b
            java.lang.Object r4 = r12.a
            ads_mobile_sdk.t11 r4 = (ads_mobile_sdk.t11) r4
            defpackage.wx4.L(r1)
            r10 = r2
            r2 = r0
            r0 = r4
            goto L65
        L4d:
            defpackage.wx4.L(r1)
            yc2 r1 = r0.w
            r12.a = r0
            r2 = r17
            r12.b = r2
            r12.c = r1
            r12.f = r4
            java.lang.Object r4 = r1.b(r12)
            if (r4 != r15) goto L63
            goto L7d
        L63:
            r10 = r2
            r2 = r1
        L65:
            r12.a = r2     // Catch: java.lang.Throwable -> L36
            r12.b = r14     // Catch: java.lang.Throwable -> L36
            r12.c = r14     // Catch: java.lang.Throwable -> L36
            r12.f = r3     // Catch: java.lang.Throwable -> L36
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r13 = 191(0xbf, float:2.68E-43)
            r3 = r0
            java.lang.Object r0 = a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L36
            if (r0 != r15) goto L7e
        L7d:
            return r15
        L7e:
            y44 r0 = defpackage.y44.a     // Catch: java.lang.Throwable -> L36
            r2.c(r14)
            return r0
        L84:
            r2.c(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, yc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r16, ads_mobile_sdk.k01 r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, ads_mobile_sdk.k01, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:29:0x008a, B:32:0x0090, B:34:0x0095, B:37:0x009b, B:39:0x00a1, B:41:0x00a5, B:51:0x00d7, B:42:0x00b0, B:43:0x00b3, B:44:0x00b4, B:45:0x00b7, B:46:0x00b8, B:48:0x00be), top: B:61:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r4, defpackage.fq1 r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ads_mobile_sdk.o11
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.o11 r0 = (ads_mobile_sdk.o11) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.o11 r0 = new ads_mobile_sdk.o11
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            yc2 r4 = r0.c
            fq1 r5 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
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
            yc2 r6 = r4.w
            r0.a = r4
            r0.b = r5
            r0.c = r6
            r0.f = r2
            java.lang.Object r0 = r6.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r4.z = r5     // Catch: java.lang.Throwable -> L52
            y44 r4 = defpackage.y44.a     // Catch: java.lang.Throwable -> L52
            r6.c(r3)
            return r4
        L52:
            r4 = move-exception
            r6.c(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, fq1, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae A[Catch: all -> 0x00cb, TryCatch #1 {all -> 0x00cb, blocks: (B:27:0x0072, B:30:0x0078, B:31:0x007b, B:34:0x0081, B:39:0x008d, B:41:0x0091, B:43:0x0097, B:45:0x009b, B:55:0x00cd, B:46:0x00a6, B:47:0x00a9, B:48:0x00aa, B:49:0x00ad, B:50:0x00ae, B:52:0x00b4, B:62:0x00f0, B:63:0x00f3), top: B:68:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r16, boolean r17, defpackage.ee0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.r11
            if (r0 == 0) goto L13
            r0 = r10
            ads_mobile_sdk.r11 r0 = (ads_mobile_sdk.r11) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ads_mobile_sdk.r11 r0 = new ads_mobile_sdk.r11
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            int r9 = r0.c
            yc2 r8 = r0.b
            ads_mobile_sdk.t11 r0 = r0.a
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
            yc2 r10 = r8.C
            r0.a = r8
            r0.b = r10
            r0.c = r9
            r0.f = r2
            java.lang.Object r0 = r10.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L4a
            return r1
        L4a:
            long r0 = r8.D     // Catch: java.lang.Throwable -> L72
            long r4 = (long) r9     // Catch: java.lang.Throwable -> L72
            long r0 = r0 + r4
            ads_mobile_sdk.cm0 r9 = r8.i     // Catch: java.lang.Throwable -> L72
            r9.getClass()     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = "gads:inspector:max_ad_response_logs_bytes"
            r6 = 20971520(0x1400000, double:1.03613076E-316)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L72
            ads_mobile_sdk.ol r7 = ads_mobile_sdk.vl.d     // Catch: java.lang.Throwable -> L72
            java.lang.Object r9 = r9.a(r2, r6, r7)     // Catch: java.lang.Throwable -> L72
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L72
            long r6 = r9.longValue()     // Catch: java.lang.Throwable -> L72
            int r9 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r9 < 0) goto L74
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L72
            r10.c(r3)
            return r8
        L72:
            r8 = move-exception
            goto L7f
        L74:
            long r0 = r8.D     // Catch: java.lang.Throwable -> L72
            long r0 = r0 + r4
            r8.D = r0     // Catch: java.lang.Throwable -> L72
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L72
            r10.c(r3)
            return r8
        L7f:
            r10.c(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(int, ee0):java.lang.Object");
    }

    public final void a(k01 k01Var) {
        int iOrdinal = k01Var.ordinal();
        if (iOrdinal == 1) {
            ((yo2) this.f.get()).b();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            ((gm0) this.g.get()).b();
        }
    }

    public static Object a(t11 t11Var, Boolean bool, Boolean bool2, k01 k01Var, String str, Long l, String str2, String str3, String str4, defpackage.ee0 ee0Var, int i) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        if ((i & 4) != 0) {
            k01Var = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            l = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0) {
            str4 = null;
        }
        t11Var.getClass();
        return a(t11Var, bool, bool2, k01Var, str, l, str2, str3, str4, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.t11 r6, java.lang.Boolean r7, java.lang.Boolean r8, ads_mobile_sdk.k01 r9, java.lang.String r10, java.lang.Long r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.t11.a(ads_mobile_sdk.t11, java.lang.Boolean, java.lang.Boolean, ads_mobile_sdk.k01, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, ee0):java.lang.Object");
    }
}
