package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l65 implements ServiceConnection {
    public final vt a;
    public final s55 b;
    public final s55 c;
    public final int d;
    public final /* synthetic */ ut e;

    public l65(ut utVar, vt vtVar, int i) {
        this.e = utVar;
        rd rdVar = utVar.D;
        this.b = new s55(rdVar);
        this.c = new s55(rdVar);
        this.a = vtVar;
        this.d = i;
    }

    public final Long a(boolean z) {
        ut utVar = this.e;
        try {
            if (z) {
                synchronized (utVar.a) {
                    try {
                        s55 s55Var = this.b;
                        if (!s55Var.b) {
                            return null;
                        }
                        long jI = s55Var.a.I();
                        if (!s55Var.b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        s55Var.b = false;
                        long j = (jI - s55Var.d) + s55Var.c;
                        s55Var.c = j;
                        return Long.valueOf(j / 1000000);
                    } finally {
                    }
                }
            }
            synchronized (utVar.a) {
                try {
                    s55 s55Var2 = this.c;
                    if (!s55Var2.b) {
                        return null;
                    }
                    long jI2 = s55Var2.a.I();
                    if (!s55Var2.b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    s55Var2.b = false;
                    long j2 = (jI2 - s55Var2.d) + s55Var2.c;
                    s55Var2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                } finally {
                }
            }
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Exception getting connection establishment duration.");
            return null;
        }
        z65.i("BillingClient", th, "Exception getting connection establishment duration.");
        return null;
    }

    public final void b(zt ztVar, int i, String str, boolean z) {
        try {
            ck5 ck5VarP = hk5.p();
            int i2 = ztVar.a;
            ck5VarP.c();
            hk5.o((hk5) ck5VarP.b, i2);
            String str2 = ztVar.c;
            ck5VarP.c();
            hk5.r((hk5) ck5VarP.b, str2);
            ck5VarP.c();
            hk5.u((hk5) ck5VarP.b, i);
            ck5VarP.c();
            hk5.s((hk5) ck5VarP.b);
            if (str != null) {
                ck5VarP.c();
                hk5.q((hk5) ck5VarP.b, str);
            }
            Long lA = a(z);
            ut utVar = this.e;
            if (!z) {
                um5 um5VarO = wm5.o();
                um5VarO.c();
                wm5.p((wm5) um5VarO.b, (hk5) ck5VarP.a());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    um5VarO.c();
                    wm5.q((wm5) um5VarO.b, jLongValue);
                }
                utVar.h.z((wm5) um5VarO.a());
                return;
            }
            gn5 gn5VarO = jn5.o();
            int i3 = this.d;
            gn5VarO.e(i3 > 0);
            gn5VarO.f(i3);
            gn5VarO.c();
            jn5.s((jn5) gn5VarO.b);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                gn5VarO.c();
                jn5.r((jn5) gn5VarO.b, jLongValue2);
            }
            mj5 mj5VarR = qj5.r();
            mj5VarR.e(ck5VarP);
            mj5VarR.c();
            qj5.q((qj5) mj5VarR.b, 6);
            mj5VarR.f(gn5VarO);
            utVar.t((qj5) mj5VarR.a());
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
    }

    public final void c(zt ztVar) {
        ut utVar = this.e;
        synchronized (utVar.a) {
            try {
                if (utVar.b == 3) {
                    return;
                }
                try {
                    this.a.e(ztVar);
                } catch (Throwable th) {
                    z65.i("BillingClient", th, "Exception while calling onBillingSetupFinished.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        boolean z2;
        z65.h("BillingClient", "Billing service died.");
        try {
            ut utVar = this.e;
            synchronized (utVar.a) {
                z = true;
                z2 = utVar.b == 1;
            }
            ps3 ps3Var = utVar.h;
            if (z2) {
                mj5 mj5VarR = qj5.r();
                mj5VarR.c();
                qj5.q((qj5) mj5VarR.b, 6);
                ck5 ck5VarP = hk5.p();
                ck5VarP.c();
                hk5.u((hk5) ck5VarP.b, 110);
                mj5VarR.e(ck5VarP);
                gn5 gn5VarO = jn5.o();
                int i = this.d;
                if (i <= 0) {
                    z = false;
                }
                gn5VarO.e(z);
                gn5VarO.f(i);
                mj5VarR.f(gn5VarO);
                ps3Var.t((qj5) mj5VarR.a());
            } else {
                ps3Var.y(nk5.o());
            }
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
        ut utVar2 = this.e;
        synchronized (utVar2.a) {
            if (utVar2.b != 3 && utVar2.b != 0) {
                utVar2.w(0);
                utVar2.y();
                try {
                    this.a.k();
                } catch (Throwable th2) {
                    z65.i("BillingClient", th2, "Exception while calling onBillingServiceDisconnected.");
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        g45 b45Var;
        z65.g("BillingClient", "Billing service connected.");
        ut utVar = this.e;
        synchronized (utVar.a) {
            try {
                if (utVar.b == 3) {
                    return;
                }
                int i = d45.b;
                if (iBinder == null) {
                    b45Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    b45Var = iInterfaceQueryLocalInterface instanceof g45 ? (g45) iInterfaceQueryLocalInterface : new b45(iBinder, "com.android.vending.billing.IInAppBillingService", 3);
                }
                utVar.i = b45Var;
                if (ut.i(new t92(1, this), 30000L, new wz4(5, this), utVar.o(), utVar.h()) == null) {
                    int i2 = this.d;
                    zt ztVarR = utVar.r();
                    utVar.v(25, i2, ztVarR);
                    c(ztVarR);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        boolean z2;
        z65.h("BillingClient", "Billing service disconnected.");
        try {
            ut utVar = this.e;
            synchronized (utVar.a) {
                z = true;
                z2 = utVar.b == 1;
            }
            ps3 ps3Var = utVar.h;
            if (z2) {
                mj5 mj5VarR = qj5.r();
                mj5VarR.c();
                qj5.q((qj5) mj5VarR.b, 6);
                ck5 ck5VarP = hk5.p();
                ck5VarP.c();
                hk5.u((hk5) ck5VarP.b, 109);
                mj5VarR.e(ck5VarP);
                gn5 gn5VarO = jn5.o();
                int i = this.d;
                if (i <= 0) {
                    z = false;
                }
                gn5VarO.e(z);
                gn5VarO.f(i);
                mj5VarR.f(gn5VarO);
                ps3Var.t((qj5) mj5VarR.a());
            } else {
                ps3Var.A(dn5.o());
            }
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Unable to log.");
        }
        ut utVar2 = this.e;
        synchronized (utVar2.a) {
            try {
                s55 s55Var = this.c;
                s55Var.c = 0L;
                s55Var.b = false;
                s55Var.a();
                if (utVar2.b == 3) {
                    return;
                }
                utVar2.w(0);
                try {
                    this.a.k();
                } catch (Throwable th2) {
                    z65.i("BillingClient", th2, "Exception while calling onBillingServiceDisconnected.");
                }
            } finally {
            }
        }
    }
}
