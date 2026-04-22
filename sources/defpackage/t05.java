package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t05 extends o2 {
    public static final Parcelable.Creator<t05> CREATOR = new zp2(25);
    public final int f;
    public final pb0 g;
    public final a15 h;

    public t05(int i, pb0 pb0Var, a15 a15Var) {
        this.f = i;
        this.g = pb0Var;
        this.h = a15Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.E(parcel, 2, this.g, i);
        rd.E(parcel, 3, this.h, i);
        rd.M(parcel, iL);
    }
}
