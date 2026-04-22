package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fg4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fg4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        yq5 yq5Var;
        yd5 yd5Var;
        iu5 iu5Var;
        yd5 yd5Var2;
        String str;
        switch (this.a) {
            case 0:
                try {
                    if (!(((bi3) this.b).a instanceof r0)) {
                        String string = ((UUID) this.c).toString();
                        int i = ((gg4) this.f).c.i(string);
                        if (i == 0 || s82.h(i)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((gg4) this.f).b.f(string, (h61) this.d);
                        ((Context) this.e).startService(hw3.a((Context) this.e, string, (h61) this.d));
                    }
                    ((bi3) this.b).j(null);
                    return;
                } catch (Throwable th) {
                    ((bi3) this.b).k(th);
                    return;
                }
            case 1:
                dk5 dk5Var = (dk5) this.b;
                aw5 aw5Var = (aw5) this.c;
                Bundle bundle = (Bundle) this.d;
                ee5 ee5Var = (ee5) this.e;
                String str2 = (String) this.f;
                ut5 ut5Var = dk5Var.a;
                ut5Var.B();
                try {
                    ee5Var.z(ut5Var.c0(bundle, aw5Var));
                    return;
                } catch (RemoteException e) {
                    ut5Var.a().g.d(str2, e, "Failed to return trigger URIs for app");
                    return;
                }
            case 2:
                AtomicReference atomicReference2 = (AtomicReference) this.b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            yq5Var = (yq5) this.f;
                            yd5Var = yq5Var.e;
                        } catch (RemoteException e2) {
                            if5 if5Var = ((ji5) ((yq5) this.f).b).f;
                            ji5.l(if5Var);
                            if5Var.g.e("(legacy) Failed to get conditional properties; remote exception", null, (String) this.c, e2);
                            ((AtomicReference) this.b).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.b;
                        }
                        if (yd5Var == null) {
                            if5 if5Var2 = ((ji5) yq5Var.b).f;
                            ji5.l(if5Var2);
                            if5Var2.g.e("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.c, (String) this.d);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(yd5Var.p((String) this.c, (String) this.d, (aw5) this.e));
                        } else {
                            atomicReference2.set(yd5Var.l(null, (String) this.c, (String) this.d));
                        }
                        yq5Var.C();
                        atomicReference = (AtomicReference) this.b;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th2) {
                        ((AtomicReference) this.b).notify();
                        throw th2;
                    }
                }
            case 3:
                m85 m85Var = (m85) this.e;
                String str3 = (String) this.c;
                String str4 = (String) this.b;
                yq5 yq5Var2 = (yq5) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        yd5Var2 = yq5Var2.e;
                    } catch (RemoteException e3) {
                        if5 if5Var3 = ((ji5) yq5Var2.b).f;
                        ji5.l(if5Var3);
                        if5Var3.g.e("Failed to get conditional properties; remote exception", str4, str3, e3);
                    }
                    if (yd5Var2 != null) {
                        arrayList = iu5.e0(yd5Var2.p(str4, str3, (aw5) this.d));
                        yq5Var2.C();
                        iu5Var = ((ji5) yq5Var2.b).i;
                        ji5.j(iu5Var);
                        iu5Var.d0(m85Var, arrayList);
                        return;
                    }
                    ji5 ji5Var = (ji5) yq5Var2.b;
                    if5 if5Var4 = ji5Var.f;
                    ji5.l(if5Var4);
                    if5Var4.g.d(str4, str3, "Failed to get conditional properties; not connected to service");
                    iu5Var = ji5Var.i;
                    ji5.j(iu5Var);
                    iu5Var.d0(m85Var, arrayList);
                    return;
                } catch (Throwable th3) {
                    iu5 iu5Var2 = ((ji5) yq5Var2.b).i;
                    ji5.j(iu5Var2);
                    iu5Var2.d0(m85Var, arrayList);
                    throw th3;
                }
            default:
                l35 l35Var = (l35) this.b;
                Activity activity = (Activity) this.c;
                ul5 ul5Var = (ul5) this.d;
                h7 h7Var = (h7) this.e;
                g7 g7Var = (g7) this.f;
                try {
                    Log.i("UserMessagingPlatform", "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"" + k85.G((Application) l35Var.a) + "\") to set this as a debug device.");
                    yt ytVarJ = ((k24) l35Var.g).j(l35Var.u(((ol5) l35Var.f).e(activity, ul5Var)));
                    j45 j45Var = (j45) l35Var.d;
                    j45Var.b.edit().putInt("consent_status", ytVarJ.a).commit();
                    int i2 = ytVarJ.b;
                    SharedPreferences.Editor editorEdit = j45Var.b.edit();
                    if (i2 == 1) {
                        str = "UNKNOWN";
                    } else if (i2 == 2) {
                        str = "NOT_REQUIRED";
                    } else {
                        if (i2 != 3) {
                            throw null;
                        }
                        str = "REQUIRED";
                    }
                    editorEdit.putString("privacy_options_requirement_status", str).commit();
                    ((a65) l35Var.e).b.set((d65) ytVarJ.c);
                    h85 h85Var = (h85) l35Var.i;
                    h85Var.a((Queue) h85Var.f.get(), 8, 9, null);
                    ((va5) l35Var.h).a.execute(new rc0(l35Var, h7Var, ytVarJ, 25));
                    return;
                } catch (RuntimeException e4) {
                    h85 h85Var2 = (h85) l35Var.i;
                    h85Var2.a((Queue) h85Var2.f.get(), 8, 9, "RequestConsentUpdate RuntimeException. ".concat(String.valueOf(e4.getMessage())));
                    ((Handler) l35Var.b).post(new yp5(g7Var, new td5(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e4))))));
                    return;
                } catch (td5 e5) {
                    h85 h85Var3 = (h85) l35Var.i;
                    h85Var3.a((Queue) h85Var3.f.get(), 8, 9, "RequestConsentUpdate exception. Error: " + e5.getMessage() + ", cause: " + String.valueOf(e5.getCause()));
                    ((Handler) l35Var.b).post(new zv5(0, g7Var, e5));
                    return;
                }
        }
    }

    public /* synthetic */ fg4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean z) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
