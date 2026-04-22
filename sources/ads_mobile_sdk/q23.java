package ads_mobile_sdk;

import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q23 {
    public static tu4 a;

    public static void a(String str) {
        tu4 tu4Var;
        str.getClass();
        fp0.b(str, null);
        IllegalStateException illegalStateException = new IllegalStateException(str);
        illegalStateException.printStackTrace();
        vn vnVar = un.a;
        if (vnVar == vn.DEVELOPMENT || vnVar == vn.INTEGRATION_TEST) {
            throw illegalStateException;
        }
        if (vnVar != vn.PRODUCTION || (tu4Var = a) == null) {
            return;
        }
        ((w23) tu4Var).a(str, illegalStateException);
    }
}
