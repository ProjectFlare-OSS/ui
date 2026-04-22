package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ts5 extends o2 {
    public static final Parcelable.Creator<ts5> CREATOR = new e15(21);
    public final List f;

    public ts5(ArrayList arrayList) {
        this.f = arrayList;
    }

    public static ts5 a(qo5... qo5VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(qo5VarArr[0].a));
        return new ts5(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        List list = this.f;
        if (list != null) {
            int iL2 = rd.L(parcel, 1);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(((Integer) list.get(i2)).intValue());
            }
            rd.M(parcel, iL2);
        }
        rd.M(parcel, iL);
    }
}
