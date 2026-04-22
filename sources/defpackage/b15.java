package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b15 extends o2 {
    public static final Parcelable.Creator<b15> CREATOR = new zp2(29);
    public final int f;
    public final int g;
    public final int h;
    public final Scope[] i;

    public b15(int i, int i2, int i3, Scope[] scopeArr) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h);
        rd.G(parcel, 4, this.i, i);
        rd.M(parcel, iL);
    }
}
