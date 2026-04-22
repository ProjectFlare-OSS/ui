package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra1 extends o2 {
    public static final Parcelable.Creator<ra1> CREATOR = new e15(18);
    public static final Scope[] t = new Scope[0];
    public static final fz0[] u = new fz0[0];
    public final int f;
    public final int g;
    public final int h;
    public String i;
    public IBinder j;
    public Scope[] k;
    public Bundle l;
    public Account m;
    public fz0[] n;
    public fz0[] o;
    public final boolean p;
    public final int q;
    public boolean r;
    public final String s;

    public ra1(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, fz0[] fz0VarArr, fz0[] fz0VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? t : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        fz0[] fz0VarArr3 = u;
        fz0[] fz0VarArr4 = fz0VarArr == null ? fz0VarArr3 : fz0VarArr;
        fz0VarArr3 = fz0VarArr2 != null ? fz0VarArr2 : fz0VarArr3;
        this.f = i;
        this.g = i2;
        this.h = i3;
        if ("com.google.android.gms".equals(str)) {
            this.i = "com.google.android.gms";
        } else {
            this.i = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = g4.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                lh1 vx5Var = iInterfaceQueryLocalInterface instanceof lh1 ? (lh1) iInterfaceQueryLocalInterface : new vx5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        vx5 vx5Var2 = (vx5) vx5Var;
                        Parcel parcelF = vx5Var2.F(vx5Var2.H(), 2);
                        Account account3 = (Account) x65.a(parcelF, Account.CREATOR);
                        parcelF.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.j = iBinder;
            account2 = account;
        }
        this.m = account2;
        this.k = scopeArr2;
        this.l = bundle2;
        this.n = fz0VarArr4;
        this.o = fz0VarArr3;
        this.p = z;
        this.q = i4;
        this.r = z2;
        this.s = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        e15.a(this, parcel, i);
    }
}
