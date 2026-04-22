package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u85 extends oz4 implements l95 {
    public u85(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 4);
    }

    @Override // defpackage.l95
    public final void c(String str, String str2, Bundle bundle, long j) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.b(parcelH, bundle);
        parcelH.writeLong(j);
        I(parcelH, 1);
    }

    @Override // defpackage.l95
    public final int k() {
        Parcel parcelG = G(H(), 2);
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }
}
