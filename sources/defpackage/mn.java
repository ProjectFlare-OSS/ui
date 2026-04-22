package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mn implements ug2 {
    public static final mn a = new mn();
    public static final hz0 b = hz0.a("rolloutId");
    public static final hz0 c = hz0.a("variantId");
    public static final hz0 d = hz0.a("parameterKey");
    public static final hz0 e = hz0.a("parameterValue");
    public static final hz0 f = hz0.a("templateVersion");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        j83 j83Var = (j83) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, ((wo) j83Var).b);
        wo woVar = (wo) j83Var;
        vg2Var.a(c, woVar.c);
        vg2Var.a(d, woVar.d);
        vg2Var.a(e, woVar.e);
        vg2Var.g(f, woVar.f);
    }
}
