package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cn implements ug2 {
    public static final cn a = new cn();
    public static final hz0 b = hz0.a("networkType");
    public static final hz0 c = hz0.a("mobileSubtype");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        we2 we2Var = (we2) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, ((ro) we2Var).a);
        vg2Var.a(c, ((ro) we2Var).b);
    }
}
