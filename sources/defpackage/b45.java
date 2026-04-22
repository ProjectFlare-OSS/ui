package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b45 extends oz4 implements g45 {
    public final int M(int i, String str, String str2, Bundle bundle) {
        Parcel parcelK = K();
        parcelK.writeInt(i);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        int i2 = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 10);
        int i3 = parcelL.readInt();
        parcelL.recycle();
        return i3;
    }

    public final Bundle N(String str, String str2, Bundle bundle) {
        Parcel parcelK = K();
        parcelK.writeInt(9);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        int i = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle2;
    }

    public final Bundle O(String str, String str2, Bundle bundle) {
        Parcel parcelK = K();
        parcelK.writeInt(9);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        int i = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle2;
    }

    public final Bundle P(String str, String str2, String str3) {
        Parcel parcelK = K();
        parcelK.writeInt(3);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        parcelK.writeString(str3);
        parcelK.writeString(null);
        Parcel parcelL = L(parcelK, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle;
    }

    public final Bundle Q(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelK = K();
        parcelK.writeInt(i);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        parcelK.writeString(str3);
        parcelK.writeString(null);
        int i2 = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle2;
    }

    public final Bundle R(String str, String str2) {
        Parcel parcelK = K();
        parcelK.writeInt(3);
        parcelK.writeString(str);
        parcelK.writeString("inapp");
        parcelK.writeString(str2);
        Parcel parcelL = L(parcelK, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle;
    }

    public final Bundle S(int i, String str, String str2, Bundle bundle) {
        Parcel parcelK = K();
        parcelK.writeInt(i);
        parcelK.writeString(str);
        parcelK.writeString("inapp");
        parcelK.writeString(str2);
        int i2 = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle2;
    }

    public final Bundle T(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelK = K();
        parcelK.writeInt(i);
        parcelK.writeString(str);
        parcelK.writeString(str2);
        int i2 = p45.a;
        parcelK.writeInt(1);
        bundle.writeToParcel(parcelK, 0);
        parcelK.writeInt(1);
        bundle2.writeToParcel(parcelK, 0);
        Parcel parcelL = L(parcelK, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) p45.a(parcelL);
        parcelL.recycle();
        return bundle3;
    }
}
