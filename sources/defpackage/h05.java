package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h05 extends uz4 implements ob1, pb1 {
    public static final pz4 i = j05.a;
    public final Context b;
    public final Handler c;
    public final pz4 d;
    public final Set e;
    public final q7 f;
    public kl3 g;
    public nv1 h;

    public h05(Context context, i43 i43Var, q7 q7Var) {
        super(0);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.b = context;
        this.c = i43Var;
        this.f = q7Var;
        this.e = (Set) q7Var.a;
        this.d = i;
    }

    @Override // defpackage.pb1
    public final void onConnectionFailed(pb0 pb0Var) {
        this.h.c(pb0Var);
    }

    @Override // defpackage.ob1
    public final void onConnectionSuspended(int i2) {
        nv1 nv1Var = this.h;
        xz4 xz4Var = (xz4) ((qb1) nv1Var.f).j.get((oh) nv1Var.c);
        if (xz4Var != null) {
            if (xz4Var.i) {
                xz4Var.m(new pb0(17, null, null));
            } else {
                xz4Var.onConnectionSuspended(i2);
            }
        }
    }

    @Override // defpackage.ob1
    public final void u() {
        kl3 kl3Var = this.g;
        kl3Var.getClass();
        boolean z = false;
        try {
            kl3Var.d.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? qr3.a(kl3Var.getContext()).b() : null;
            Integer num = kl3Var.f;
            n95.j(num);
            z05 z05Var = new z05(2, account, num.intValue(), googleSignInAccountB);
            m05 m05Var = (m05) kl3Var.getService();
            m05Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(m05Var.c);
            int i2 = d05.a;
            parcelObtain.writeInt(1);
            int iL = rd.L(parcelObtain, 20293);
            rd.J(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            rd.E(parcelObtain, 2, z05Var, 0);
            rd.M(parcelObtain, iL);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                m05Var.b.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.c.post(new q85(14, this, new t05(1, new pb0(8, null, null), null), z));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
