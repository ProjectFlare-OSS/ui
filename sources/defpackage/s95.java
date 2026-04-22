package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s95 extends o2 {
    public static final Parcelable.Creator<s95> CREATOR = new e15(13);
    public final long f;
    public final long g;
    public final boolean h;
    public final Bundle i;
    public final String j;

    public s95(long j, long j2, boolean z, Bundle bundle, String str) {
        this.f = j;
        this.g = j2;
        this.h = z;
        this.i = bundle;
        this.j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 8);
        parcel.writeLong(this.f);
        rd.J(parcel, 2, 8);
        parcel.writeLong(this.g);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h ? 1 : 0);
        rd.B(parcel, 7, this.i);
        rd.F(parcel, 8, this.j);
        rd.M(parcel, iL);
    }
}
