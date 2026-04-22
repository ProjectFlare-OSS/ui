package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class no3 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public static oo3 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = no3.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new oo3();
        }
        ls2 ls2VarK = sn3.b.k();
        for (int i2 = 0; i2 < i; i2++) {
            ls2VarK.add(parcel.readValue(classLoader));
        }
        return new oo3(ls2VarK.c());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                return new jv(parcel, null);
            case 2:
                return new re0(parcel, null);
            case 3:
                return new v61(parcel, null);
            case 4:
                return new h33(parcel, null);
            case 5:
                return new jl3(parcel, null);
            default:
                return new x04(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new oo3[i];
            case 1:
                return new jv[i];
            case 2:
                return new re0[i];
            case 3:
                return new v61[i];
            case 4:
                return new h33[i];
            case 5:
                return new jl3[i];
            default:
                return new x04[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                return new jv(parcel, classLoader);
            case 2:
                return new re0(parcel, classLoader);
            case 3:
                return new v61(parcel, classLoader);
            case 4:
                return new h33(parcel, classLoader);
            case 5:
                return new jl3(parcel, classLoader);
            default:
                return new x04(parcel, classLoader);
        }
    }
}
