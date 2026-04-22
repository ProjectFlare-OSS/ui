package ads_mobile_sdk;

import defpackage.wy4;
import defpackage.y15;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final wy4 a;
    public static final y15 b;

    static {
        wy4 wy4Var = null;
        if (!jc.b) {
            try {
                wy4Var = (wy4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
            }
        }
        a = wy4Var;
        b = new y15();
    }
}
