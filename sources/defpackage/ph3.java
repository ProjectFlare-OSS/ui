package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ph3 {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final a11 a;
    public final g11 b;
    public final xh3 c;
    public final jx0 d;
    public final ye0 e;

    public ph3(a11 a11Var, g11 g11Var, xh3 xh3Var, jx0 jx0Var, ye0 ye0Var) {
        a11Var.getClass();
        g11Var.getClass();
        xh3Var.getClass();
        jx0Var.getClass();
        ye0Var.getClass();
        this.a = a11Var;
        this.b = g11Var;
        this.c = xh3Var;
        this.d = jx0Var;
        this.e = ye0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r7.b(r0) == r5) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.ph3 r6, defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.oh3
            if (r0 == 0) goto L13
            r0 = r7
            oh3 r0 = (defpackage.oh3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            oh3 r0 = new oh3
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.u
            int r1 = r0.w
            r2 = 2
            r3 = 1
            java.lang.String r4 = "FirebaseSessions"
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            ph3 r6 = r0.t
            defpackage.wx4.L(r7)
            goto L84
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L35:
            ph3 r6 = r0.t
            defpackage.wx4.L(r7)
            goto L4b
        L3b:
            defpackage.wx4.L(r7)
            x11 r7 = defpackage.x11.a
            r0.t = r6
            r0.w = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r5) goto L4b
            goto L83
        L4b:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Collection r7 = r7.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r1 = r7 instanceof java.util.Collection
            if (r1 == 0) goto L61
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L61
            goto Lc0
        L61:
            java.util.Iterator r7 = r7.iterator()
        L65:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lc0
            java.lang.Object r1 = r7.next()
            com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber r1 = (com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber) r1
            boolean r1 = r1.isDataCollectionEnabled()
            if (r1 == 0) goto L65
            xh3 r7 = r6.c
            r0.t = r6
            r0.w = r2
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r5) goto L84
        L83:
            return r5
        L84:
            xh3 r7 = r6.c
            ii3 r0 = r7.a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L93
            boolean r3 = r0.booleanValue()
            goto L9f
        L93:
            ii3 r7 = r7.b
            java.lang.Boolean r7 = r7.a()
            if (r7 == 0) goto L9f
            boolean r3 = r7.booleanValue()
        L9f:
            if (r3 != 0) goto La9
            java.lang.String r6 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        La9:
            xh3 r6 = r6.c
            double r6 = r6.a()
            double r0 = defpackage.ph3.f
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto Lb8
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        Lb8:
            java.lang.String r6 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        Lc0:
            java.lang.String r6 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph3.a(ph3, ge0):java.lang.Object");
    }
}
