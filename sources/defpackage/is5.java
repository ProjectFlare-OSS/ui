package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class is5 extends o2 {
    public static final Parcelable.Creator<is5> CREATOR = new e15(19);
    public final String f;
    public final long g;
    public final int h;

    public is5(int i, long j, String str) {
        this.f = str;
        this.g = j;
        this.h = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 1, this.f);
        rd.J(parcel, 2, 8);
        parcel.writeLong(this.g);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h);
        rd.M(parcel, iL);
    }
}
