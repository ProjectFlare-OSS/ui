package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws5 extends o2 {
    public static final Parcelable.Creator<ws5> CREATOR = new e15(22);
    public final List f;

    public ws5(ArrayList arrayList) {
        this.f = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.H(parcel, 1, this.f);
        rd.M(parcel, iL);
    }
}
