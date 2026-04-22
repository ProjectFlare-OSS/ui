package ads_mobile_sdk;

import defpackage.rn4;
import defpackage.vm4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final vm4 a;
    public static final rn4 b;

    static {
        vm4 vm4Var = null;
        if (!jc.b) {
            try {
                vm4Var = (vm4) Class.forName("com.google.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
            }
        }
        a = vm4Var;
        b = new rn4();
    }
}
