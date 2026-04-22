package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o05 extends o2 implements k73 {
    public static final Parcelable.Creator<o05> CREATOR = new zp2(24);
    public final List f;
    public final String g;

    public o05(String str, ArrayList arrayList) {
        this.f = arrayList;
        this.g = str;
    }

    @Override // defpackage.k73
    public final Status e() {
        return this.g != null ? Status.j : Status.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        List<String> list = this.f;
        if (list != null) {
            int iL2 = rd.L(parcel, 1);
            parcel.writeStringList(list);
            rd.M(parcel, iL2);
        }
        rd.F(parcel, 2, this.g);
        rd.M(parcel, iL);
    }
}
