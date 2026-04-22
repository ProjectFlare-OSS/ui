package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.xw;
import defpackage.zp2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lo0 extends defpackage.o2 {
    public static final Parcelable.Creator<lo0> CREATOR = new zp2(17);
    public final int a;
    public ib b = null;
    public byte[] c;

    public lo0(int i, byte[] bArr) {
        this.a = i;
        this.c = bArr;
        a();
    }

    public final void a() {
        ib ibVar = this.b;
        if (ibVar != null || this.c == null) {
            if (ibVar == null || this.c != null) {
                if (ibVar != null && this.c != null) {
                    xw.p("Invalid internal representation - full");
                } else if (ibVar == null && this.c == null) {
                    xw.p("Invalid internal representation - empty");
                } else {
                    xw.p("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = defpackage.rd.L(parcel, 20293);
        int i2 = this.a;
        defpackage.rd.J(parcel, 1, 4);
        parcel.writeInt(i2);
        byte[] bArrA = this.c;
        if (bArrA == null) {
            bArrA = this.b.a();
        }
        defpackage.rd.C(parcel, bArrA);
        defpackage.rd.M(parcel, iL);
    }
}
