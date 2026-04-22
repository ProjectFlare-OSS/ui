package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yf4 {
    public static final String d = g02.g("WorkConstraintsTracker");
    public final xf4 a;
    public final kc0[] b;
    public final Object c;

    public yf4(Context context, x24 x24Var, xf4 xf4Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = xf4Var;
        this.b = new kc0[]{new ts((us) o14.B(applicationContext, x24Var).b, 0), new ts((vs) o14.B(applicationContext, x24Var).c, 1), new ts((sr3) o14.B(applicationContext, x24Var).e, 4), new ts((ef2) o14.B(applicationContext, x24Var).d, 2), new ts((ef2) o14.B(applicationContext, x24Var).d, 3), new af2((ef2) o14.B(applicationContext, x24Var).d), new ze2((ef2) o14.B(applicationContext, x24Var).d)};
        this.c = new Object();
    }

    public final boolean a(String str) {
        synchronized (this.c) {
            try {
                for (kc0 kc0Var : this.b) {
                    Object obj = kc0Var.b;
                    if (obj != null && kc0Var.b(obj) && kc0Var.a.contains(str)) {
                        g02.e().b(d, "Work " + str + " constrained by " + kc0Var.getClass().getSimpleName(), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Collection collection) {
        synchronized (this.c) {
            try {
                for (kc0 kc0Var : this.b) {
                    if (kc0Var.d != null) {
                        kc0Var.d = null;
                        kc0Var.d(null, kc0Var.b);
                    }
                }
                for (kc0 kc0Var2 : this.b) {
                    kc0Var2.c(collection);
                }
                for (kc0 kc0Var3 : this.b) {
                    if (kc0Var3.d != this) {
                        kc0Var3.d = this;
                        kc0Var3.d(this, kc0Var3.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.c) {
            try {
                for (kc0 kc0Var : this.b) {
                    ArrayList arrayList = kc0Var.a;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        kc0Var.c.b(kc0Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
