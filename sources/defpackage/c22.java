package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c22 {
    public static final Executor e;
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile a22 d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            e = new ml(1);
        } else {
            e = Executors.newCachedThreadPool(new d22());
        }
    }

    public c22(Callable callable, boolean z) {
        if (z) {
            try {
                d((a22) callable.call());
                return;
            } catch (Throwable th) {
                d(new a22(th));
                return;
            }
        }
        Executor executor = e;
        b22 b22Var = new b22(callable);
        b22Var.b = this;
        executor.execute(b22Var);
    }

    public final synchronized void a(y12 y12Var) {
        Throwable th;
        try {
            a22 a22Var = this.d;
            if (a22Var != null && (th = a22Var.b) != null) {
                y12Var.onResult(th);
            }
            this.b.add(y12Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(y12 y12Var) {
        f12 f12Var;
        try {
            a22 a22Var = this.d;
            if (a22Var != null && (f12Var = a22Var.a) != null) {
                y12Var.onResult(f12Var);
            }
            this.a.add(y12Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        a22 a22Var = this.d;
        if (a22Var == null) {
            return;
        }
        f12 f12Var = a22Var.a;
        int i = 0;
        if (f12Var != null) {
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y12) obj).onResult(f12Var);
                }
            }
            return;
        }
        Throwable th = a22Var.b;
        synchronized (this) {
            ArrayList arrayList2 = new ArrayList(this.b);
            if (arrayList2.isEmpty()) {
                h02.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((y12) obj2).onResult(th);
            }
        }
    }

    public final void d(a22 a22Var) {
        if (this.d != null) {
            xw.p("A task may only be set once.");
            return;
        }
        this.d = a22Var;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new d5(27, this));
        }
    }

    public c22(f12 f12Var) {
        d(new a22(f12Var));
    }
}
