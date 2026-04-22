package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dk5 extends u55 implements yd5 {
    public final ut5 a;
    public Boolean b;
    public String c;

    public dk5(ut5 ut5Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        n95.j(ut5Var);
        this.a = ut5Var;
        this.c = null;
    }

    @Override // defpackage.yd5
    public final void A(aw5 aw5Var) {
        String str = aw5Var.f;
        n95.g(str);
        H(str, false);
        I(new oi5(this, aw5Var, 1));
    }

    @Override // defpackage.yd5
    public final void C(aw5 aw5Var, ts5 ts5Var, ke5 ke5Var) {
        G(aw5Var);
        String str = aw5Var.f;
        n95.j(str);
        this.a.b().y(new g00(this, str, ts5Var, ke5Var, 2, false));
    }

    @Override // defpackage.yd5
    public final byte[] D(String str, p55 p55Var) {
        n95.g(str);
        n95.j(p55Var);
        H(str, true);
        ut5 ut5Var = this.a;
        sb0 sb0Var = ut5Var.a().n;
        ji5 ji5Var = ut5Var.l;
        we5 we5Var = ji5Var.j;
        String str2 = p55Var.f;
        sb0Var.c(we5Var.a(str2), "Log and bundle. event");
        ut5Var.f().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) ut5Var.b().x(new t92(this, p55Var, str)).get();
            if (bArr == null) {
                ut5Var.a().g.c(if5.x(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ut5Var.f().getClass();
            ut5Var.a().n.e("Log and bundle processed. event, size, time_ms", ji5Var.j.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            ut5Var.a().g.e("Failed to log and bundle. appId, event, error", if5.x(str), ji5Var.j.a(str2), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            ut5Var.a().g.e("Failed to log and bundle. appId, event, error", if5.x(str), ji5Var.j.a(str2), e);
            return null;
        }
    }

    @Override // defpackage.yd5
    public final void E(aw5 aw5Var, f35 f35Var) {
        G(aw5Var);
        I(new rc0(this, aw5Var, f35Var, 20));
    }

    public final void F(Runnable runnable) {
        ut5 ut5Var = this.a;
        if (ut5Var.b().v()) {
            runnable.run();
        } else {
            ut5Var.b().A(runnable);
        }
    }

    public final void G(aw5 aw5Var) {
        n95.j(aw5Var);
        String str = aw5Var.f;
        n95.g(str);
        H(str, false);
        this.a.j0().t(aw5Var.g);
    }

    public final void H(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ut5 ut5Var = this.a;
        if (zIsEmpty) {
            ut5Var.a().g.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.b == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.c) && !wx4.I(ut5Var.l.a, Binder.getCallingUid()) && !yb1.a(ut5Var.l.a).b(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    this.b = Boolean.valueOf(z2);
                }
                if (this.b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                ut5Var.a().g.c(if5.x(str), "Measurement Service called with invalid calling package. appId");
                throw e;
            }
        }
        if (this.c == null) {
            Context context = ut5Var.l.a;
            int callingUid = Binder.getCallingUid();
            int i = tb1.e;
            if (wx4.S(callingUid, context, str)) {
                this.c = str;
            }
        }
        if (str.equals(this.c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void I(Runnable runnable) {
        ut5 ut5Var = this.a;
        if (ut5Var.b().v()) {
            runnable.run();
        } else {
            ut5Var.b().y(runnable);
        }
    }

    @Override // defpackage.yd5
    public final List b(String str, String str2, String str3, boolean z) {
        H(str, true);
        ut5 ut5Var = this.a;
        try {
            List<du5> list = (List) ut5Var.b().w(new aj5(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (du5 du5Var : list) {
                if (z || !iu5.N(du5Var.c)) {
                    arrayList.add(new bu5(du5Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            ut5Var.a().g.d(if5.x(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            ut5Var.a().g.d(if5.x(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.yd5
    public final void d(aw5 aw5Var) {
        n95.g(aw5Var.f);
        n95.j(aw5Var.x);
        F(new qi5(this, aw5Var, 3));
    }

    @Override // defpackage.yd5
    public final List e(String str, String str2, boolean z, aw5 aw5Var) {
        G(aw5Var);
        String str3 = aw5Var.f;
        n95.j(str3);
        ut5 ut5Var = this.a;
        try {
            List<du5> list = (List) ut5Var.b().w(new aj5(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (du5 du5Var : list) {
                if (z || !iu5.N(du5Var.c)) {
                    arrayList.add(new bu5(du5Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            ut5Var.a().g.d(if5.x(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            ut5Var.a().g.d(if5.x(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.yd5
    public final void g(aw5 aw5Var) {
        G(aw5Var);
        I(new qi5(this, aw5Var, 1));
    }

    @Override // defpackage.yd5
    public final void h(aw5 aw5Var) {
        n95.g(aw5Var.f);
        n95.j(aw5Var.x);
        F(new oi5(this, aw5Var, 2));
    }

    @Override // defpackage.yd5
    public final void i(bu5 bu5Var, aw5 aw5Var) {
        n95.j(bu5Var);
        G(aw5Var);
        I(new rc0(19, this, bu5Var, aw5Var, false));
    }

    @Override // defpackage.yd5
    public final void j(long j, String str, String str2, String str3) {
        I(new ui5(this, str2, str3, str, j, 0));
    }

    @Override // defpackage.yd5
    public final List l(String str, String str2, String str3) {
        H(str, true);
        ut5 ut5Var = this.a;
        try {
            return (List) ut5Var.b().w(new aj5(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            ut5Var.a().g.c(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.yd5
    public final e45 m(aw5 aw5Var) {
        G(aw5Var);
        String str = aw5Var.f;
        n95.g(str);
        ut5 ut5Var = this.a;
        try {
            return (e45) ut5Var.b().x(new v55(this, aw5Var, 2)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            ut5Var.a().g.d(if5.x(str), e, "Failed to get consent. appId");
            return new e45(null);
        }
    }

    @Override // defpackage.yd5
    public final void n(aw5 aw5Var) {
        G(aw5Var);
        I(new oi5(this, aw5Var, 0));
    }

    @Override // defpackage.yd5
    public final void o(aw5 aw5Var, Bundle bundle, ee5 ee5Var) {
        G(aw5Var);
        String str = aw5Var.f;
        n95.j(str);
        this.a.b().y(new fg4(this, aw5Var, bundle, ee5Var, str, 1, false));
    }

    @Override // defpackage.yd5
    public final List p(String str, String str2, aw5 aw5Var) {
        G(aw5Var);
        String str3 = aw5Var.f;
        n95.j(str3);
        ut5 ut5Var = this.a;
        try {
            return (List) ut5Var.b().w(new aj5(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            ut5Var.a().g.c(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.yd5
    public final void q(p55 p55Var, aw5 aw5Var) {
        n95.j(p55Var);
        G(aw5Var);
        I(new rc0(17, this, p55Var, aw5Var, false));
    }

    @Override // defpackage.yd5
    public final void r(aw5 aw5Var) {
        G(aw5Var);
        I(new qi5(this, aw5Var, 0));
    }

    @Override // defpackage.yd5
    public final void t(aw5 aw5Var) {
        n95.g(aw5Var.f);
        n95.j(aw5Var.x);
        F(new qi5(this, aw5Var, 2));
    }

    @Override // defpackage.u55
    public final boolean u(int i, Parcel parcel, Parcel parcel2) {
        List list;
        ut5 ut5Var = this.a;
        ArrayList arrayList = null;
        ee5 ce5Var = null;
        ke5 ge5Var = null;
        int i2 = 1;
        switch (i) {
            case 1:
                p55 p55Var = (p55) x55.a(parcel, p55.CREATOR);
                aw5 aw5Var = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                q(p55Var, aw5Var);
                parcel2.writeNoException();
                return true;
            case 2:
                bu5 bu5Var = (bu5) x55.a(parcel, bu5.CREATOR);
                aw5 aw5Var2 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                i(bu5Var, aw5Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                aw5 aw5Var3 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                n(aw5Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                p55 p55Var2 = (p55) x55.a(parcel, p55.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                x55.d(parcel);
                n95.j(p55Var2);
                n95.g(string);
                H(string, true);
                I(new rc0(18, this, p55Var2, string, false));
                parcel2.writeNoException();
                return true;
            case 6:
                aw5 aw5Var4 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                g(aw5Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                aw5 aw5Var5 = (aw5) x55.a(parcel, aw5.CREATOR);
                z = parcel.readInt() != 0;
                x55.d(parcel);
                G(aw5Var5);
                String str = aw5Var5.f;
                n95.j(str);
                try {
                    List<du5> list2 = (List) ut5Var.b().w(new v55(this, str, i2)).get();
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (du5 du5Var : list2) {
                        if (z || !iu5.N(du5Var.c)) {
                            arrayList2.add(new bu5(du5Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e) {
                    e = e;
                    ut5Var.a().g.d(if5.x(str), e, "Failed to get user properties. appId");
                } catch (ExecutionException e2) {
                    e = e2;
                    ut5Var.a().g.d(if5.x(str), e, "Failed to get user properties. appId");
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                p55 p55Var3 = (p55) x55.a(parcel, p55.CREATOR);
                String string2 = parcel.readString();
                x55.d(parcel);
                byte[] bArrD = D(string2, p55Var3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrD);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                x55.d(parcel);
                j(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                aw5 aw5Var6 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                String strW = w(aw5Var6);
                parcel2.writeNoException();
                parcel2.writeString(strW);
                return true;
            case 12:
                n35 n35Var = (n35) x55.a(parcel, n35.CREATOR);
                aw5 aw5Var7 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                v(n35Var, aw5Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                n35 n35Var2 = (n35) x55.a(parcel, n35.CREATOR);
                x55.d(parcel);
                n95.j(n35Var2);
                n95.j(n35Var2.h);
                n95.g(n35Var2.f);
                H(n35Var2.f, true);
                I(new t91(22, this, new n35(n35Var2), z));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = x55.a;
                boolean z = parcel.readInt() != 0;
                aw5 aw5Var8 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                List listE = e(string6, string7, z, aw5Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listE);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = x55.a;
                boolean z2 = parcel.readInt() != 0;
                x55.d(parcel);
                List listB = b(string8, string9, string10, z2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listB);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                aw5 aw5Var9 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                List listP = p(string11, string12, aw5Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listP);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                x55.d(parcel);
                List listL = l(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listL);
                return true;
            case 18:
                aw5 aw5Var10 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                A(aw5Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) x55.a(parcel, Bundle.CREATOR);
                aw5 aw5Var11 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                y(bundle, aw5Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                aw5 aw5Var12 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                t(aw5Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                aw5 aw5Var13 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                e45 e45VarM = m(aw5Var13);
                parcel2.writeNoException();
                if (e45VarM == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                e45VarM.writeToParcel(parcel2, 1);
                return true;
            case 24:
                aw5 aw5Var14 = (aw5) x55.a(parcel, aw5.CREATOR);
                Bundle bundle2 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                x55.d(parcel);
                G(aw5Var14);
                String str2 = aw5Var14.f;
                n95.j(str2);
                if (!ut5Var.d0().z(null, nd5.Y0)) {
                    try {
                        list = (List) ut5Var.b().w(new oj5(this, aw5Var14, bundle2, i2)).get();
                    } catch (InterruptedException | ExecutionException e3) {
                        ut5Var.a().g.d(if5.x(str2), e3, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                } else {
                    try {
                        list = (List) ut5Var.b().x(new oj5(this, aw5Var14, bundle2, z ? 1 : 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e4) {
                        ut5Var.a().g.d(if5.x(str2), e4, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 25:
                aw5 aw5Var15 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                d(aw5Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                aw5 aw5Var16 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                h(aw5Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                aw5 aw5Var17 = (aw5) x55.a(parcel, aw5.CREATOR);
                x55.d(parcel);
                r(aw5Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                aw5 aw5Var18 = (aw5) x55.a(parcel, aw5.CREATOR);
                ts5 ts5Var = (ts5) x55.a(parcel, ts5.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    ge5Var = iInterfaceQueryLocalInterface instanceof ke5 ? (ke5) iInterfaceQueryLocalInterface : new ge5(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 4);
                }
                x55.d(parcel);
                C(aw5Var18, ts5Var, ge5Var);
                parcel2.writeNoException();
                return true;
            case 30:
                aw5 aw5Var19 = (aw5) x55.a(parcel, aw5.CREATOR);
                f35 f35Var = (f35) x55.a(parcel, f35.CREATOR);
                x55.d(parcel);
                E(aw5Var19, f35Var);
                parcel2.writeNoException();
                return true;
            case 31:
                aw5 aw5Var20 = (aw5) x55.a(parcel, aw5.CREATOR);
                Bundle bundle3 = (Bundle) x55.a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    ce5Var = iInterfaceQueryLocalInterface2 instanceof ee5 ? (ee5) iInterfaceQueryLocalInterface2 : new ce5(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 4);
                }
                x55.d(parcel);
                o(aw5Var20, bundle3, ce5Var);
                parcel2.writeNoException();
                return true;
        }
    }

    @Override // defpackage.yd5
    public final void v(n35 n35Var, aw5 aw5Var) {
        n95.j(n35Var);
        n95.j(n35Var.h);
        G(aw5Var);
        n35 n35Var2 = new n35(n35Var);
        n35Var2.f = aw5Var.f;
        I(new rc0(16, this, n35Var2, aw5Var, false));
    }

    @Override // defpackage.yd5
    public final String w(aw5 aw5Var) {
        G(aw5Var);
        ut5 ut5Var = this.a;
        try {
            return (String) ut5Var.b().w(new v55(ut5Var, aw5Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            ut5Var.a().g.d(if5.x(aw5Var.f), e, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // defpackage.yd5
    public final void y(Bundle bundle, aw5 aw5Var) {
        G(aw5Var);
        String str = aw5Var.f;
        n95.j(str);
        I(new g00(this, bundle, str, aw5Var, 4, false));
    }
}
