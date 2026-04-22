package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vr5 extends Binder implements IInterface {
    public final /* synthetic */ hx3 a;

    public vr5(hx3 hx3Var) {
        this.a = hx3Var;
        attachInterface(this, "com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        int i3 = w65.a;
        Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
        a75 a75VarCreateFromParcel = parcel.readInt() == 0 ? null : a75.CREATOR.createFromParcel(parcel);
        yk ykVar = a75VarCreateFromParcel != null ? new yk(a75VarCreateFromParcel.f, a75VarCreateFromParcel.g) : null;
        int i4 = statusCreateFromParcel.f;
        hx3 hx3Var = this.a;
        if (i4 <= 0) {
            hx3Var.a(ykVar);
            return true;
        }
        hx3Var.a.o(jw.n(statusCreateFromParcel));
        return true;
    }
}
