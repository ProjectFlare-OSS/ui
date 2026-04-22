package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z05 extends o2 {
    public static final Parcelable.Creator<z05> CREATOR = new zp2(27);
    public final int f;
    public final Account g;
    public final int h;
    public final GoogleSignInAccount i;

    public z05(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f = i;
        this.g = account;
        this.h = i2;
        this.i = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.J(parcel, 1, 4);
        parcel.writeInt(this.f);
        rd.E(parcel, 2, this.g, i);
        rd.J(parcel, 3, 4);
        parcel.writeInt(this.h);
        rd.E(parcel, 4, this.i, i);
        rd.M(parcel, iL);
    }
}
