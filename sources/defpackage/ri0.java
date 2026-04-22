package defpackage;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ri0 extends Binder implements nh1 {
    public final Handler a;
    public final /* synthetic */ ki0 b;

    public ri0(ki0 ki0Var) {
        this.b = ki0Var;
        attachInterface(this, nh1.jo);
        this.a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = nh1.jo;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.a;
        ki0 ki0Var = this.b;
        switch (i) {
            case 2:
                int i3 = parcel.readInt();
                Bundle bundle = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new rj(this, i3, bundle, 2));
                    return true;
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new mi0(this, string, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new ni0(this, bundle3, 0));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String string2 = parcel.readString();
                Bundle bundle4 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new mi0(this, string2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int i4 = parcel.readInt();
                Uri uri = (Uri) jg0.d(parcel, Uri.CREATOR);
                boolean z = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new oi0(this, i4, uri, z, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle bundleExtraCallbackWithResult = ki0Var == null ? null : ki0Var.extraCallbackWithResult(parcel.readString(), (Bundle) jg0.d(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (bundleExtraCallbackWithResult == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundleExtraCallbackWithResult.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                Bundle bundle6 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new pi0(this, i5, i6, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new li0(this, bundle7, 1));
                    return true;
                }
                return true;
            case 10:
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                Bundle bundle8 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new qi0(this, i7, i8, i9, i10, i11, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new ni0(this, bundle9, 1));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) jg0.d(parcel, Bundle.CREATOR);
                if (ki0Var != null) {
                    handler.post(new li0(this, bundle10, 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
