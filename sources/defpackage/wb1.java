package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wb1 extends o2 {
    public static final Parcelable.Creator<wb1> CREATOR = new zp2(19);
    public final int f;
    public final int g;
    public final Bundle h;

    public wb1(int i, int i2, Bundle bundle) {
        this.f = i;
        this.g = i2;
        this.h = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.B(parcel, 3, this.h);
        rd.M(parcel, iL);
    }
}
