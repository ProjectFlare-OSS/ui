package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zg1 extends nm {
    public final /* synthetic */ ah1 m;

    public zg1(ah1 ah1Var) {
        this.m = ah1Var;
    }

    @Override // defpackage.nm
    public final void j() {
        this.m.e(9);
        tg1 tg1Var = this.m.b;
        synchronized (tg1Var) {
            long j = tg1Var.n;
            long j2 = tg1Var.m;
            if (j < j2) {
                return;
            }
            tg1Var.m = j2 + 1;
            tg1Var.o = System.nanoTime() + 1000000000;
            tg1Var.h.c(new rg1(pk4.p(new StringBuilder(), tg1Var.c, " ping"), tg1Var, 0), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
