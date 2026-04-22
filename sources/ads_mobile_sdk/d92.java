package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.zp2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d92 extends defpackage.o2 {
    public static final Parcelable.Creator<d92> CREATOR = new zp2(14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;

    public d92(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = defpackage.rd.L(parcel, 20293);
        int i2 = this.a;
        defpackage.rd.J(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        defpackage.rd.J(parcel, 2, 4);
        parcel.writeInt(i3);
        defpackage.rd.F(parcel, 3, this.c);
        defpackage.rd.F(parcel, 4, this.d);
        int i4 = this.e;
        defpackage.rd.J(parcel, 5, 4);
        parcel.writeInt(i4);
        defpackage.rd.M(parcel, iL);
    }
}
