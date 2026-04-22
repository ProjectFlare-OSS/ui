package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n55 extends o2 implements Iterable {
    public static final Parcelable.Creator<n55> CREATOR = new e15(9);
    public final Bundle f;

    public n55(Bundle bundle) {
        this.f = bundle;
    }

    public final Double B() {
        return Double.valueOf(this.f.getDouble("value"));
    }

    public final String F() {
        return this.f.getString("currency");
    }

    public final Bundle G() {
        return new Bundle(this.f);
    }

    public final Object a(String str) {
        return this.f.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new i54(this);
    }

    public final String toString() {
        return this.f.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.B(parcel, 2, G());
        rd.M(parcel, iL);
    }
}
