package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a75 extends o2 {
    public static final Parcelable.Creator<a75> CREATOR = new e15(12);
    public final String f;
    public final int g;

    public a75(String str, int i) {
        this.f = str;
        this.g = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 1, this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.M(parcel, iL);
    }
}
