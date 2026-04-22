package defpackage;

import ads_mobile_sdk.bm;
import ads_mobile_sdk.q43;
import ads_mobile_sdk.rc0;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yj4 extends bm implements el4 {
    public final void u(rc0 rc0Var, q43 q43Var) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        int i = e25.a;
        parcelObtain.writeInt(1);
        rc0Var.writeToParcel(parcelObtain, 0);
        if (q43Var == null) {
            parcelObtain.writeStrongBinder(null);
        } else {
            parcelObtain.writeStrongBinder(q43Var);
        }
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
