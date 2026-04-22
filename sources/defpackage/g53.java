package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g53 implements ii3 {
    public static final int g;
    public static final e43 h;
    public final e04 a;
    public final g11 b;
    public final hl c;
    public final h53 d;
    public final hi3 e;
    public final ad2 f;

    static {
        int i = es0.d;
        g = (int) es0.j(as4.G(24, gs0.HOURS), gs0.SECONDS);
        h = new e43("/");
    }

    public g53(e04 e04Var, g11 g11Var, hl hlVar, h53 h53Var, hi3 hi3Var) {
        e04Var.getClass();
        g11Var.getClass();
        hlVar.getClass();
        h53Var.getClass();
        hi3Var.getClass();
        this.a = e04Var;
        this.b = g11Var;
        this.c = hlVar;
        this.d = h53Var;
        this.e = hi3Var;
        this.f = ll0.a();
    }

    @Override // defpackage.ii3
    public final Boolean a() {
        return this.e.a().a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(3:(1:(5:13|61|14|57|58)(2:18|19))(5:20|63|21|45|(3:47|48|49)(4:50|(1:53)|(3:56|57|58)|55))|59|60)(1:25))(2:26|(3:31|(0)|55)(1:30))|64|34|(3:36|37|38)(3:41|(3:44|45|(0)(0))|55)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0096, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:45:0x00b1, B:47:0x00bb, B:50:0x00c4), top: B:63:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4 A[Catch: all -> 0x0053, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:45:0x00b1, B:47:0x00bb, B:50:0x00c4), top: B:63:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ii3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ee0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g53.b(ee0):java.lang.Object");
    }

    @Override // defpackage.ii3
    public final es0 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = es0.d;
        return new es0(as4.G(num.intValue(), gs0.SECONDS));
    }

    @Override // defpackage.ii3
    public final Double d() {
        return this.e.a().b;
    }
}
