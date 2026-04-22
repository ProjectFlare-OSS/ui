package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wc1 implements id3, xf4, wx0 {
    public static final String i = g02.g("GreedyScheduler");
    public final Context a;
    public final ig4 b;
    public final yf4 c;
    public final fn0 e;
    public boolean f;
    public Boolean h;
    public final HashSet d = new HashSet();
    public final Object g = new Object();

    public wc1(Context context, li3 li3Var, x24 x24Var, ig4 ig4Var) {
        this.a = context;
        this.b = ig4Var;
        this.c = new yf4(context, x24Var, this);
        this.e = new fn0(this, (ye2) li3Var.h);
    }

    @Override // defpackage.id3
    public final boolean a() {
        return false;
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        synchronized (this.g) {
            try {
                Iterator it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    og4 og4Var = (og4) it.next();
                    if (og4Var.a.equals(str)) {
                        g02.e().b(i, "Stopping tracking for " + str, new Throwable[0]);
                        this.d.remove(og4Var);
                        this.c.b(this.d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.id3
    public final void c(String str) {
        Runnable runnable;
        Boolean bool = this.h;
        ig4 ig4Var = this.b;
        if (bool == null) {
            this.h = Boolean.valueOf(px2.a(this.a, ig4Var.b));
        }
        boolean zBooleanValue = this.h.booleanValue();
        String str2 = i;
        if (!zBooleanValue) {
            g02.e().f(str2, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        if (!this.f) {
            ig4Var.f.a(this);
            this.f = true;
        }
        g02.e().b(str2, s82.p("Cancelling work ID ", str), new Throwable[0]);
        fn0 fn0Var = this.e;
        if (fn0Var != null && (runnable = (Runnable) fn0Var.c.remove(str)) != null) {
            ((Handler) fn0Var.b.b).removeCallbacks(runnable);
        }
        ig4Var.d.o(new pr3(ig4Var, str, false));
    }

    @Override // defpackage.xf4
    public final void d(ArrayList arrayList) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            g02.e().b(i, s82.p("Constraints not met: Cancelling work ID ", str), new Throwable[0]);
            ig4 ig4Var = this.b;
            ig4Var.d.o(new pr3(ig4Var, str, false));
        }
    }

    @Override // defpackage.id3
    public final void e(og4... og4VarArr) {
        if (this.h == null) {
            this.h = Boolean.valueOf(px2.a(this.a, this.b.b));
        }
        boolean z = false;
        if (!this.h.booleanValue()) {
            g02.e().f(i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        if (!this.f) {
            this.b.f.a(this);
            this.f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (og4 og4Var : og4VarArr) {
            long jA = og4Var.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (og4Var.b == 1) {
                if (jCurrentTimeMillis < jA) {
                    fn0 fn0Var = this.e;
                    if (fn0Var != null) {
                        ye2 ye2Var = fn0Var.b;
                        HashMap map = fn0Var.c;
                        Runnable runnable = (Runnable) map.remove(og4Var.a);
                        if (runnable != null) {
                            ((Handler) ye2Var.b).removeCallbacks(runnable);
                        }
                        t91 t91Var = new t91(5, fn0Var, og4Var, z);
                        map.put(og4Var.a, t91Var);
                        ((Handler) ye2Var.b).postDelayed(t91Var, og4Var.a() - System.currentTimeMillis());
                    }
                } else if (og4Var.b()) {
                    cd0 cd0Var = og4Var.j;
                    if (cd0Var.c) {
                        g02.e().b(i, "Ignoring WorkSpec " + og4Var + ", Requires device idle.", new Throwable[0]);
                    } else if (cd0Var.h.a.size() > 0) {
                        g02.e().b(i, "Ignoring WorkSpec " + og4Var + ", Requires ContentUri triggers.", new Throwable[0]);
                    } else {
                        hashSet.add(og4Var);
                        hashSet2.add(og4Var.a);
                    }
                } else {
                    g02.e().b(i, s82.p("Starting work for ", og4Var.a), new Throwable[0]);
                    this.b.f(og4Var.a, null);
                }
            }
        }
        synchronized (this.g) {
            try {
                if (!hashSet.isEmpty()) {
                    g02.e().b(i, "Starting tracking for [" + TextUtils.join(",", hashSet2) + "]", new Throwable[0]);
                    this.d.addAll(hashSet);
                    this.c.b(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xf4
    public final void f(List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            g02.e().b(i, s82.p("Constraints met: Scheduling work ID ", str), new Throwable[0]);
            this.b.f(str, null);
        }
    }
}
