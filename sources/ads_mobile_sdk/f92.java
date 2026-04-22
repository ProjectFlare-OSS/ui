package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.zp2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f92 extends defpackage.o2 {
    public static final Parcelable.Creator<f92> CREATOR = new zp2(15);
    public final int a;
    public final byte[] b;
    public final int c;

    public f92(byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = defpackage.rd.L(parcel, 20293);
        int i2 = this.a;
        defpackage.rd.J(parcel, 1, 4);
        parcel.writeInt(i2);
        defpackage.rd.C(parcel, this.b);
        int i3 = this.c;
        defpackage.rd.J(parcel, 3, 4);
        parcel.writeInt(i3);
        defpackage.rd.M(parcel, iL);
    }
}
