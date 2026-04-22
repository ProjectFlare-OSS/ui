package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bw5 extends o2 {
    public static final Parcelable.Creator<bw5> CREATOR = new e15(25);
    public final boolean f;
    public final String g;
    public final int h;
    public final int i;
    public final long j;

    public bw5(boolean z, String str, int i, int i2, long j) {
        this.f = z;
        this.g = str;
        this.h = ow.K(i) - 1;
        this.i = ow.J(i2) - 1;
        this.j = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f ? 1 : 0);
        rd.F(parcel, 2, this.g);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h);
        rd.J(parcel, 4, 4);
        parcel.writeInt(this.i);
        rd.J(parcel, 5, 8);
        parcel.writeLong(this.j);
        rd.M(parcel, iL);
    }
}
