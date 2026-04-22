package ads_mobile_sdk;

import defpackage.q81;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hb0 extends defpackage.nt1 implements q81 {
    public static final hb0 a = new hb0();

    public hb0() {
        super(1);
    }

    public static String a(Map.Entry entry) {
        entry.getClass();
        return entry.getKey() + " = " + entry.getValue();
    }

    @Override // defpackage.q81
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a((Map.Entry) obj);
    }
}
