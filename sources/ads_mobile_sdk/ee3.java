package ads_mobile_sdk;

import defpackage.un4;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ee3 implements Supplier {
    public final /* synthetic */ int a;
    public static final /* synthetic */ ee3 c = new ee3(1);
    public static final /* synthetic */ ee3 b = new ee3(0);

    public /* synthetic */ ee3(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.a != 0 ? ue3.a((Object) null) : new un4();
    }
}
