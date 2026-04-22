package defpackage;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uz4 extends Binder implements IInterface {
    public final /* synthetic */ int a;

    public uz4(String str, int i) {
        this.a = i;
        switch (i) {
            case 4:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public abstract boolean F(int i, Parcel parcel, Parcel parcel2);

    public boolean G(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.a;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean zOnTransact;
        int i3 = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                h05 h05Var = (h05) this;
                switch (i) {
                    case 3:
                        d05.b(parcel);
                        break;
                    case 4:
                        d05.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        d05.b(parcel);
                        break;
                    case 7:
                        d05.b(parcel);
                        break;
                    case 8:
                        t05 t05Var = (t05) d05.a(parcel, t05.CREATOR);
                        d05.b(parcel);
                        h05Var.c.post(new q85(14, h05Var, t05Var, objArr == true ? 1 : 0));
                        break;
                    case 9:
                        d05.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return F(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    zOnTransact = false;
                }
                if (!zOnTransact) {
                    l85 l85Var = (l85) this;
                    if (i != 1) {
                        return false;
                    }
                    int i4 = parcel.readInt();
                    int i5 = p45.a;
                    int iDataAvail = parcel.dataAvail();
                    if (iDataAvail > 0) {
                        throw new BadParcelableException(pk4.k(iDataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    l85Var.b.a(Integer.valueOf(i4));
                }
                return true;
            case 3:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                cg5 cg5Var = (cg5) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i6 = s65.a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail2 = parcel.dataAvail();
                if (iDataAvail2 > 0) {
                    throw new BadParcelableException(pk4.k(iDataAvail2, "Parcel data not fully consumed, unread size: "));
                }
                ux5 ux5Var = cg5Var.d.a;
                if (ux5Var != null) {
                    hx3 hx3Var = cg5Var.c;
                    synchronized (ux5Var.f) {
                        ux5Var.e.remove(hx3Var);
                        break;
                    }
                    ux5Var.a().post(new nq5(i3, ux5Var));
                }
                cg5Var.b.a("onGetLaunchReviewFlowInfo", new Object[0]);
                cg5Var.c.c(new h25((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
                return true;
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return G(i, parcel, parcel2);
        }
    }
}
