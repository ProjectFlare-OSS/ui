package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.zp2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jo0 extends defpackage.o2 {
    public static final Parcelable.Creator<jo0> CREATOR = new zp2(16);
    public final int a;
    public final String b;
    public final String c;

    public jo0(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = defpackage.rd.L(parcel, 20293);
        int i2 = this.a;
        defpackage.rd.J(parcel, 1, 4);
        parcel.writeInt(i2);
        defpackage.rd.F(parcel, 2, this.b);
        defpackage.rd.F(parcel, 3, this.c);
        defpackage.rd.M(parcel, iL);
    }
}
