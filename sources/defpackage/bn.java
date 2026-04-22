package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bn implements ug2 {
    public static final bn a = new bn();
    public static final hz0 b = hz0.a("requestTimeMs");
    public static final hz0 c = hz0.a("requestUptimeMs");
    public static final hz0 d = hz0.a("clientInfo");
    public static final hz0 e = hz0.a("logSource");
    public static final hz0 f = hz0.a("logSourceName");
    public static final hz0 g = hz0.a("logEvent");
    public static final hz0 h = hz0.a("qosTier");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        c02 c02Var = (c02) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.g(b, ((po) c02Var).a);
        po poVar = (po) c02Var;
        vg2Var.g(c, poVar.b);
        vg2Var.a(d, poVar.c);
        vg2Var.a(e, poVar.d);
        vg2Var.a(f, poVar.e);
        vg2Var.a(g, poVar.f);
        vg2Var.a(h, iz2.a);
    }
}
