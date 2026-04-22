package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.hs4;
import defpackage.mk5;
import defpackage.mr4;
import defpackage.wx4;
import defpackage.yc2;
import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qo extends hs4 implements zi4 {
    public final mr4 c;
    public final defpackage.kf0 d;
    public final kk2 e;
    public final cm0 f;
    public final x g;
    public final yc2 h;
    public jo i;
    public ko j;
    public defpackage.ep1 k;

    public qo(mr4 mr4Var, defpackage.kf0 kf0Var, kk2 kk2Var, cm0 cm0Var, x xVar) {
        mr4Var.getClass();
        kf0Var.getClass();
        kk2Var.getClass();
        cm0Var.getClass();
        xVar.getClass();
        this.c = mr4Var;
        this.d = kf0Var;
        this.e = kk2Var;
        this.f = cm0Var;
        this.g = xVar;
        this.h = defpackage.ll0.a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:(1:(10:12|117|13|66|67|112|75|(1:77)|81|82)(2:17|18))(1:19))(3:20|(0)|64)|119|54|116|55|(6:57|112|75|(0)|81|82)(2:60|(3:62|(8:65|66|67|112|75|(0)|81|82)|64)(2:71|72))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0135, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015b, code lost:
    
        r0 = r15;
        r15 = r14;
        r14 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c2 A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #4 {all -> 0x01aa, blocks: (B:85:0x0193, B:87:0x019a, B:89:0x01a1, B:91:0x01a5, B:93:0x01a9, B:96:0x01ac, B:97:0x01b1, B:98:0x01b2, B:99:0x01b9, B:100:0x01ba, B:101:0x01c1, B:102:0x01c2), top: B:115:0x0193 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017f A[Catch: all -> 0x0186, TRY_LEAVE, TryCatch #2 {all -> 0x0186, blocks: (B:75:0x017a, B:77:0x017f), top: B:112:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019a A[Catch: all -> 0x01aa, TryCatch #4 {all -> 0x01aa, blocks: (B:85:0x0193, B:87:0x019a, B:89:0x01a1, B:91:0x01a5, B:93:0x01a9, B:96:0x01ac, B:97:0x01b1, B:98:0x01b2, B:99:0x01b9, B:100:0x01ba, B:101:0x01c1, B:102:0x01c2), top: B:115:0x0193 }] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ads_mobile_sdk.mo, ee0, ge0] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3, types: [ads_mobile_sdk.p23] */
    /* JADX WARN: Type inference failed for: r14v0, types: [ads_mobile_sdk.qo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v16, types: [ym0] */
    /* JADX WARN: Type inference failed for: r14v2, types: [ads_mobile_sdk.qo, zi4] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v7, types: [yc2] */
    /* JADX WARN: Type inference failed for: r15v8, types: [yc2] */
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
    public static java.lang.Object a(ads_mobile_sdk.qo r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qo.a(ads_mobile_sdk.qo, ee0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(ads_mobile_sdk.qo r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qo.b(ads_mobile_sdk.qo, ee0):java.lang.Object");
    }

    public final so c() throws Exception {
        cm0 cm0Var = this.f;
        oq0 oq0VarA = a();
        cm0Var.getClass();
        oq0VarA.getClass();
        defpackage.fq1 fq1Var = cm0.E;
        fq1Var.getClass();
        ml mlVar = vl.i;
        defpackage.fq1 fq1Var2 = (defpackage.fq1) cm0Var.a("gads:caching_signal_source_ttls_ms", fq1Var, mlVar);
        int i = defpackage.es0.d;
        long jF = wx4.f(fq1Var2, fq1Var, oq0VarA, ((defpackage.es0) cm0Var.a("gads:default_signal_ttl", new defpackage.es0(as4.G(30, defpackage.gs0.SECONDS)), vl.j)).a);
        defpackage.fq1 fq1Var3 = cm0.B;
        fq1Var3.getClass();
        boolean zJ = wx4.j((defpackage.fq1) cm0Var.a("gads:caching_signal_source_automatic_refreshes", fq1Var3, mlVar), fq1Var3, oq0VarA);
        defpackage.fq1 fq1Var4 = cm0.D;
        fq1Var4.getClass();
        long jF2 = wx4.f((defpackage.fq1) cm0Var.a("gads:caching_signal_source_refresh_buffers_ms", fq1Var4, mlVar), fq1Var4, oq0VarA, as4.G(0, defpackage.gs0.MILLISECONDS));
        defpackage.fq1 fq1Var5 = cm0.C;
        fq1Var5.getClass();
        boolean zJ2 = wx4.j((defpackage.fq1) cm0Var.a("gads:caching_signal_source_stale_results_enabled", fq1Var5, mlVar), fq1Var5, oq0VarA);
        defpackage.fq1 fq1Var6 = cm0.F;
        fq1Var6.getClass();
        boolean zJ3 = wx4.j((defpackage.fq1) cm0Var.a("gads:caching_signal_source_initialization_enabled", fq1Var6, mlVar), fq1Var6, oq0VarA);
        defpackage.fq1 fq1Var7 = cm0.G;
        fq1Var7.getClass();
        return new so(jF, zJ, jF2, zJ2, zJ3, wx4.j((defpackage.fq1) cm0Var.a("gads:caching_signal_source_background_refresh_enabled", fq1Var7, mlVar), fq1Var7, oq0VarA));
    }

    public final void d() {
        long jG;
        if ((!this.g.c() || c().f) && c().b && this.k == null) {
            jo joVar = this.i;
            if (joVar != null) {
                long j = joVar.b;
                int i = defpackage.es0.d;
                this.c.getClass();
                jG = defpackage.es0.g(j, as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS));
            } else {
                jG = c().a;
            }
            this.k = mk5.T(this.d, null, new oo(defpackage.es0.g(jG, c().c), this, null), 3);
        }
    }

    @Override // ads_mobile_sdk.lz0
    public Object e(defpackage.ee0 ee0Var) {
        return c(this, ee0Var);
    }

    public Object f(defpackage.ee0 ee0Var) {
        return b(this, ee0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object c(ads_mobile_sdk.qo r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.po
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.po r0 = (ads_mobile_sdk.po) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.po r0 = new ads_mobile_sdk.po
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            int r1 = r0.c
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.wx4.L(r5)
            goto L42
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.wx4.L(r5)
            ads_mobile_sdk.so r5 = r4.c()
            boolean r5 = r5.e
            if (r5 == 0) goto L42
            r0.c = r2
            java.lang.Object r4 = r4.f(r0)
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L42
            return r5
        L42:
            ads_mobile_sdk.op0 r4 = new ads_mobile_sdk.op0
            y44 r5 = defpackage.y44.a
            r4.<init>(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qo.c(ads_mobile_sdk.qo, ee0):java.lang.Object");
    }

    public final ko b() {
        defpackage.kf0 kf0Var = this.d;
        lo loVar = new lo(this, null);
        kf0Var.getClass();
        return new ko(mk5.i(kf0Var, defpackage.zv0.a, new p33(loVar, null), 2), this.c, defpackage.es0.b);
    }

    @Override // defpackage.zi4
    public final Object a(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }
}
