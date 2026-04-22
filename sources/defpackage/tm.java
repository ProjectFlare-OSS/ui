package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm implements ug2 {
    public static final tm a = new tm();
    public static final hz0 b = hz0.a("sdkVersion");
    public static final hz0 c = hz0.a("model");
    public static final hz0 d = hz0.a("hardware");
    public static final hz0 e = hz0.a("device");
    public static final hz0 f = hz0.a("product");
    public static final hz0 g = hz0.a("osBuild");
    public static final hz0 h = hz0.a("manufacturer");
    public static final hz0 i = hz0.a("fingerprint");
    public static final hz0 j = hz0.a("locale");
    public static final hz0 k = hz0.a("country");
    public static final hz0 l = hz0.a("mccMnc");
    public static final hz0 m = hz0.a("applicationBuild");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        nc ncVar = (nc) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, ((wn) ncVar).a);
        wn wnVar = (wn) ncVar;
        vg2Var.a(c, wnVar.b);
        vg2Var.a(d, wnVar.c);
        vg2Var.a(e, wnVar.d);
        vg2Var.a(f, wnVar.e);
        vg2Var.a(g, wnVar.f);
        vg2Var.a(h, wnVar.g);
        vg2Var.a(i, wnVar.h);
        vg2Var.a(j, wnVar.i);
        vg2Var.a(k, wnVar.j);
        vg2Var.a(l, wnVar.k);
        vg2Var.a(m, wnVar.l);
    }
}
