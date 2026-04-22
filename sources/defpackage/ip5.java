package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ip5 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ aw5 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ yq5 f;
    public final /* synthetic */ Object g;

    public ip5(yq5 yq5Var, String str, String str2, aw5 aw5Var, boolean z, m85 m85Var) {
        this.b = str;
        this.c = str2;
        this.d = aw5Var;
        this.e = z;
        this.g = m85Var;
        this.f = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        iu5 iu5Var;
        yd5 yd5Var;
        ji5 ji5Var;
        AtomicReference atomicReference;
        yq5 yq5Var;
        yd5 yd5Var2;
        switch (this.a) {
            case 0:
                String str = this.c;
                String str2 = this.b;
                m85 m85Var = (m85) this.g;
                yq5 yq5Var2 = this.f;
                Bundle bundle = new Bundle();
                try {
                    try {
                        yd5Var = yq5Var2.e;
                        ji5Var = (ji5) yq5Var2.b;
                    } catch (RemoteException e) {
                        e = e;
                    }
                    if (yd5Var == null) {
                        if5 if5Var = ji5Var.f;
                        ji5.l(if5Var);
                        if5Var.g.d(str2, str, "Failed to get user properties; not connected to service");
                        iu5Var = ji5Var.i;
                        ji5.j(iu5Var);
                        iu5Var.c0(m85Var, bundle);
                        return;
                    }
                    List<bu5> listE = yd5Var.e(str2, str, this.e, this.d);
                    Bundle bundle2 = new Bundle();
                    if (listE != null) {
                        for (bu5 bu5Var : listE) {
                            String str3 = bu5Var.j;
                            String str4 = bu5Var.g;
                            if (str3 != null) {
                                bundle2.putString(str4, str3);
                            } else {
                                Long l = bu5Var.i;
                                if (l != null) {
                                    bundle2.putLong(str4, l.longValue());
                                } else {
                                    Double d = bu5Var.l;
                                    if (d != null) {
                                        bundle2.putDouble(str4, d.doubleValue());
                                    }
                                }
                            }
                        }
                    }
                    try {
                        yq5Var2.C();
                        iu5 iu5Var2 = ji5Var.i;
                        ji5.j(iu5Var2);
                        iu5Var2.c0(m85Var, bundle2);
                        return;
                    } catch (RemoteException e2) {
                        e = e2;
                        bundle = bundle2;
                        if5 if5Var2 = ((ji5) yq5Var2.b).f;
                        ji5.l(if5Var2);
                        if5Var2.g.d(str2, e, "Failed to get user properties; remote exception");
                        iu5Var = ((ji5) yq5Var2.b).i;
                        ji5.j(iu5Var);
                        iu5Var.c0(m85Var, bundle);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bundle = bundle2;
                        iu5 iu5Var3 = ((ji5) yq5Var2.b).i;
                        ji5.j(iu5Var3);
                        iu5Var3.c0(m85Var, bundle);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.g;
                synchronized (atomicReference2) {
                    try {
                        try {
                            yq5Var = this.f;
                            yd5Var2 = yq5Var.e;
                        } catch (RemoteException e3) {
                            if5 if5Var3 = ((ji5) this.f.b).f;
                            ji5.l(if5Var3);
                            if5Var3.g.e("(legacy) Failed to get user properties; remote exception", null, this.b, e3);
                            ((AtomicReference) this.g).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.g;
                        }
                        if (yd5Var2 == null) {
                            if5 if5Var4 = ((ji5) yq5Var.b).f;
                            ji5.l(if5Var4);
                            if5Var4.g.e("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(yd5Var2.e(this.b, this.c, this.e, this.d));
                        } else {
                            atomicReference2.set(yd5Var2.b(null, this.b, this.c, this.e));
                        }
                        yq5Var.C();
                        atomicReference = (AtomicReference) this.g;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th3) {
                        ((AtomicReference) this.g).notify();
                        throw th3;
                    }
                }
        }
    }

    public ip5(yq5 yq5Var, AtomicReference atomicReference, String str, String str2, aw5 aw5Var, boolean z) {
        this.g = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = aw5Var;
        this.e = z;
        this.f = yq5Var;
    }
}
