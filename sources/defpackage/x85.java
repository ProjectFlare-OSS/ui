package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x85 extends u55 implements l95 {
    public x85() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // defpackage.u55
    public final boolean u(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int iK = k();
            parcel2.writeNoException();
            parcel2.writeInt(iK);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) x55.a(parcel, Bundle.CREATOR);
        long j = parcel.readLong();
        x55.d(parcel);
        c(string, string2, bundle, j);
        parcel2.writeNoException();
        return true;
    }
}
