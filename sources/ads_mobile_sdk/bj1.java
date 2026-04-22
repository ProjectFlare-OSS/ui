package ads_mobile_sdk;

import android.net.Uri;
import defpackage.as4;
import defpackage.is3;
import defpackage.uy4;
import defpackage.vl4;
import defpackage.zy4;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bj1 implements zy4 {
    public static final long d;
    public static final long e;
    public final cm0 a;
    public final uy4 b;
    public final vl4 c;

    static {
        int i = defpackage.es0.d;
        defpackage.gs0 gs0Var = defpackage.gs0.SECONDS;
        d = as4.G(60, gs0Var);
        e = defpackage.es0.j(as4.G(1, defpackage.gs0.HOURS), gs0Var);
    }

    public bj1(cm0 cm0Var, uy4 uy4Var, vl4 vl4Var) {
        cm0Var.getClass();
        uy4Var.getClass();
        vl4Var.getClass();
        this.a = cm0Var;
        this.b = uy4Var;
        this.c = vl4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (r14 == r7) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r12, android.webkit.WebResourceRequest r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bj1.a(ads_mobile_sdk.bs0, android.webkit.WebResourceRequest, ee0):java.lang.Object");
    }

    public final String a(bs0 bs0Var, String str) {
        str.getClass();
        bs0Var.getClass();
        return a(Uri.parse(str), bs0Var);
    }

    public final String a(Uri uri, bs0 bs0Var) {
        String path = uri.getPath();
        if (path == null || !is3.G(new File(path).getName(), "mraid.js", true)) {
            return null;
        }
        if (bs0Var.l.get()) {
            cm0 cm0Var = this.a;
            cm0Var.getClass();
            return (String) cm0Var.a("gad:mraid:url_expanded_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_expanded_banner.js", vl.o);
        }
        cc3 cc3Var = bs0Var.e().a;
        cc3 cc3Var2 = cc3.FULLSCREEN;
        cm0 cm0Var2 = this.a;
        if (cc3Var == cc3Var2) {
            cm0Var2.getClass();
            return (String) cm0Var2.a("gad:mraid:url_interstitial", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_interstitial.js", vl.o);
        }
        cm0Var2.getClass();
        return (String) cm0Var2.a("gad:mraid:url_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_banner.js", vl.o);
    }
}
