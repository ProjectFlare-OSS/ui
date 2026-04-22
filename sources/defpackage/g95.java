package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g95 extends uz4 {
    public ir b;
    public final int c;

    public g95(ir irVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 4);
        this.b = irVar;
        this.c = i;
    }

    @Override // defpackage.uz4
    public final boolean G(int i, Parcel parcel, Parcel parcel2) {
        int i2 = this.c;
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) x65.a(parcel, Bundle.CREATOR);
            x65.c(parcel);
            n95.k(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.onPostInitHandler(i3, strongBinder, bundle, i2);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            x65.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            vj5 vj5Var = (vj5) x65.a(parcel, vj5.CREATOR);
            x65.c(parcel);
            ir irVar = this.b;
            n95.k(irVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            n95.j(vj5Var);
            irVar.zzc(vj5Var);
            Bundle bundle2 = vj5Var.f;
            n95.k(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.onPostInitHandler(i4, strongBinder2, bundle2, i2);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
