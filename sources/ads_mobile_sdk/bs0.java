package ads_mobile_sdk;

import android.content.Context;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import defpackage.bd4;
import defpackage.dx4;
import defpackage.ed4;
import defpackage.mk5;
import defpackage.ol4;
import defpackage.oo4;
import defpackage.qs3;
import defpackage.s82;
import defpackage.sp3;
import defpackage.tu4;
import defpackage.vw4;
import defpackage.y25;
import defpackage.y44;
import defpackage.ye0;
import defpackage.z15;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bs0 extends WebView {
    public final ye0 a;
    public final defpackage.kf0 b;
    public final defpackage.kf0 c;
    public final n40 d;
    public final tu4 e;
    public final g6 f;
    public final vw4 g;
    public final mu0 h;
    public final cm0 i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public dx4 m;
    public volatile z15 n;
    public volatile qa3 o;
    public zs0 p;
    public dc3 q;
    public int r;
    public ol4 s;
    public final u13 t;
    public u13 u;
    public final DisplayMetrics v;
    public oo4 w;
    public ks0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs0(ye0 ye0Var, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, n40 n40Var, tu4 tu4Var, g6 g6Var, Context context, String str, dc3 dc3Var, vw4 vw4Var, mu0 mu0Var, cm0 cm0Var) throws Throwable {
        super(context);
        ye0Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        tu4Var.getClass();
        g6Var.getClass();
        context.getClass();
        str.getClass();
        dc3Var.getClass();
        vw4Var.getClass();
        mu0Var.getClass();
        cm0Var.getClass();
        this.a = ye0Var;
        this.b = kf0Var;
        this.c = kf0Var2;
        this.d = n40Var;
        this.e = tu4Var;
        this.f = g6Var;
        this.g = vw4Var;
        this.h = mu0Var;
        this.i = cm0Var;
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.q = dc3Var;
        this.r = -1;
        this.t = (u13) mk5.d0(defpackage.zv0.a, new as0(this, null));
        this.v = defpackage.qg0.d(context);
        mk5.d0(defpackage.zv0.a, new gr0(this, null));
        WebSettings settings = getSettings();
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setMixedContentMode(2);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);
        settings.setSupportMultipleWindows(true);
        settings.setSupportZoom(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString(str);
        if (cm0Var.o()) {
            clearCache(true);
        }
        setWillNotDraw(false);
        setLayerType(0, null);
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        setBackgroundColor(0);
        if (cm0Var.v()) {
            setSoundEffectsEnabled(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0157, code lost:
    
        if (defpackage.mk5.p0(r4, r5, r7) == r15) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c8, code lost:
    
        if (defpackage.mk5.p0(r4, r5, r7) == r15) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e A[Catch: Exception -> 0x015d, all -> 0x015f, PHI: r0 r1 r2 r3
      0x013e: PHI (r0v33 java.lang.Object) = (r0v25 java.lang.Object), (r0v1 java.lang.Object) binds: [B:60:0x013a, B:27:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r1v20 ads_mobile_sdk.bs0) = (r1v10 ads_mobile_sdk.bs0), (r1v32 ads_mobile_sdk.bs0) binds: [B:60:0x013a, B:27:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r2v21 java.io.Closeable) = (r2v16 java.io.Closeable), (r2v29 java.io.Closeable) binds: [B:60:0x013a, B:27:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x013e: PHI (r3v14 java.io.Closeable) = (r3v9 java.io.Closeable), (r3v21 java.io.Closeable) binds: [B:60:0x013a, B:27:0x0075] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {Exception -> 0x015d, blocks: (B:62:0x013e, B:59:0x012c), top: B:131:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144 A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #6 {all -> 0x01cb, blocks: (B:19:0x0047, B:103:0x01d0, B:23:0x0061, B:90:0x019f, B:92:0x01a3, B:63:0x0140, B:65:0x0144, B:95:0x01ae, B:97:0x01b2, B:84:0x0181, B:86:0x0185), top: B:130:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0185 A[Catch: all -> 0x01cb, TryCatch #6 {all -> 0x01cb, blocks: (B:19:0x0047, B:103:0x01d0, B:23:0x0061, B:90:0x019f, B:92:0x01a3, B:63:0x0140, B:65:0x0144, B:95:0x01ae, B:97:0x01b2, B:84:0x0181, B:86:0x0185), top: B:130:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a3 A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #6 {all -> 0x01cb, blocks: (B:19:0x0047, B:103:0x01d0, B:23:0x0061, B:90:0x019f, B:92:0x01a3, B:63:0x0140, B:65:0x0144, B:95:0x01ae, B:97:0x01b2, B:84:0x0181, B:86:0x0185), top: B:130:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b2 A[Catch: all -> 0x01cb, TryCatch #6 {all -> 0x01cb, blocks: (B:19:0x0047, B:103:0x01d0, B:23:0x0061, B:90:0x019f, B:92:0x01a3, B:63:0x0140, B:65:0x0144, B:95:0x01ae, B:97:0x01b2, B:84:0x0181, B:86:0x0185), top: B:130:0x002b }] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, defpackage.ee0 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, ee0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b1, code lost:
    
        if (defpackage.mk5.p0(r5, r6, r2) == r11) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0139, code lost:
    
        if (r1 == r11) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0182, code lost:
    
        if (r0 == r11) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0126 A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #13 {all -> 0x013d, blocks: (B:59:0x0122, B:61:0x0126, B:97:0x0198, B:99:0x019c, B:85:0x0169, B:87:0x016d), top: B:129:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016d A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #13 {all -> 0x013d, blocks: (B:59:0x0122, B:61:0x0126, B:97:0x0198, B:99:0x019c, B:85:0x0169, B:87:0x016d), top: B:129:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #5 {all -> 0x004a, blocks: (B:18:0x0045, B:103:0x01b7, B:24:0x0062, B:92:0x0189, B:94:0x018e), top: B:129:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019c A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #13 {all -> 0x013d, blocks: (B:59:0x0122, B:61:0x0126, B:97:0x0198, B:99:0x019c, B:85:0x0169, B:87:0x016d), top: B:129:0x0029 }] */
    /* JADX WARN: Type inference failed for: r0v18, types: [ads_mobile_sdk.rp0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [ym0] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r1v0, types: [ads_mobile_sdk.bs0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [ads_mobile_sdk.bs0] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14, types: [ads_mobile_sdk.bs0] */
    /* JADX WARN: Type inference failed for: r1v17, types: [ads_mobile_sdk.bs0] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ads_mobile_sdk.ur0, ee0, ge0] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ads_mobile_sdk.ur0, ee0] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v4, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [ads_mobile_sdk.p23, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    public final java.lang.Object b(java.lang.String r18, defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.b(java.lang.String, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ads_mobile_sdk.zr0
            if (r0 == 0) goto L14
            r0 = r10
            ads_mobile_sdk.zr0 r0 = (ads_mobile_sdk.zr0) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ads_mobile_sdk.zr0 r0 = new ads_mobile_sdk.zr0
            r0.<init>(r8, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.a
            int r0 = r6.c
            r1 = 0
            y44 r7 = defpackage.y44.a
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto L2a
            defpackage.wx4.L(r10)
            goto L5f
        L2a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r1
        L30:
            defpackage.wx4.L(r10)
            ads_mobile_sdk.u13 r10 = r8.t
            if (r10 == 0) goto L60
            ads_mobile_sdk.n40 r8 = r8.d
            if (r8 == 0) goto L60
            r6.c = r2
            java.lang.String r3 = r10.a
            int r10 = defpackage.es0.d
            mr4 r10 = r8.c
            r10.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            gs0 r10 = defpackage.gs0.MILLISECONDS
            long r4 = defpackage.as4.H(r0, r10)
            r1 = r8
            r2 = r9
            java.lang.Object r8 = r1.a(r2, r3, r4, r6)
            lf0 r9 = defpackage.lf0.a
            if (r8 != r9) goto L5b
            goto L5c
        L5b:
            r8 = r7
        L5c:
            if (r8 != r9) goto L5f
            return r9
        L5f:
            return r7
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.c(java.lang.String, ee0):java.lang.Object");
    }

    public final zs0 d() {
        zs0 zs0Var;
        synchronized (this) {
            zs0Var = this.p;
        }
        return zs0Var;
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.j.set(true);
        n40 n40Var = this.d;
        if (n40Var != null) {
            defpackage.kf0 kf0Var = n40Var.a;
            i40 i40Var = new i40(n40Var, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(i40Var, null), 2);
        }
        super.destroy();
    }

    public final dc3 e() {
        dc3 dc3Var;
        synchronized (this) {
            dc3Var = this.q;
        }
        return dc3Var;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cc3 cc3Var;
        if (this.j.get()) {
            setMeasuredDimension(0, 0);
            return;
        }
        dc3 dc3VarE = e();
        if (isInEditMode() || dc3VarE.a() || this.l.get() || (cc3Var = dc3VarE.a) == cc3.FULLSCREEN) {
            super.onMeasure(i, i2);
            return;
        }
        if (cc3Var == cc3.VIDEO_RECT) {
            zs0 zs0VarD = d();
            float fA = zs0VarD != null ? zs0VarD.a() : 0.0f;
            if (fA <= 0.0f) {
                super.onMeasure(i, i2);
                return;
            }
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int i3 = (int) (size2 * fA);
            int i4 = (int) (size / fA);
            if (size2 == 0 && i4 != 0) {
                i3 = size;
                size2 = i4;
            } else if (size != 0 || i3 == 0) {
                i3 = size;
                size = i3;
                i4 = size2;
                size2 = i4;
            } else {
                i4 = size2;
                size = i3;
            }
            setMeasuredDimension(Math.min(size, i3), Math.min(size2, i4));
            return;
        }
        if (dc3VarE.d) {
            r33.a(this.c, new vr0(this, null));
            int iA = a();
            setMeasuredDimension(View.MeasureSpec.getSize(i), iA == -1 ? View.MeasureSpec.getSize(i2) : (int) (iA * this.v.density));
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size3 : Integer.MAX_VALUE;
        int i6 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size4 : Integer.MAX_VALUE;
        int i7 = dc3VarE.b;
        if (i7 > i5 || dc3VarE.c > i6) {
            float f = this.v.density;
            int i8 = (int) (size3 / f);
            int i9 = (int) (size4 / f);
            StringBuilder sbV = s82.v((int) (i7 / f), (int) (dc3VarE.c / f), "Not enough space to show the full ad. Need ", "x", " dp, but only have ");
            sbV.append(i8);
            sbV.append("x");
            sbV.append(i9);
            sbV.append(" dp.");
            String string = sbV.toString();
            fp0.c(string, null);
            if (!this.k.getAndSet(true)) {
                r33.a(this.c, new wr0(this, string, null));
            }
        }
        if (getVisibility() != 8) {
            setVisibility(0);
        }
        setMeasuredDimension(dc3VarE.b, dc3VarE.c);
    }

    @Override // android.webkit.WebView
    public final void onPause() {
        super.onPause();
        this.g.getClass();
        try {
            if (y25.u("MUTE_AUDIO")) {
                WeakHashMap weakHashMap = bd4.a;
                if (!ed4.g.b()) {
                    throw ed4.a();
                }
                bd4.b(this).a.setAudioMuted(true);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        super.onResume();
        this.g.getClass();
        try {
            if (y25.u("MUTE_AUDIO")) {
                WeakHashMap weakHashMap = bd4.a;
                if (!ed4.g.b()) {
                    throw ed4.a();
                }
                bd4.b(this).a.setAudioMuted(false);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y44 y44Var;
        motionEvent.getClass();
        ol4 ol4Var = this.s;
        if (ol4Var != null) {
            bo1.a((xn1) ((qs3) ol4Var).b, motionEvent);
            y44Var = y44.a;
        } else {
            y44Var = null;
        }
        if (y44Var == null) {
            g6 g6Var = this.f;
            g6Var.getClass();
            g6Var.b().a(motionEvent);
            qa3 qa3Var = this.o;
            if (qa3Var != null) {
                qa3Var.a = motionEvent;
            }
        }
        if (this.j.get()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final oo4 c() {
        oo4 oo4Var = this.w;
        if (oo4Var != null) {
            return oo4Var;
        }
        defpackage.um1.w("jsContext");
        throw null;
    }

    public final ks0 b() {
        ks0 ks0Var = this.x;
        if (ks0Var != null) {
            return ks0Var;
        }
        defpackage.um1.w("gmaWebViewClient");
        throw null;
    }

    public final Object b(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        Object objA = a(str + "(" + fq1Var + ");", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r5, java.lang.String r6, java.util.UUID r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.kr0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.kr0 r0 = (ads_mobile_sdk.kr0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.kr0 r0 = new ads_mobile_sdk.kr0
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            java.lang.String r5 = r0.a
            defpackage.wx4.L(r8)
            goto L3e
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r8)
            r0.a = r5
            r0.d = r2
            java.lang.Object r8 = r4.a(r5, r6, r7, r0)
            lf0 r4 = defpackage.lf0.a
            if (r8 != r4) goto L3e
            return r4
        L3e:
            ev4 r8 = (defpackage.ev4) r8
            boolean r4 = r8 instanceof ads_mobile_sdk.ip0
            if (r4 == 0) goto L47
            ads_mobile_sdk.ip0 r8 = (ads_mobile_sdk.ip0) r8
            return r8
        L47:
            r8.getClass()
            ads_mobile_sdk.op0 r8 = (ads_mobile_sdk.op0) r8
            java.lang.Object r4 = r8.a()
            fq1 r4 = (defpackage.fq1) r4
            if (r4 != 0) goto L60
            ads_mobile_sdk.mp0 r4 = new ads_mobile_sdk.mp0
            java.lang.String r6 = "Null response from "
            java.lang.String r5 = defpackage.s82.p(r6, r5)
            r4.<init>(r5)
            return r4
        L60:
            ads_mobile_sdk.op0 r5 = new ads_mobile_sdk.op0
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.b(java.lang.String, java.lang.String, java.util.UUID, ee0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.lr0
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.lr0 r0 = (ads_mobile_sdk.lr0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.lr0 r0 = new ads_mobile_sdk.lr0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            r2 = 0
            y44 r3 = defpackage.y44.a
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            ads_mobile_sdk.bs0 r5 = r0.a
            defpackage.wx4.L(r6)     // Catch: java.lang.Throwable -> L2a
            goto L5b
        L2a:
            r6 = move-exception
            goto L52
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L32:
            defpackage.wx4.L(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r5.j
            boolean r6 = r6.getAndSet(r4)
            if (r6 == 0) goto L3e
            return r3
        L3e:
            ye0 r6 = r5.a     // Catch: java.lang.Throwable -> L2a
            ads_mobile_sdk.mr0 r1 = new ads_mobile_sdk.mr0     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r5, r2)     // Catch: java.lang.Throwable -> L2a
            r0.a = r5     // Catch: java.lang.Throwable -> L2a
            r0.d = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r5 = defpackage.mk5.p0(r6, r1, r0)     // Catch: java.lang.Throwable -> L2a
            lf0 r6 = defpackage.lf0.a
            if (r5 != r6) goto L5b
            return r6
        L52:
            tu4 r5 = r5.e
            ads_mobile_sdk.w23 r5 = (ads_mobile_sdk.w23) r5
            java.lang.String r0 = "GmaWebView.destroySafe"
            r5.a(r0, r6)
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.a(ee0):java.lang.Object");
    }

    public final Object a(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        String str2 = "(window.AFMA_ReceiveMessage || function() {})('" + str + "', " + fq1Var + ");";
        sp3 sp3Var = fp0.a;
        fp0.b("Dispatching AFMA event: ".concat(str2), null);
        Object objA = a(str2, ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public final int a() {
        int i;
        synchronized (this) {
            i = this.r;
        }
        return i;
    }

    public final Object a(String str, n21 n21Var) throws Throwable {
        Object objA = a("window.inspectorInfo(" + str + ");", (defpackage.ee0) n21Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public final Object a(String str, defpackage.ee0 ee0Var) throws Throwable {
        boolean z = this.j.get();
        y44 y44Var = y44.a;
        if (z) {
            return y44Var;
        }
        if (Looper.getMainLooper().isCurrentThread()) {
            evaluateJavascript(str, null);
            return y44Var;
        }
        Object objP0 = mk5.p0(this.a, new or0(this, str, null), ee0Var);
        return objP0 == defpackage.lf0.a ? objP0 : y44Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r17, java.lang.String r18, java.util.UUID r19, defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bs0.a(java.lang.String, java.lang.String, java.util.UUID, ee0):java.lang.Object");
    }

    public static /* synthetic */ Object a(bs0 bs0Var, String str, String str2, boolean z, defpackage.ee0 ee0Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return bs0Var.a(str, str2, "text/html", "UTF-8", z, ee0Var);
    }

    public final void a(int i, boolean z) {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        r33.a(this.b, new xr0(this, null));
        r33.a(this.c, new yr0(this, null));
        String str = "WebView render process gone. Crashed? " + z + " Priority? " + i;
        ((w23) this.e).a(str, new Exception(str));
    }

    public final void a(int i) {
        synchronized (this) {
            this.r = i;
        }
    }

    public final void a(dc3 dc3Var) {
        dc3Var.getClass();
        synchronized (this) {
            this.q = dc3Var;
        }
        requestLayout();
    }
}
