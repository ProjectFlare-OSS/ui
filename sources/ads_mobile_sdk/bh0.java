package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.zp2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bh0 extends defpackage.o2 {
    public static final Parcelable.Creator<bh0> CREATOR = new zp2(13);
    public final String a;
    public final int b;

    public bh0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh0)) {
            return false;
        }
        bh0 bh0Var = (bh0) obj;
        return defpackage.um1.d(this.a, bh0Var.a) && this.b == bh0Var.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ExceptionParcel(message=" + this.a + ", errorCode=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iL = defpackage.rd.L(parcel, 20293);
        defpackage.rd.F(parcel, 1, this.a);
        int i2 = this.b;
        defpackage.rd.J(parcel, 2, 4);
        parcel.writeInt(i2);
        defpackage.rd.M(parcel, iL);
    }
}
