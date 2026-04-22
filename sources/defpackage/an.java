package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class an implements ug2 {
    public static final an a = new an();
    public static final hz0 b = hz0.a("eventTimeMs");
    public static final hz0 c = hz0.a("eventCode");
    public static final hz0 d = hz0.a("complianceData");
    public static final hz0 e = hz0.a("eventUptimeMs");
    public static final hz0 f = hz0.a("sourceExtension");
    public static final hz0 g = hz0.a("sourceExtensionJsonProto3");
    public static final hz0 h = hz0.a("timezoneOffsetSeconds");
    public static final hz0 i = hz0.a("networkConnectionInfo");
    public static final hz0 j = hz0.a("experimentIds");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        zz1 zz1Var = (zz1) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.g(b, ((oo) zz1Var).a);
        oo ooVar = (oo) zz1Var;
        vg2Var.a(c, ooVar.b);
        vg2Var.a(d, ooVar.c);
        vg2Var.g(e, ooVar.d);
        vg2Var.a(f, ooVar.e);
        vg2Var.a(g, ooVar.f);
        vg2Var.g(h, ooVar.g);
        vg2Var.a(i, ooVar.h);
        vg2Var.a(j, ooVar.i);
    }
}
