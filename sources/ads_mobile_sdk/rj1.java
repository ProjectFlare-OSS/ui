package ads_mobile_sdk;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rj1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ String a;
    public final /* synthetic */ Uri b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj1(String str, Uri uri) {
        super(0);
        this.a = str;
        this.b = uri;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Saved " + this.a + " to " + this.b;
    }
}
