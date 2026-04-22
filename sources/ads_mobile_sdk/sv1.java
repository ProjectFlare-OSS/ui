package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv1 extends dv3 implements defpackage.e91 {
    public yc2 a;
    public defpackage.e91 b;
    public vv1 c;
    public int d;
    public final /* synthetic */ vv1 e;
    public final /* synthetic */ defpackage.e91 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv1(vv1 vv1Var, defpackage.e91 e91Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.e = vv1Var;
        this.f = e91Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new sv1(this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new sv1(this.e, this.f, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|35|(1:(1:(6:6|37|7|29|30|31)(2:13|14))(1:15))(3:16|(1:19)|22)|39|20|(4:23|29|30|31)|22|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        r7 = r9;
        r9 = r8;
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        r9.c(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        throw r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ads_mobile_sdk.sv1, ee0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v12, types: [yc2] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [yc2] */
    /* JADX WARN: Type inference failed for: r9v6, types: [yc2] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "Error interacting with offline buffered ping database: "
            int r1 = r8.d
            r2 = 2
            r3 = 1
            r4 = 0
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L21
            if (r1 != r2) goto L1b
            yc2 r8 = r8.a
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L19
            goto L7d
        L16:
            r9 = move-exception
            goto L83
        L19:
            r9 = move-exception
            goto L68
        L1b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r4
        L21:
            ads_mobile_sdk.vv1 r1 = r8.c
            e91 r3 = r8.b
            yc2 r6 = r8.a
            defpackage.wx4.L(r9)
            r9 = r6
            goto L4a
        L2c:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.vv1 r9 = r8.e
            yc2 r9 = ads_mobile_sdk.vv1.a(r9)
            e91 r1 = r8.f
            ads_mobile_sdk.vv1 r6 = r8.e
            r8.a = r9
            r8.b = r1
            r8.c = r6
            r8.d = r3
            java.lang.Object r3 = r9.b(r8)
            if (r3 != r5) goto L48
            goto L5f
        L48:
            r3 = r1
            r1 = r6
        L4a:
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r1.getClass()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r8.a = r9     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r8.b = r4     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r8.c = r4     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r8.d = r2     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.Object r8 = r3.invoke(r1, r8)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r8 = r9
            goto L7d
        L62:
            r8 = move-exception
            goto L86
        L64:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L68:
            sp3 r1 = ads_mobile_sdk.fp0.a     // Catch: java.lang.Throwable -> L16
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L16
            r1.append(r9)     // Catch: java.lang.Throwable -> L16
            java.lang.String r9 = r1.toString()     // Catch: java.lang.Throwable -> L16
            ads_mobile_sdk.fp0.a(r9)     // Catch: java.lang.Throwable -> L16
        L7d:
            y44 r9 = defpackage.y44.a     // Catch: java.lang.Throwable -> L16
            r8.c(r4)
            return r9
        L83:
            r7 = r9
            r9 = r8
            r8 = r7
        L86:
            r9.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sv1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
