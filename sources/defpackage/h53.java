package defpackage;

import android.net.Uri;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h53 {
    public final hl a;
    public final ye0 b;

    public h53(hl hlVar, ye0 ye0Var) {
        hlVar.getClass();
        ye0Var.getClass();
        this.a = hlVar;
        this.b = ye0Var;
    }

    public static final URL a(h53 h53Var) {
        h53Var.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        hl hlVar = h53Var.a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(hlVar.a).appendPath("settings");
        cc ccVar = hlVar.b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", ccVar.c).appendQueryParameter("display_version", ccVar.b).build().toString());
    }
}
