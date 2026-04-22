package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w05 extends hb1 {
    public final ox3 c;

    public w05(Context context, Looper looper, q7 q7Var, ox3 ox3Var, xz4 xz4Var, xz4 xz4Var2) {
        super(context, looper, 270, q7Var, xz4Var, xz4Var2, 0);
        this.c = ox3Var;
    }

    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof r05 ? (r05) iInterfaceQueryLocalInterface : new r05(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // defpackage.ir
    public final fz0[] getApiFeatures() {
        return mk5.i;
    }

    @Override // defpackage.ir
    public final Bundle getGetServiceRequestExtraArgs() {
        ox3 ox3Var = this.c;
        ox3Var.getClass();
        Bundle bundle = new Bundle();
        String str = ox3Var.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.ir
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
