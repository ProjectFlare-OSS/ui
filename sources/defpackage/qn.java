package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qn implements ug2 {
    public static final qn a = new qn();
    public static final hz0 b = hz0.a("performance");
    public static final hz0 c = hz0.a("crashlytics");
    public static final hz0 d = hz0.a("sessionSamplingRate");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        fk0 fk0Var = (fk0) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, fk0Var.a);
        vg2Var.a(c, fk0Var.b);
        vg2Var.f(d, fk0Var.c);
    }
}
