package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qw1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ex1 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw1(ex1 ex1Var, WebView webView, boolean z) {
        super(0);
        this.a = ex1Var;
        this.b = webView;
        this.c = z;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        return new ya1(this.a.j, this.b, this.c);
    }
}
