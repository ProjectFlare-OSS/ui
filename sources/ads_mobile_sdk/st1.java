package ads_mobile_sdk;

import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class st1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ long a;
    public final /* synthetic */ Network b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(long j, Network network) {
        super(0);
        this.a = j;
        this.b = network;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Network available at " + defpackage.es0.k(this.a) + ": " + this.b;
    }
}
