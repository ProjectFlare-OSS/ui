package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah1 {
    public final int a;
    public final tg1 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final yg1 i;
    public final xg1 j;
    public final zg1 k;
    public final zg1 l;
    public int m;
    public IOException n;

    public ah1(int i, tg1 tg1Var, boolean z, boolean z2, ge1 ge1Var) {
        tg1Var.getClass();
        this.a = i;
        this.b = tg1Var;
        this.f = tg1Var.q.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new yg1(this, tg1Var.p.a(), z2);
        this.j = new xg1(this, z);
        this.k = new zg1(this);
        this.l = new zg1(this);
        if (ge1Var == null) {
            if (g()) {
                return;
            }
            xw.p("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            xw.p("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(ge1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r2 = this;
            byte[] r0 = defpackage.k74.a
            monitor-enter(r2)
            yg1 r0 = r2.i     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.b     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1c
            boolean r0 = r0.e     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            xg1 r0 = r2.j     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.a     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            boolean r0 = r0.c     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            goto L1a
        L18:
            r0 = move-exception
            goto L35
        L1a:
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            boolean r1 = r2.h()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L2b
            r0 = 9
            r1 = 0
            r2.c(r0, r1)
            return
        L2b:
            if (r1 != 0) goto L34
            tg1 r0 = r2.b
            int r2 = r2.a
            r0.d(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah1.a():void");
    }

    public final void b() throws IOException {
        xg1 xg1Var = this.j;
        if (xg1Var.c) {
            zz0.j("stream closed");
            return;
        }
        if (xg1Var.a) {
            zz0.j("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new ur3(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            tg1 tg1Var = this.b;
            tg1Var.getClass();
            tg1Var.w.p(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = k74.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.b) {
                if (this.j.a) {
                    return false;
                }
            }
            this.b.d(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.p(this.a, i);
        }
    }

    public final xg1 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            yg1 yg1Var = this.i;
            if (yg1Var.b || yg1Var.e) {
                xg1 xg1Var = this.j;
                if (xg1Var.a || xg1Var.c) {
                    if (this.h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(ge1 ge1Var, boolean z) {
        boolean zH;
        ge1Var.getClass();
        byte[] bArr = k74.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(ge1Var);
                }
                if (z) {
                    this.i.b = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.d(this.a);
    }
}
