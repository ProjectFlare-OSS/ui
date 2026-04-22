package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kx3 {
    public final lx3 a;
    public final String b;
    public boolean c;
    public fx3 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public kx3(lx3 lx3Var, String str) {
        this.a = lx3Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = k74.a;
        synchronized (this.a) {
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final boolean b() {
        fx3 fx3Var = this.d;
        if (fx3Var != null && fx3Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((fx3) arrayList.get(size)).b) {
                fx3 fx3Var2 = (fx3) arrayList.get(size);
                if (lx3.i.isLoggable(Level.FINE)) {
                    as4.e(fx3Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(fx3 fx3Var, long j) {
        fx3Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (d(fx3Var, j, false)) {
                    this.a.d(this);
                }
            } else if (fx3Var.b) {
                if (lx3.i.isLoggable(Level.FINE)) {
                    as4.e(fx3Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (lx3.i.isLoggable(Level.FINE)) {
                    as4.e(fx3Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(defpackage.fx3 r11, long r12, boolean r14) {
        /*
            r10 = this;
            r11.getClass()
            kx3 r0 = r11.c
            r1 = 0
            if (r0 != r10) goto L9
            goto Ld
        L9:
            if (r0 != 0) goto L87
            r11.c = r10
        Ld:
            long r2 = java.lang.System.nanoTime()
            long r4 = r2 + r12
            java.util.ArrayList r0 = r10.e
            int r6 = r0.indexOf(r11)
            r7 = -1
            if (r6 == r7) goto L35
            long r8 = r11.d
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 > 0) goto L32
            java.util.logging.Logger r12 = defpackage.lx3.i
            java.util.logging.Level r13 = java.util.logging.Level.FINE
            boolean r12 = r12.isLoggable(r13)
            if (r12 == 0) goto L86
            java.lang.String r12 = "already scheduled"
            defpackage.as4.e(r11, r10, r12)
            return r1
        L32:
            r0.remove(r6)
        L35:
            r11.d = r4
            java.util.logging.Logger r6 = defpackage.lx3.i
            java.util.logging.Level r8 = java.util.logging.Level.FINE
            boolean r6 = r6.isLoggable(r8)
            if (r6 == 0) goto L5d
            if (r14 == 0) goto L4f
            long r4 = r4 - r2
            java.lang.String r14 = defpackage.as4.r(r4)
            java.lang.String r4 = "run again after "
            java.lang.String r14 = r4.concat(r14)
            goto L5a
        L4f:
            long r4 = r4 - r2
            java.lang.String r14 = defpackage.as4.r(r4)
            java.lang.String r4 = "scheduled after "
            java.lang.String r14 = r4.concat(r14)
        L5a:
            defpackage.as4.e(r11, r10, r14)
        L5d:
            int r10 = r0.size()
            r14 = r1
            r4 = r14
        L63:
            if (r4 >= r10) goto L78
            java.lang.Object r5 = r0.get(r4)
            int r4 = r4 + 1
            fx3 r5 = (defpackage.fx3) r5
            long r5 = r5.d
            long r5 = r5 - r2
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 <= 0) goto L75
            goto L79
        L75:
            int r14 = r14 + 1
            goto L63
        L78:
            r14 = r7
        L79:
            if (r14 != r7) goto L7f
            int r14 = r0.size()
        L7f:
            r0.add(r14, r11)
            if (r14 != 0) goto L86
            r10 = 1
            return r10
        L86:
            return r1
        L87:
            java.lang.String r10 = "task is in multiple queues"
            defpackage.xw.p(r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx3.d(fx3, long, boolean):boolean");
    }

    public final void e() {
        byte[] bArr = k74.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
