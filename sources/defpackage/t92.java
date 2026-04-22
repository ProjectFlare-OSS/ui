package defpackage;

import ads_mobile_sdk.ib;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t92 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public t92(dk5 dk5Var, p55 p55Var, String str) {
        this.a = 3;
        this.b = dk5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        g45 g45Var;
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                jm jmVar = (jm) this.b;
                jmVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    jmVar.e.d();
                    Binder.flushPendingCommands();
                    return null;
                } finally {
                }
            case 1:
                l65 l65Var = (l65) this.b;
                ut utVar = l65Var.e;
                synchronized (utVar.a) {
                    try {
                        if (utVar.b != 3) {
                            boolean z2 = utVar.b == 1;
                            if (TextUtils.isEmpty(null)) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("accountName", null);
                                z65.b(utVar.c, utVar.d, bundle, utVar.C.longValue());
                            }
                            synchronized (utVar.a) {
                                g45Var = utVar.i;
                                break;
                            }
                            ut utVar2 = l65Var.e;
                            if (g45Var == null) {
                                utVar2.w(0);
                                int i2 = l65Var.d;
                                zt ztVar = r95.j;
                                utVar2.v(ib.h1, i2, ztVar);
                                l65Var.c(ztVar);
                            } else {
                                String packageName = utVar2.g.getPackageName();
                                int i3 = 27;
                                int iM = 3;
                                int i4 = 27;
                                while (true) {
                                    if (i4 >= 3) {
                                        try {
                                            z65.g("BillingClient", "trying subs apiVersion: " + i4);
                                            if (bundle == null) {
                                                b45 b45Var = (b45) g45Var;
                                                Parcel parcelK = b45Var.K();
                                                parcelK.writeInt(i4);
                                                parcelK.writeString(packageName);
                                                parcelK.writeString("subs");
                                                Parcel parcelL = b45Var.L(parcelK, 1);
                                                int i5 = parcelL.readInt();
                                                parcelL.recycle();
                                                iM = i5;
                                            } else {
                                                iM = ((b45) g45Var).M(i4, packageName, "subs", bundle);
                                            }
                                            if (iM == 0) {
                                                z65.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            } else {
                                                i4--;
                                            }
                                        } catch (Exception e) {
                                            z65.i("BillingClient", e, "Exception while checking if billing is supported; try to reconnect");
                                            boolean z3 = e instanceof DeadObjectException;
                                            int i6 = z3 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                            String strA = nm4.c(i6, 42) ? v85.a(e) : null;
                                            l65Var.e.w(0);
                                            l65Var.b(z3 ? r95.j : r95.h, i6, strA, z2);
                                            l65Var.c(z3 ? r95.j : r95.h);
                                        }
                                    } else {
                                        i4 = 0;
                                    }
                                }
                                utVar2.k = i4 >= 3;
                                if (i4 < 3) {
                                    z65.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                    i = 9;
                                } else {
                                    i = 1;
                                }
                                while (true) {
                                    if (i3 >= 3) {
                                        z65.g("BillingClient", "trying inapp apiVersion: " + i3);
                                        if (bundle == null) {
                                            b45 b45Var2 = (b45) g45Var;
                                            Parcel parcelK2 = b45Var2.K();
                                            parcelK2.writeInt(i3);
                                            parcelK2.writeString(packageName);
                                            parcelK2.writeString("inapp");
                                            Parcel parcelL2 = b45Var2.L(parcelK2, 1);
                                            int i7 = parcelL2.readInt();
                                            parcelL2.recycle();
                                            iM = i7;
                                        } else {
                                            iM = ((b45) g45Var).M(i3, packageName, "inapp", bundle);
                                        }
                                        if (iM == 0) {
                                            utVar2.l = i3;
                                            z65.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        } else {
                                            i3--;
                                        }
                                    }
                                }
                                int i8 = utVar2.l;
                                utVar2.l = i8;
                                utVar2.w = i8 >= 26;
                                utVar2.v = i8 >= 24;
                                utVar2.u = i8 >= 21;
                                utVar2.t = i8 >= 20;
                                utVar2.s = i8 >= 19;
                                utVar2.r = i8 >= 17;
                                utVar2.q = i8 >= 16;
                                utVar2.p = i8 >= 15;
                                utVar2.o = i8 >= 14;
                                utVar2.n = i8 >= 9;
                                utVar2.m = i8 >= 6;
                                if (i8 < 3) {
                                    z65.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                    i = 36;
                                }
                                ut.n(utVar2, iM);
                                if (iM != 0) {
                                    zt ztVar2 = r95.b;
                                    l65Var.b(ztVar2, i, null, z2);
                                    l65Var.c(ztVar2);
                                } else {
                                    try {
                                        Long lA = l65Var.a(z2);
                                        if (z2) {
                                            tj5 tj5VarP = bk5.p();
                                            tj5VarP.c();
                                            bk5.o((bk5) tj5VarP.b, 6);
                                            gn5 gn5VarO = jn5.o();
                                            int i9 = l65Var.d;
                                            if (i9 <= 0) {
                                                z = false;
                                            }
                                            gn5VarO.e(z);
                                            gn5VarO.f(i9);
                                            gn5VarO.c();
                                            jn5.s((jn5) gn5VarO.b);
                                            if (lA != null) {
                                                long jLongValue = lA.longValue();
                                                gn5VarO.c();
                                                jn5.r((jn5) gn5VarO.b, jLongValue);
                                            }
                                            ut utVar3 = l65Var.e;
                                            tj5VarP.c();
                                            bk5.t((bk5) tj5VarP.b, (jn5) gn5VarO.a());
                                            utVar3.u((bk5) tj5VarP.a());
                                        } else {
                                            um5 um5VarO = wm5.o();
                                            ck5 ck5VarP = hk5.p();
                                            ck5VarP.c();
                                            hk5.o((hk5) ck5VarP.b, 0);
                                            ck5VarP.c();
                                            hk5.s((hk5) ck5VarP.b);
                                            um5VarO.c();
                                            wm5.p((wm5) um5VarO.b, (hk5) ck5VarP.a());
                                            if (lA != null) {
                                                long jLongValue2 = lA.longValue();
                                                um5VarO.c();
                                                wm5.q((wm5) um5VarO.b, jLongValue2);
                                            }
                                            l65Var.e.h.z((wm5) um5VarO.a());
                                        }
                                    } catch (Throwable th) {
                                        z65.i("BillingClient", th, "Unable to log.");
                                    }
                                    l65Var.c(r95.i);
                                }
                            }
                        }
                    } finally {
                    }
                }
                return null;
            case 2:
                return new zl5(((ph5) this.b).l);
            default:
                dk5 dk5Var = (dk5) this.b;
                dk5Var.a.B();
                xf5 xf5Var = dk5Var.a.h;
                ut5.T(xf5Var);
                xf5Var.p();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ t92(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
