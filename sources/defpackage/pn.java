package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pn implements ug2 {
    public static final pn a = new pn();
    public static final hz0 b = hz0.a("appId");
    public static final hz0 c = hz0.a("deviceModel");
    public static final hz0 d = hz0.a("sessionSdkVersion");
    public static final hz0 e = hz0.a("osVersion");
    public static final hz0 f = hz0.a("logEnvironment");
    public static final hz0 g = hz0.a("androidAppInfo");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        hl hlVar = (hl) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, hlVar.a);
        vg2Var.a(c, Build.MODEL);
        vg2Var.a(d, "3.0.4");
        vg2Var.a(e, Build.VERSION.RELEASE);
        vg2Var.a(f, yz1.LOG_ENVIRONMENT_PROD);
        vg2Var.a(g, hlVar.b);
    }
}
