package ads_mobile_sdk;

import defpackage.bt4;
import defpackage.iu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final iu4 a = new iu4();
    public static final bt4 b;

    static {
        bt4 bt4Var = null;
        if (!jc.b) {
            try {
                bt4Var = (bt4) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
            }
        }
        b = bt4Var;
    }
}
