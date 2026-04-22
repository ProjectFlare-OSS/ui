package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj5 extends o2 {
    public static final Parcelable.Creator<vj5> CREATOR = new e15(16);
    public Bundle f;
    public fz0[] g;
    public int h;
    public tb0 i;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.B(parcel, 1, this.f);
        rd.G(parcel, 2, this.g, i);
        int i2 = this.h;
        rd.J(parcel, 3, 4);
        parcel.writeInt(i2);
        rd.E(parcel, 4, this.i, i);
        rd.M(parcel, iL);
    }
}
