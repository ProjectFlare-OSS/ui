package defpackage;

import android.os.Handler;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n65 extends WebView {
    public static final /* synthetic */ int d = 0;
    public final Handler a;
    public final xa0 b;
    public boolean c;

    public n65(o65 o65Var, Handler handler, xa0 xa0Var) {
        super(o65Var);
        this.c = false;
        this.a = handler;
        this.b = xa0Var;
    }

    public final void a(String str, String str2) {
        this.a.post(new t91(18, this, str + "(" + str2 + ");"));
    }
}
