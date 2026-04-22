package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class is4 extends ir {
    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        iBinder.getClass();
        int i = sk4.i;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
        return iInterfaceQueryLocalInterface instanceof el4 ? (el4) iInterfaceQueryLocalInterface : new yj4(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 243300000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.START";
    }
}
