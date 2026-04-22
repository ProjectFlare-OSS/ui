package ads_mobile_sdk;

import defpackage.dl4;
import defpackage.xl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final dl4 a;
    public static final xl4 b;

    static {
        dl4 dl4Var = null;
        if (!jc.b) {
            try {
                dl4Var = (dl4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
            }
        }
        a = dl4Var;
        b = new xl4();
    }
}
