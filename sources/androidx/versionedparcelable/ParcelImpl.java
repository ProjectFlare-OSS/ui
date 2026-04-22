package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m5;
import defpackage.u84;
import defpackage.v84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new m5(27);
    public final v84 a;

    public ParcelImpl(Parcel parcel) {
        this.a = new u84(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new u84(parcel).l(this.a);
    }
}
