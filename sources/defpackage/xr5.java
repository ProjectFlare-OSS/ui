package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xr5 {
    public static final e95 a;
    public static final e95 b;
    public static volatile v25 c;
    public static final Object d;
    public static Context e;

    static {
        new e95(zj5.J("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new e95(zj5.J("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new e95(zj5.J("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new e95(zj5.J("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        a = new e95(zj5.J("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        b = new e95(zj5.J("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        d = new Object();
    }

    public static void a() {
        v25 s25Var;
        if (c != null) {
            return;
        }
        n95.j(e);
        synchronized (d) {
            try {
                if (c == null) {
                    IBinder iBinderB = qs0.c(e, qs0.e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = u25.b;
                    if (iBinderB == null) {
                        s25Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        s25Var = iInterfaceQueryLocalInterface instanceof v25 ? (v25) iInterfaceQueryLocalInterface : new s25(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 2);
                    }
                    c = s25Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static rl5 b(String str, cm5 cm5Var, boolean z, boolean z2) {
        try {
            a();
            n95.j(e);
            try {
                v25 v25Var = c;
                zg2 zg2Var = new zg2(e.getPackageManager());
                s25 s25Var = (s25) v25Var;
                Parcel parcelH = s25Var.H();
                int i = x65.a;
                boolean z3 = true;
                parcelH.writeInt(1);
                int iL = rd.L(parcelH, 20293);
                rd.F(parcelH, 1, str);
                rd.D(parcelH, 2, cm5Var);
                rd.J(parcelH, 3, 4);
                parcelH.writeInt(z ? 1 : 0);
                rd.J(parcelH, 4, 4);
                parcelH.writeInt(z2 ? 1 : 0);
                rd.M(parcelH, iL);
                x65.b(parcelH, zg2Var);
                Parcel parcelF = s25Var.F(parcelH, 5);
                if (parcelF.readInt() == 0) {
                    z3 = false;
                }
                parcelF.recycle();
                return z3 ? rl5.f : new gy5(new tn5(z, str, cm5Var));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return rl5.i("module call", e2);
            }
        } catch (ms0 e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return rl5.i("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
