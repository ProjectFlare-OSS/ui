package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i15 extends hb1 {
    public final j15 c;

    public i15(Context context, Looper looper, q7 q7Var, j15 j15Var, xz4 xz4Var, xz4 xz4Var2) {
        super(context, looper, 68, q7Var, xz4Var, xz4Var2, 0);
        j15Var = j15Var == null ? j15.c : j15Var;
        ps3 ps3Var = new ps3(19, false);
        ps3Var.b = Boolean.FALSE;
        ps3Var.b = Boolean.valueOf(j15Var.a);
        ps3Var.c = j15Var.b;
        byte[] bArr = new byte[16];
        d15.a.nextBytes(bArr);
        ps3Var.c = Base64.encodeToString(bArr, 11);
        this.c = new j15(ps3Var);
    }

    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof k15 ? (k15) iInterfaceQueryLocalInterface : new k15(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 1);
    }

    @Override // defpackage.ir
    public final Bundle getGetServiceRequestExtraArgs() {
        j15 j15Var = this.c;
        j15Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", j15Var.a);
        bundle.putString("log_session_id", j15Var.b);
        return bundle;
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
