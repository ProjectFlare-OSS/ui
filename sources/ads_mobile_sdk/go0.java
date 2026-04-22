package ads_mobile_sdk;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import defpackage.fr;
import defpackage.hn4;
import defpackage.ir;
import defpackage.pm4;
import defpackage.yl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go0 extends ir {
    public final int a;

    public go0(Context context, Looper looper, defpackage.er erVar, fr frVar, int i) {
        super(context, looper, erVar, frVar, 116);
        this.a = i;
    }

    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        int i = pm4.i;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof hn4 ? (hn4) iInterfaceQueryLocalInterface : new yl4(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return this.a;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }
}
