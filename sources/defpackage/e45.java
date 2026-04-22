package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e45 extends o2 {
    public static final Parcelable.Creator<e45> CREATOR = new e15(6);
    public final Bundle f;

    public e45(Bundle bundle) {
        this.f = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.B(parcel, 1, this.f);
        rd.M(parcel, iL);
    }
}
