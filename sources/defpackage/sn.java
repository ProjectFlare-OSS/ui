package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn implements ug2 {
    public static final sn a = new sn();
    public static final hz0 b = hz0.a("eventType");
    public static final hz0 c = hz0.a("sessionData");
    public static final hz0 d = hz0.a("applicationInfo");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        lh3 lh3Var = (lh3) obj;
        vg2 vg2Var = (vg2) obj2;
        lh3Var.getClass();
        vg2Var.a(b, qx0.SESSION_START);
        vg2Var.a(c, lh3Var.a);
        vg2Var.a(d, lh3Var.b);
    }
}
