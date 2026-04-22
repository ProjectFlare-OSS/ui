package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x73 implements Parcelable {
    public static final Parcelable.Creator<x73> CREATOR = new e15(7);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        h25 h25Var = (h25) this;
        parcel.writeParcelable(h25Var.a, 0);
        parcel.writeInt(h25Var.b ? 1 : 0);
    }
}
