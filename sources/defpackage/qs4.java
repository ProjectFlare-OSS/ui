package defpackage;

import ads_mobile_sdk.bh0;
import ads_mobile_sdk.op0;
import ads_mobile_sdk.q43;
import ads_mobile_sdk.rc0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qs4 extends al4 {
    @Override // defpackage.al4
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String string = parcel.readString();
            Parcelable.Creator<rc0> creator = rc0.CREATOR;
            int i2 = e25.a;
            rc0 rc0Var = (rc0) (parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw new BadParcelableException(rj2.c(iDataAvail, "Parcel data not fully consumed, unread size: "));
            }
            q43 q43Var = (q43) this;
            string.getClass();
            rc0Var.getClass();
            op0 op0Var = new op0(string);
            if (!q43Var.f.getAndSet(true)) {
                ((q70) q43Var.h).N(op0Var);
            }
        } else {
            if (i != 2) {
                return false;
            }
            Parcelable.Creator<bh0> creator2 = bh0.CREATOR;
            int i3 = e25.a;
            bh0 bh0Var = (bh0) (parcel.readInt() != 0 ? creator2.createFromParcel(parcel) : null);
            int iDataAvail2 = parcel.dataAvail();
            if (iDataAvail2 > 0) {
                throw new BadParcelableException(rj2.c(iDataAvail2, "Parcel data not fully consumed, unread size: "));
            }
            ((q43) this).a(bh0Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
