package ads_mobile_sdk;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o31 {
    public final Context a;
    public n31 b;

    public o31(Context context) {
        context.getClass();
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(ads_mobile_sdk.a41 r9) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.o31.a(ads_mobile_sdk.a41):void");
    }

    public final df2 a() {
        try {
            n31 n31Var = this.b;
            if (n31Var == null || n31Var.a != 2 || n31Var.d == null || n31Var.e == null) {
                return null;
            }
            return n31Var.a();
        } catch (RemoteException unused) {
            return null;
        }
    }
}
