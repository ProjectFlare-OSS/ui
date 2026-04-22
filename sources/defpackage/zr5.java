package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zr5 {
    public long a;
    public long b;
    public final tr5 c;
    public final /* synthetic */ cs5 d;

    public zr5(cs5 cs5Var) {
        this.d = cs5Var;
        ji5 ji5Var = (ji5) cs5Var.b;
        this.c = new tr5(this, ji5Var, 0);
        ji5Var.k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a = jElapsedRealtime;
        this.b = jElapsedRealtime;
    }

    public final boolean a(boolean z, boolean z2, long j) {
        cs5 cs5Var = this.d;
        cs5Var.p();
        cs5Var.q();
        ji5 ji5Var = (ji5) cs5Var.b;
        boolean zD = ji5Var.d();
        if5 if5Var = ji5Var.f;
        if (zD) {
            ug5 ug5Var = ji5Var.e;
            ji5.j(ug5Var);
            mg5 mg5Var = ug5Var.q;
            ji5Var.k.getClass();
            mg5Var.b(System.currentTimeMillis());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            ji5.l(if5Var);
            if5Var.o.c(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        ji5.l(if5Var);
        if5Var.o.c(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !ji5Var.d.D();
        hp5 hp5Var = ji5Var.l;
        ji5.k(hp5Var);
        iu5.g0(hp5Var.v(z3), bundle, true);
        if (!z2) {
            do5 do5Var = ji5Var.m;
            ji5.k(do5Var);
            do5Var.w("auto", "_e", bundle);
        }
        this.a = j;
        tr5 tr5Var = this.c;
        tr5Var.c();
        tr5Var.b(((Long) nd5.q0.a(null)).longValue());
        return true;
    }
}
