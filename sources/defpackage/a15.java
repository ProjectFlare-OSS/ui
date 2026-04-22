package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a15 extends o2 {
    public static final Parcelable.Creator<a15> CREATOR = new zp2(28);
    public final int f;
    public final IBinder g;
    public final pb0 h;
    public final boolean i;
    public final boolean j;

    public a15(int i, IBinder iBinder, pb0 pb0Var, boolean z, boolean z2) {
        this.f = i;
        this.g = iBinder;
        this.h = pb0Var;
        this.i = z;
        this.j = z2;
    }

    public final boolean equals(Object obj) {
        Object vx5Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a15)) {
            return false;
        }
        a15 a15Var = (a15) obj;
        if (!this.h.equals(a15Var.h)) {
            return false;
        }
        Object vx5Var2 = null;
        IBinder iBinder = this.g;
        if (iBinder == null) {
            vx5Var = null;
        } else {
            int i = g4.b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            vx5Var = iInterfaceQueryLocalInterface instanceof lh1 ? (lh1) iInterfaceQueryLocalInterface : new vx5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
        }
        IBinder iBinder2 = a15Var.g;
        if (iBinder2 != null) {
            int i2 = g4.b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            vx5Var2 = iInterfaceQueryLocalInterface2 instanceof lh1 ? (lh1) iInterfaceQueryLocalInterface2 : new vx5(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 2);
        }
        return mk5.A(vx5Var, vx5Var2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.D(parcel, 2, this.g);
        rd.E(parcel, 3, this.h, i);
        rd.J(parcel, 4, 4);
        parcel.writeInt(this.i ? 1 : 0);
        rd.J(parcel, 5, 4);
        parcel.writeInt(this.j ? 1 : 0);
        rd.M(parcel, iL);
    }
}
