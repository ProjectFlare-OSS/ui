package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c93 extends o2 {
    public static final Parcelable.Creator<c93> CREATOR = new e15(3);
    public final int f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final int j;

    public c93(int i, int i2, int i3, boolean z, boolean z2) {
        this.f = i;
        this.g = z;
        this.h = z2;
        this.i = i2;
        this.j = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g ? 1 : 0);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h ? 1 : 0);
        rd.J(parcel, 4, 4);
        parcel.writeInt(this.i);
        rd.J(parcel, 5, 4);
        parcel.writeInt(this.j);
        rd.M(parcel, iL);
    }
}
