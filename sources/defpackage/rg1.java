package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rg1 extends fx3 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg1(String str, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.fx3
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                tg1 tg1Var = (tg1) this.f;
                tg1Var.getClass();
                try {
                    tg1Var.w.n(2, 0, false);
                    break;
                } catch (IOException e) {
                    tg1Var.b(2, 2, e);
                }
                return -1L;
            case 1:
                u13 u13Var = (u13) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                t13 t13Var = null;
                int i2 = 0;
                for (t13 t13Var2 : (ConcurrentLinkedQueue) u13Var.e) {
                    t13Var2.getClass();
                    synchronized (t13Var2) {
                        if (u13Var.f(t13Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - t13Var2.q;
                            if (j2 > j) {
                                t13Var = t13Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = u13Var.a;
                if (j < j3 && i <= u13Var.b) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                t13Var.getClass();
                synchronized (t13Var) {
                    if (!t13Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (t13Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    t13Var.j = true;
                    ((ConcurrentLinkedQueue) u13Var.e).remove(t13Var);
                    Socket socket = t13Var.d;
                    socket.getClass();
                    k74.d(socket);
                    if (!((ConcurrentLinkedQueue) u13Var.e).isEmpty()) {
                        return 0L;
                    }
                    ((kx3) u13Var.c).a();
                    return 0L;
                }
            default:
                ((o81) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg1(u13 u13Var, String str) {
        super(str, true);
        this.e = 1;
        this.f = u13Var;
    }
}
