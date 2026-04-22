package defpackage;

import ads_mobile_sdk.ib;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c15 extends uz4 implements IInterface {
    public c15() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 1);
    }

    @Override // defpackage.uz4
    public final boolean F(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case ib.T0 /* 101 */:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) h15.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) h15.a(parcel, Status.CREATOR);
                h15.b(parcel);
                H(googleSignInAccount, status);
                break;
            case ib.U0 /* 102 */:
                Status status2 = (Status) h15.a(parcel, Status.CREATOR);
                h15.b(parcel);
                I(status2);
                break;
            case ib.K0 /* 103 */:
                Status status3 = (Status) h15.a(parcel, Status.CREATOR);
                h15.b(parcel);
                J(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public void H(GoogleSignInAccount googleSignInAccount, Status status) {
        throw new UnsupportedOperationException();
    }

    public void I(Status status) {
        throw new UnsupportedOperationException();
    }

    public void J(Status status) {
        throw new UnsupportedOperationException();
    }
}
