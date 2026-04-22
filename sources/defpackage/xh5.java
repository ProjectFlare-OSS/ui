package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xh5 extends FutureTask implements Comparable {
    public final long a;
    public final boolean b;
    public final String c;
    public final /* synthetic */ ci5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh5(ci5 ci5Var, Callable callable, boolean z) {
        super(callable);
        this.d = ci5Var;
        long andIncrement = ci5.l.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            if5 if5Var = ((ji5) ci5Var.b).f;
            ji5.l(if5Var);
            if5Var.g.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xh5 xh5Var = (xh5) obj;
        boolean z = xh5Var.b;
        boolean z2 = this.b;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = xh5Var.a;
        long j2 = this.a;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        if5 if5Var = ((ji5) this.d.b).f;
        ji5.l(if5Var);
        if5Var.h.c(Long.valueOf(j2), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        if5 if5Var = ((ji5) this.d.b).f;
        ji5.l(if5Var);
        if5Var.g.c(th, this.c);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh5(ci5 ci5Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.d = ci5Var;
        long andIncrement = ci5.l.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            if5 if5Var = ((ji5) ci5Var.b).f;
            ji5.l(if5Var);
            if5Var.g.b("Tasks index overflow");
        }
    }
}
