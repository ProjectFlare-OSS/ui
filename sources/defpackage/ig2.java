package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ig2 implements Parcelable {
    public static final Parcelable.Creator<ig2> CREATOR = new m5(25);
    public String a;
    public String b;
    public String c;
    public final dh d;

    public ig2(String str, String str2, String str3, dh dhVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = dhVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
