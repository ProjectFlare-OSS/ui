package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bq2 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ bq2(int i) {
        this.a = i;
    }

    public static cq2 a(Parcel parcel, ClassLoader classLoader) {
        lo3 lo3Var;
        if (classLoader == null) {
            classLoader = bq2.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            lo3Var = tx.A;
        } else if (i == 1) {
            lo3Var = ke1.s;
        } else {
            if (i != 2) {
                xw.p(pk4.l(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            lo3Var = ju0.p;
        }
        return new cq2(value, lo3Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return v.b;
                }
                xw.p("superState must be null");
                return null;
            case 2:
                return new l20(parcel, null);
            case 3:
                return new fy0(parcel, null);
            case 4:
                return new p42(parcel, null);
            case 5:
                return new ve3(parcel, null);
            case 6:
                return new iy3(parcel, null);
            default:
                kb4 kb4Var = new kb4(parcel, null);
                kb4Var.a = parcel.readInt();
                kb4Var.b = parcel.readInt();
                kb4Var.c = parcel.readParcelable(null);
                return kb4Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cq2[i];
            case 1:
                return new v[i];
            case 2:
                return new l20[i];
            case 3:
                return new fy0[i];
            case 4:
                return new p42[i];
            case 5:
                return new ve3[i];
            case 6:
                return new iy3[i];
            default:
                return new kb4[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return v.b;
                }
                xw.p("superState must be null");
                return null;
            case 2:
                return new l20(parcel, classLoader);
            case 3:
                return new fy0(parcel, classLoader);
            case 4:
                return new p42(parcel, classLoader);
            case 5:
                return new ve3(parcel, classLoader);
            case 6:
                return new iy3(parcel, classLoader);
            default:
                kb4 kb4Var = new kb4(parcel, classLoader);
                kb4Var.a = parcel.readInt();
                kb4Var.b = parcel.readInt();
                kb4Var.c = parcel.readParcelable(classLoader);
                return kb4Var;
        }
    }
}
