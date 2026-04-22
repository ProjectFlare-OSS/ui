package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i85 extends oz4 implements m85 {
    public i85(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 4);
    }

    @Override // defpackage.m85
    public final void s(Bundle bundle) {
        Parcel parcelH = H();
        x55.b(parcelH, bundle);
        I(parcelH, 1);
    }
}
