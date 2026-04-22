package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rn implements ug2 {
    public static final rn a = new rn();
    public static final hz0 b = hz0.a("processName");
    public static final hz0 c = hz0.a("pid");
    public static final hz0 d = hz0.a("importance");
    public static final hz0 e = hz0.a("defaultProcess");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        lx2 lx2Var = (lx2) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, lx2Var.a);
        vg2Var.e(c, lx2Var.b);
        vg2Var.e(d, lx2Var.c);
        vg2Var.d(e, lx2Var.d);
    }
}
