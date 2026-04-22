package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c31 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c31(Context context) {
        super(0);
        this.a = context;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        return defpackage.rd.l(this.a, "google_mobile_ads_inspector_settings.pb");
    }
}
