package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f35 extends o2 {
    public static final Parcelable.Creator<f35> CREATOR = new e15(4);
    public final long f;
    public final int g;
    public final long h;

    public f35(int i, long j, long j2) {
        this.f = j;
        this.g = i;
        this.h = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 8);
        parcel.writeLong(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.J(parcel, 3, 8);
        parcel.writeLong(this.h);
        rd.M(parcel, iL);
    }
}
