package defpackage;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class na extends qa {
    public static final Logger o = Logger.getLogger(na.class.getName());
    public lj1 l;
    public final boolean m;
    public final boolean n;

    public na(lj1 lj1Var, boolean z, boolean z2) {
        int size = lj1Var.size();
        this.h = null;
        this.i = size;
        this.l = lj1Var;
        this.m = z;
        this.n = z2;
    }

    @Override // defpackage.m1
    public final void d() {
        lj1 lj1Var = this.l;
        x(1);
        if ((lj1Var != null) && (this.a instanceof q0)) {
            boolean zQ = q();
            g54 it = lj1Var.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zQ);
            }
        }
    }

    @Override // defpackage.m1
    public final String k() {
        lj1 lj1Var = this.l;
        if (lj1Var == null) {
            return super.k();
        }
        return "futures=" + lj1Var;
    }

    public abstract void r(int i, Object obj);

    public final void s(int i, Future future) {
        try {
            r(i, wx4.D(future));
        } catch (Error e) {
            e = e;
            v(e);
        } catch (RuntimeException e2) {
            e = e2;
            v(e);
        } catch (ExecutionException e3) {
            v(e3.getCause());
        }
    }

    public final void t(lj1 lj1Var) {
        int iP = qa.j.p(this);
        int i = 0;
        mk5.t("Less than 0 remaining futures", iP >= 0);
        if (iP == 0) {
            if (lj1Var != null) {
                g54 it = lj1Var.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        s(i, future);
                    }
                    i++;
                }
            }
            this.h = null;
            u();
            x(2);
        }
    }

    public abstract void u();

    public final void v(Throwable th) {
        th.getClass();
        if (this.m && !n(th)) {
            Set set = this.h;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.a instanceof q0)) {
                    Throwable thP = p();
                    Objects.requireNonNull(thP);
                    while (thP != null && setNewSetFromMap.add(thP)) {
                        thP = thP.getCause();
                    }
                }
                qa.j.k(this, setNewSetFromMap);
                Set set2 = this.h;
                Objects.requireNonNull(set2);
                set = set2;
            }
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                if (set.add(cause)) {
                }
            }
            o.log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
            return;
        }
        if (th instanceof Error) {
            o.log(Level.SEVERE, "Input Future failed with Error", th);
        }
    }

    public final void w() {
        Objects.requireNonNull(this.l);
        if (this.l.isEmpty()) {
            u();
            return;
        }
        boolean z = this.m;
        int i = 0;
        ep0 ep0Var = ep0.a;
        if (!z) {
            ma maVar = new ma(i, this, this.n ? this.l : null);
            g54 it = this.l.iterator();
            while (it.hasNext()) {
                ((my1) it.next()).a(maVar, ep0Var);
            }
            return;
        }
        g54 it2 = this.l.iterator();
        while (it2.hasNext()) {
            my1 my1Var = (my1) it2.next();
            my1Var.a(new la(this, my1Var, i), ep0Var);
            i++;
        }
    }

    public abstract void x(int i);
}
