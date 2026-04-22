package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qz4 extends o2 implements k73 {
    public static final Parcelable.Creator<qz4> CREATOR = new zp2(21);
    public final int f;
    public final int g;
    public final Intent h;

    public qz4(int i, int i2, Intent intent) {
        this.f = i;
        this.g = i2;
        this.h = intent;
    }

    @Override // defpackage.k73
    public final Status e() {
        return this.g == 0 ? Status.j : Status.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        rd.E(parcel, 3, this.h, i);
        rd.M(parcel, iL);
    }
}
