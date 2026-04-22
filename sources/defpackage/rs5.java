package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rs5 extends o2 {
    public static final Parcelable.Creator<rs5> CREATOR = new e15(20);
    public final long f;
    public byte[] g;
    public final String h;
    public final Bundle i;
    public final int j;
    public final long k;
    public String l;

    public rs5(long j, byte[] bArr, String str, Bundle bundle, int i, long j2, String str2) {
        this.f = j;
        this.g = bArr;
        this.h = str;
        this.i = bundle;
        this.j = i;
        this.k = j2;
        this.l = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 8);
        parcel.writeLong(this.f);
        rd.C(parcel, this.g);
        rd.F(parcel, 3, this.h);
        rd.B(parcel, 4, this.i);
        rd.J(parcel, 5, 4);
        parcel.writeInt(this.j);
        rd.J(parcel, 6, 8);
        parcel.writeLong(this.k);
        rd.F(parcel, 7, this.l);
        rd.M(parcel, iL);
    }
}
