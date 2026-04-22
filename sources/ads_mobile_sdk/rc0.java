package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.s82;
import defpackage.zp2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rc0 extends defpackage.o2 {
    public static final Parcelable.Creator<rc0> CREATOR = new zp2(18);
    public final String a;

    public rc0(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rc0) && defpackage.um1.d(this.a, ((rc0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s82.q("DecagonRequestParcel(packageName=", this.a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iL = defpackage.rd.L(parcel, 20293);
        defpackage.rd.F(parcel, 1, this.a);
        defpackage.rd.M(parcel, iL);
    }
}
