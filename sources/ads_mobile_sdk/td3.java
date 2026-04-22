package ads_mobile_sdk;

import defpackage.er4;
import defpackage.yp4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class td3 implements er4 {
    public final /* synthetic */ long a;

    public /* synthetic */ td3(long j) {
        this.a = j;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        try {
            ((pe3) obj).a.a(ue3.a(this.a));
            return Optional.empty();
        } catch (yp4 unused) {
            return Optional.of(r82.b);
        }
    }
}
