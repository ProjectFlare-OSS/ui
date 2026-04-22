package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i95 extends hb1 {
    @Override // defpackage.ir
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof sd5 ? (sd5) iInterfaceQueryLocalInterface : new sd5(iBinder);
    }

    @Override // defpackage.ir
    public final fz0[] getApiFeatures() {
        return a74.f;
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 212800000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.appset.service.START";
    }

    @Override // defpackage.ir
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // defpackage.ir
    public final boolean usesClientTelemetry() {
        return true;
    }
}
