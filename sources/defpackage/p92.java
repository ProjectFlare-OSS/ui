package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p92 extends o2 {
    public static final Parcelable.Creator<p92> CREATOR = new zp2(26);
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public final String k;
    public final String l;
    public final int m;
    public final int n;

    public p92(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = j;
        this.j = j2;
        this.k = str;
        this.l = str2;
        this.m = i4;
        this.n = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h);
        rd.J(parcel, 4, 8);
        parcel.writeLong(this.i);
        rd.J(parcel, 5, 8);
        parcel.writeLong(this.j);
        rd.F(parcel, 6, this.k);
        rd.F(parcel, 7, this.l);
        rd.J(parcel, 8, 4);
        parcel.writeInt(this.m);
        rd.J(parcel, 9, 4);
        parcel.writeInt(this.n);
        rd.M(parcel, iL);
    }
}
