package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class up3 {
    public static int m;
    public wp3 a;
    public boolean b;
    public final String c;
    public double g;
    public double h;
    public final oe l;
    public final tp3 d = new tp3();
    public final tp3 e = new tp3();
    public final tp3 f = new tp3();
    public boolean i = true;
    public final CopyOnWriteArraySet j = new CopyOnWriteArraySet();
    public double k = 0.0d;

    public up3(oe oeVar) {
        this.l = oeVar;
        StringBuilder sb = new StringBuilder("spring:");
        int i = m;
        m = i + 1;
        sb.append(i);
        this.c = sb.toString();
        wp3 wp3Var = wp3.c;
        if (wp3Var != null) {
            this.a = wp3Var;
        } else {
            xw.l("springConfig is required");
            throw null;
        }
    }

    public final boolean a() {
        tp3 tp3Var = this.d;
        if (Math.abs(tp3Var.b) <= 0.005d) {
            return Math.abs(this.h - tp3Var.a) <= 0.005d || this.a.b == 0.0d;
        }
        return false;
    }

    public final void b(double d) {
        this.g = d;
        tp3 tp3Var = this.d;
        tp3Var.a = d;
        this.l.c(this.c);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((pv0) it.next()).a();
        }
        double d2 = tp3Var.a;
        this.h = d2;
        this.f.a = d2;
        tp3Var.b = 0.0d;
    }

    public final void c(double d) {
        if (this.h == d && a()) {
            return;
        }
        this.g = this.d.a;
        this.h = d;
        this.l.c(this.c);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((pv0) it.next()).getClass();
        }
    }
}
