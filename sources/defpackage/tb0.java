package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tb0 extends o2 {
    public static final Parcelable.Creator<tb0> CREATOR = new e15(17);
    public final c93 f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int j;
    public final int[] k;

    public tb0(c93 c93Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f = c93Var;
        this.g = z;
        this.h = z2;
        this.i = iArr;
        this.j = i;
        this.k = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.E(parcel, 1, this.f, i);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g ? 1 : 0);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h ? 1 : 0);
        int[] iArr = this.i;
        if (iArr != null) {
            int iL2 = rd.L(parcel, 4);
            parcel.writeIntArray(iArr);
            rd.M(parcel, iL2);
        }
        rd.J(parcel, 5, 4);
        parcel.writeInt(this.j);
        int[] iArr2 = this.k;
        if (iArr2 != null) {
            int iL3 = rd.L(parcel, 6);
            parcel.writeIntArray(iArr2);
            rd.M(parcel, iL3);
        }
        rd.M(parcel, iL);
    }
}
