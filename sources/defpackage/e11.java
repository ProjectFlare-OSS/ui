package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e11 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f11 b;

    public /* synthetic */ e11(f11 f11Var, int i) {
        this.a = i;
        this.b = f11Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        uo uoVarV;
        uo uoVarH;
        int i = this.a;
        f11 f11Var = this.b;
        switch (i) {
            case 0:
                f11Var.a();
                return;
            case 1:
                f11Var.a();
                return;
            default:
                Object obj = f11.m;
                synchronized (obj) {
                    try {
                        a11 a11Var = f11Var.a;
                        a11Var.a();
                        xg0 xg0VarG = xg0.g(a11Var.a);
                        try {
                            uoVarV = f11Var.c.v();
                            if (xg0VarG != null) {
                                xg0VarG.P();
                            }
                        } catch (Throwable th) {
                            if (xg0VarG != null) {
                                xg0VarG.P();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i2 = uoVarV.b;
                    if (i2 == 5) {
                        uoVarH = f11Var.h(uoVarV);
                    } else {
                        if (i2 == 3) {
                            uoVarH = f11Var.h(uoVarV);
                        } else if (!f11Var.d.a(uoVarV)) {
                            return;
                        } else {
                            uoVarH = f11Var.b(uoVarV);
                        }
                    }
                    synchronized (obj) {
                        try {
                            a11 a11Var2 = f11Var.a;
                            a11Var2.a();
                            xg0 xg0VarG2 = xg0.g(a11Var2.a);
                            try {
                                f11Var.c.p(uoVarH);
                                if (xg0VarG2 != null) {
                                    xg0VarG2.P();
                                }
                            } catch (Throwable th2) {
                                if (xg0VarG2 != null) {
                                    xg0VarG2.P();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    synchronized (f11Var) {
                        try {
                            if (f11Var.k.size() != 0 && !TextUtils.equals(uoVarV.a, uoVarH.a)) {
                                Iterator it = f11Var.k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } finally {
                        }
                    }
                    if (uoVarH.b == 4) {
                        String str = uoVarH.a;
                        synchronized (f11Var) {
                            f11Var.j = str;
                        }
                    }
                    int i3 = uoVarH.b;
                    if (i3 == 5) {
                        f11Var.i(new h11());
                        return;
                    } else if (i3 == 2 || i3 == 1) {
                        f11Var.i(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        f11Var.j(uoVarH);
                        return;
                    }
                } catch (h11 e) {
                    f11Var.i(e);
                    return;
                }
        }
    }
}
