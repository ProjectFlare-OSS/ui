package defpackage;

import ads_mobile_sdk.c82;
import ads_mobile_sdk.d82;
import ads_mobile_sdk.eo2;
import ads_mobile_sdk.jo2;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ds4 extends al4 {
    @Override // defpackage.al4
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i2 = e25.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(rj2.c(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        d82 d82Var = ((c82) this).a;
        if (d82Var.a != null) {
            d82.c.a("detach", new Object[0]);
            jo2 jo2Var = d82Var.a;
            jo2Var.getClass();
            jo2Var.b(new eo2(jo2Var));
        }
        return true;
    }
}
