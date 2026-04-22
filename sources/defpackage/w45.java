package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w45 {
    public static volatile i43 d;
    public final lk5 a;
    public final t91 b;
    public volatile long c;

    public w45(lk5 lk5Var) {
        n95.j(lk5Var);
        this.a = lk5Var;
        this.b = new t91(15, this, lk5Var, false);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            lk5 lk5Var = this.a;
            lk5Var.f().getClass();
            this.c = System.currentTimeMillis();
            if (d().postDelayed(this.b, j)) {
                return;
            }
            lk5Var.a().g.c(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public final void c() {
        this.c = 0L;
        d().removeCallbacks(this.b);
    }

    public final Handler d() {
        i43 i43Var;
        if (d != null) {
            return d;
        }
        synchronized (w45.class) {
            try {
                if (d == null) {
                    d = new i43(this.a.e().getMainLooper(), 3);
                }
                i43Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i43Var;
    }
}
