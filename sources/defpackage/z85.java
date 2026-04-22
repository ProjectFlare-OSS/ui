package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z85 extends cc5 {
    public final xl c;
    public final xl d;
    public long e;

    public z85(ji5 ji5Var) {
        super(ji5Var);
        this.d = new xl(0);
        this.c = new xl(0);
    }

    public final void q(long j, String str) {
        ji5 ji5Var = (ji5) this.b;
        if (str == null || str.length() == 0) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Ad unit id must be a non-empty string");
        } else {
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.y(new g25(this, str, j, 0));
        }
    }

    public final void r(long j, String str) {
        ji5 ji5Var = (ji5) this.b;
        if (str == null || str.length() == 0) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Ad unit id must be a non-empty string");
        } else {
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.y(new g25(this, str, j, 1));
        }
    }

    public final void s(long j) {
        hp5 hp5Var = ((ji5) this.b).l;
        ji5.k(hp5Var);
        to5 to5VarV = hp5Var.v(false);
        xl xlVar = this.c;
        for (String str : (ul) xlVar.keySet()) {
            u(str, j - ((Long) xlVar.get(str)).longValue(), to5VarV);
        }
        if (!xlVar.isEmpty()) {
            t(j - this.e, to5VarV);
        }
        v(j);
    }

    public final void t(long j, to5 to5Var) {
        ji5 ji5Var = (ji5) this.b;
        if (to5Var == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.b("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.o.c(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            iu5.g0(to5Var, bundle, true);
            do5 do5Var = ji5Var.m;
            ji5.k(do5Var);
            do5Var.w("am", "_xa", bundle);
        }
    }

    public final void u(String str, long j, to5 to5Var) {
        ji5 ji5Var = (ji5) this.b;
        if (to5Var == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.b("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.o.c(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            iu5.g0(to5Var, bundle, true);
            do5 do5Var = ji5Var.m;
            ji5.k(do5Var);
            do5Var.w("am", "_xu", bundle);
        }
    }

    public final void v(long j) {
        xl xlVar = this.c;
        Iterator it = ((ul) xlVar.keySet()).iterator();
        while (it.hasNext()) {
            xlVar.put((String) it.next(), Long.valueOf(j));
        }
        if (xlVar.isEmpty()) {
            return;
        }
        this.e = j;
    }
}
