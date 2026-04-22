package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import defpackage.cm4;
import defpackage.ep0;
import defpackage.fz4;
import defpackage.ns4;
import defpackage.rm4;
import defpackage.wx4;
import defpackage.xk4;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f5 {
    public final oz0 a;
    public final ev2 b;
    public final tw2 c;
    public final n33 d;
    public final ns4 e;
    public final long f;
    public final xk4 g;
    public final long h;
    public final long i = System.currentTimeMillis();
    public final boolean j;
    public final long k;

    public f5(oz0 oz0Var, ev2 ev2Var, tw2 tw2Var, n33 n33Var, ns4 ns4Var, xk4 xk4Var, j5 j5Var) {
        this.a = oz0Var;
        this.b = ev2Var;
        this.c = tw2Var;
        this.d = n33Var;
        this.e = ns4Var;
        this.f = j5Var.L();
        this.g = xk4Var;
        this.h = j5Var.q();
        this.j = j5Var.x();
        this.k = j5Var.r();
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a4: IGET (r11 I:ns4) = (r4 I:ads_mobile_sdk.f5) (LINE:165) ads_mobile_sdk.f5.e ns4, block:B:46:0x00a1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ads_mobile_sdk.f5] */
    public final String a(Context context, String str, View view, Activity activity) {
        ?? r4;
        defpackage.my1 my1Var;
        n33 n33Var = this.d;
        o23 o23Var = new o23(zg0.EVENT_ID_SIGNAL_CLICK, n33Var.b, n33Var.a);
        try {
            try {
                o23Var.b();
                oz0 oz0Var = this.a;
                try {
                    synchronized (oz0Var) {
                        my1Var = oz0Var.e;
                        my1Var.getClass();
                    }
                    String str2 = (String) wx4.R(my1Var, new cm4(this, context, str, view, activity, 1), ep0.a).get(this.f, TimeUnit.MILLISECONDS);
                    o23Var.a();
                    this.e.a();
                    return str2;
                } catch (InterruptedException e) {
                    e = e;
                    InterruptedException interruptedException = e;
                    Thread.currentThread().interrupt();
                    o23Var.a(interruptedException);
                    o23Var.a();
                    this.e.a();
                    return "";
                } catch (ExecutionException e2) {
                    e = e2;
                    Throwable th = e;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    o23Var.a(th);
                    String string = Integer.toString(3);
                    o23Var.a();
                    this.e.a();
                    return string;
                } catch (TimeoutException unused) {
                    this.d.b(zg0.EVENT_ID_CLICK_SIGNAL_TIMEOUT);
                    String string2 = Integer.toString(17);
                    o23Var.a();
                    this.e.a();
                    return string2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    o23Var.a(th3);
                    throw th3;
                }
            } catch (Throwable th4) {
                o23Var.a();
                r4.e.a();
                throw th4;
            }
        } catch (InterruptedException e3) {
            e = e3;
        } catch (ExecutionException e4) {
            e = e4;
        } catch (TimeoutException unused2) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a4: IGET (r11 I:ns4) = (r4 I:ads_mobile_sdk.f5) (LINE:165) ads_mobile_sdk.f5.e ns4, block:B:46:0x00a1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ads_mobile_sdk.f5] */
    public final String b(Context context, String str, View view, Activity activity) {
        ?? r4;
        defpackage.my1 my1Var;
        n33 n33Var = this.d;
        o23 o23Var = new o23(zg0.EVENT_ID_SIGNAL_VIEW, n33Var.b, n33Var.a);
        try {
            try {
                o23Var.b();
                oz0 oz0Var = this.a;
                try {
                    synchronized (oz0Var) {
                        my1Var = oz0Var.e;
                        my1Var.getClass();
                    }
                    String str2 = (String) wx4.R(my1Var, new cm4(this, context, str, view, activity, 0), ep0.a).get(this.f, TimeUnit.MILLISECONDS);
                    o23Var.a();
                    this.e.a();
                    return str2;
                } catch (InterruptedException e) {
                    e = e;
                    InterruptedException interruptedException = e;
                    Thread.currentThread().interrupt();
                    o23Var.a(interruptedException);
                    o23Var.a();
                    this.e.a();
                    return "";
                } catch (ExecutionException e2) {
                    e = e2;
                    Throwable th = e;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    o23Var.a(th);
                    String string = Integer.toString(3);
                    o23Var.a();
                    this.e.a();
                    return string;
                } catch (TimeoutException unused) {
                    this.d.b(zg0.EVENT_ID_VIEW_SIGNAL_TIMEOUT);
                    String string2 = Integer.toString(17);
                    o23Var.a();
                    this.e.a();
                    return string2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    o23Var.a(th3);
                    throw th3;
                }
            } catch (Throwable th4) {
                o23Var.a();
                r4.e.a();
                throw th4;
            }
        } catch (InterruptedException e3) {
            e = e3;
        } catch (ExecutionException e4) {
            e = e4;
        } catch (TimeoutException unused2) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final String a(Context context) {
        defpackage.my1 my1Var;
        long j;
        boolean z = this.j && System.currentTimeMillis() - this.i <= this.k;
        n33 n33Var = this.d;
        o23 o23Var = new o23(zg0.EVENT_ID_SIGNAL_QUERY, n33Var.b, n33Var.a);
        try {
            try {
                try {
                    try {
                        o23Var.b();
                        oz0 oz0Var = this.a;
                        synchronized (oz0Var) {
                            my1Var = oz0Var.e;
                            my1Var.getClass();
                        }
                        defpackage.s2 s2VarR = wx4.R(my1Var, new rm4(2, this, context), ep0.a);
                        if (z) {
                            j = this.h;
                        } else {
                            j = this.f;
                        }
                        String str = (String) s2VarR.get(j, TimeUnit.MILLISECONDS);
                        o23Var.a();
                        this.e.a();
                        return str;
                    } catch (Throwable th) {
                        o23Var.a(th);
                        throw th;
                    }
                } catch (ExecutionException e) {
                    e = e;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    o23Var.a(e);
                    String string = Integer.toString(3);
                    o23Var.a();
                    this.e.a();
                    return string;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                o23Var.a(e2);
                o23Var.a();
                this.e.a();
                return "";
            } catch (TimeoutException unused) {
                String strA = a(z);
                o23Var.a();
                this.e.a();
                return strA;
            }
        } catch (Throwable th2) {
            o23Var.a();
            this.e.a();
            throw th2;
        }
    }

    public final defpackage.my1 b(Context context, String str, View view, Activity activity, Void r5) {
        return ((fz4) this.b.f.get()).a(context, str, view, activity);
    }

    public final String a(boolean z) {
        if (z) {
            jh1 jh1Var = (jh1) this.g.get();
            long j = this.i;
            n33 n33Var = jh1Var.b;
            try {
                new o23(zg0.EVENT_ID_MINIMAL_SIGNAL_QUERY, n33Var.b, n33Var.a).b();
                return jh1Var.a(j);
            } finally {
            }
        } else {
            this.d.b(zg0.EVENT_ID_QUERY_SIGNAL_TIMEOUT);
            return Integer.toString(17);
        }
    }

    public final defpackage.my1 a(Context context, String str, View view, Activity activity, Void r5) {
        return ((fz4) this.b.f.get()).b(context, str, view, activity);
    }

    public final defpackage.my1 a(Context context, Void r2) {
        return ((fz4) this.b.f.get()).a(context);
    }
}
