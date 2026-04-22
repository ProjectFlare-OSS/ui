package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tg1 implements Closeable {
    public static final ci3 z;
    public final lg1 a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final String c;
    public int d;
    public int e;
    public boolean f;
    public final lx3 g;
    public final kx3 h;
    public final kx3 i;
    public final kx3 j;
    public final tx k;
    public long l;
    public long m;
    public long n;
    public long o;
    public final ci3 p;
    public ci3 q;
    public long r;
    public long s;
    public long t;
    public long u;
    public final Socket v;
    public final bh1 w;
    public final og1 x;
    public final LinkedHashSet y;

    static {
        ci3 ci3Var = new ci3();
        ci3Var.b(7, 65535);
        ci3Var.b(5, 16384);
        z = ci3Var;
    }

    public tg1(q7 q7Var) {
        this.a = (lg1) q7Var.f;
        String str = (String) q7Var.c;
        if (str == null) {
            um1.w("connectionName");
            throw null;
        }
        this.c = str;
        this.e = 3;
        lx3 lx3Var = (lx3) q7Var.a;
        this.g = lx3Var;
        this.h = lx3Var.e();
        this.i = lx3Var.e();
        this.j = lx3Var.e();
        this.k = tx.C;
        ci3 ci3Var = new ci3();
        ci3Var.b(7, 16777216);
        this.p = ci3Var;
        this.q = z;
        this.u = r0.a();
        Socket socket = (Socket) q7Var.b;
        if (socket == null) {
            um1.w("socket");
            throw null;
        }
        this.v = socket;
        l13 l13Var = (l13) q7Var.e;
        if (l13Var == null) {
            um1.w("sink");
            throw null;
        }
        this.w = new bh1(l13Var);
        m13 m13Var = (m13) q7Var.d;
        if (m13Var == null) {
            um1.w("source");
            throw null;
        }
        this.x = new og1(this, new wg1(m13Var));
        this.y = new LinkedHashSet();
    }

    public final void b(int i, int i2, IOException iOException) {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = k74.a;
        try {
            e(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.b.isEmpty()) {
                array = this.b.values().toArray(new ah1[0]);
                this.b.clear();
            }
        }
        ah1[] ah1VarArr = (ah1[]) array;
        if (ah1VarArr != null) {
            for (ah1 ah1Var : ah1VarArr) {
                try {
                    ah1Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.w.close();
        } catch (IOException unused3) {
        }
        try {
            this.v.close();
        } catch (IOException unused4) {
        }
        this.h.e();
        this.i.e();
        this.j.e();
    }

    public final synchronized ah1 c(int i) {
        return (ah1) this.b.get(Integer.valueOf(i));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 9, null);
    }

    public final synchronized ah1 d(int i) {
        ah1 ah1Var;
        ah1Var = (ah1) this.b.remove(Integer.valueOf(i));
        notifyAll();
        return ah1Var;
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.w) {
            synchronized (this) {
                if (this.f) {
                    return;
                }
                this.f = true;
                this.w.e(k74.a, this.d, i);
            }
        }
    }

    public final void flush() {
        this.w.flush();
    }

    public final synchronized void h(long j) {
        long j2 = this.r + j;
        this.r = j2;
        long j3 = j2 - this.s;
        if (j3 >= this.p.a() / 2) {
            q(0, j3);
            this.s += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.w.c);
        r6 = r2;
        r8.t += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(int r9, boolean r10, defpackage.ex r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            bh1 r8 = r8.w
            r8.c(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.t     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.u     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.b     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            bh1 r4 = r8.w     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.c     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.t     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.t = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            bh1 r4 = r8.w
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.c(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg1.n(int, boolean, ex, long):void");
    }

    public final void p(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.h.c(new ng1(this.c + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void q(int i, long j) {
        this.h.c(new sg1(this.c + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
