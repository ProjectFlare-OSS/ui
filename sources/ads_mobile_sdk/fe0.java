package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fe0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ je0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe0(je0 je0Var) {
        super(0);
        this.a = je0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/d"));
        intent.setPackage("com.android.vending");
        return Boolean.valueOf(intent.resolveActivity(this.a.e) != null);
    }
}
