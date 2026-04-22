package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class on implements ug2 {
    public static final on a = new on();
    public static final hz0 b = hz0.a("packageName");
    public static final hz0 c = hz0.a("versionName");
    public static final hz0 d = hz0.a("appBuildVersion");
    public static final hz0 e = hz0.a("deviceManufacturer");
    public static final hz0 f = hz0.a("currentProcessDetails");
    public static final hz0 g = hz0.a("appProcessDetails");

    @Override // defpackage.iw0
    public final void encode(Object obj, Object obj2) {
        cc ccVar = (cc) obj;
        vg2 vg2Var = (vg2) obj2;
        vg2Var.a(b, ccVar.a);
        vg2Var.a(c, ccVar.b);
        vg2Var.a(d, ccVar.c);
        vg2Var.a(e, Build.MANUFACTURER);
        vg2Var.a(f, ccVar.d);
        vg2Var.a(g, ccVar.e);
    }
}
