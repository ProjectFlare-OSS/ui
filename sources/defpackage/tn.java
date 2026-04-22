package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tn implements ug2 {
    public static final tn a = new tn();
    public static final hz0 b = hz0.a("sessionId");
    public static final hz0 c = hz0.a("firstSessionId");
    public static final hz0 d = hz0.a("sessionIndex");
    public static final hz0 e = hz0.a("eventTimestampUs");
    public static final hz0 f = hz0.a("dataCollectionStatus");
    public static final hz0 g = hz0.a("firebaseInstallationId");
    public static final hz0 h = hz0.a("firebaseAuthenticationToken");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        sh3 sh3Var = (sh3) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, sh3Var.a);
        vg2Var.a(c, sh3Var.b);
        vg2Var.e(d, sh3Var.c);
        vg2Var.g(e, sh3Var.d);
        vg2Var.a(f, sh3Var.e);
        vg2Var.a(g, sh3Var.f);
        vg2Var.a(h, sh3Var.g);
    }
}
