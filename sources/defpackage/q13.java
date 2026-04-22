package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q13 implements wy {
    public final sh2 a;
    public final s53 b;
    public final u13 c;
    public final p13 d;
    public final AtomicBoolean e;
    public Object f;
    public ux0 g;
    public t13 h;
    public oe i;
    public boolean j;
    public boolean k;
    public boolean l;
    public volatile boolean m;
    public volatile oe n;
    public volatile t13 o;

    public q13(sh2 sh2Var, s53 s53Var) {
        sh2Var.getClass();
        s53Var.getClass();
        this.a = sh2Var;
        this.b = s53Var;
        this.c = (u13) sh2Var.b.b;
        sh2Var.e.getClass();
        p13 p13Var = new p13(this);
        p13Var.g(sh2Var.v);
        this.d = p13Var;
        this.e = new AtomicBoolean();
        this.l = true;
    }

    public static final String a(q13 q13Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(q13Var.m ? "canceled " : "");
        sb.append("call");
        sb.append(" to ");
        sb.append(q13Var.b.a.f());
        return sb.toString();
    }

    public final void c(t13 t13Var) {
        byte[] bArr = k74.a;
        if (this.h != null) {
            xw.p("Check failed.");
        } else {
            this.h = t13Var;
            t13Var.p.add(new o13(this, this.f));
        }
    }

    public final void cancel() {
        Socket socket;
        if (this.m) {
            return;
        }
        this.m = true;
        oe oeVar = this.n;
        if (oeVar != null) {
            ((tx0) oeVar.d).cancel();
        }
        t13 t13Var = this.o;
        if (t13Var == null || (socket = t13Var.c) == null) {
            return;
        }
        k74.d(socket);
    }

    public final Object clone() {
        return new q13(this.a, this.b);
    }

    public final IOException e(IOException iOException) {
        IOException interruptedIOException;
        Socket socketK;
        byte[] bArr = k74.a;
        t13 t13Var = this.h;
        if (t13Var != null) {
            synchronized (t13Var) {
                socketK = k();
            }
            if (this.h == null) {
                if (socketK != null) {
                    k74.d(socketK);
                }
            } else if (socketK != null) {
                xw.p("Check failed.");
                return null;
            }
        }
        if (this.d.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final void f(cz czVar) {
        n13 n13Var;
        if (!this.e.compareAndSet(false, true)) {
            xw.p("Already Executed");
            return;
        }
        us2 us2Var = us2.a;
        this.f = us2.a.g();
        o14 o14Var = this.a.a;
        n13 n13Var2 = new n13(this, czVar);
        o14Var.getClass();
        synchronized (o14Var) {
            ((ArrayDeque) o14Var.c).add(n13Var2);
            String str = this.b.a.d;
            Iterator it = ((ArrayDeque) o14Var.d).iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = ((ArrayDeque) o14Var.c).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            n13Var = null;
                            break;
                        } else {
                            n13Var = (n13) it2.next();
                            if (um1.d(n13Var.c.b.a.d, str)) {
                                break;
                            }
                        }
                    }
                } else {
                    n13Var = (n13) it.next();
                    if (um1.d(n13Var.c.b.a.d, str)) {
                        break;
                    }
                }
            }
            if (n13Var != null) {
                n13Var2.b = n13Var.b;
            }
        }
        o14Var.I();
    }

    public final void g(boolean z) {
        oe oeVar;
        synchronized (this) {
            if (!this.l) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (oeVar = this.n) != null) {
            ((tx0) oeVar.d).cancel();
            ((q13) oeVar.b).i(oeVar, true, true, null);
        }
        this.i = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.a73 h() {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            sh2 r0 = r10.a
            java.util.List r0 = r0.c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            defpackage.q50.G(r0, r2)
            vw r0 = new vw
            sh2 r1 = r10.a
            r0.<init>(r1)
            r2.add(r0)
            vw r0 = new vw
            sh2 r1 = r10.a
            ke1 r1 = r1.j
            r0.<init>(r1)
            r2.add(r0)
            py r0 = new py
            sh2 r1 = r10.a
            r1.getClass()
            r9 = 0
            r0.<init>(r9)
            r2.add(r0)
            py r0 = defpackage.py.b
            r2.add(r0)
            sh2 r0 = r10.a
            java.util.List r0 = r0.d
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            defpackage.q50.G(r0, r2)
            py r0 = new py
            r1 = 2
            r0.<init>(r1)
            r2.add(r0)
            v13 r0 = new v13
            s53 r5 = r10.b
            sh2 r1 = r10.a
            int r6 = r1.w
            int r7 = r1.x
            int r8 = r1.y
            r3 = 0
            r4 = 0
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10 = 0
            s53 r2 = r1.b     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            a73 r0 = r0.b(r2)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            boolean r2 = r1.m     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            if (r2 != 0) goto L6a
            r1.j(r10)
            return r0
        L6a:
            defpackage.k74.c(r0)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            java.lang.String r2 = "Canceled"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
            throw r0     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
        L75:
            r0 = move-exception
            goto L81
        L77:
            r0 = move-exception
            r9 = 1
            java.io.IOException r0 = r1.j(r0)     // Catch: java.lang.Throwable -> L75
            r0.getClass()     // Catch: java.lang.Throwable -> L75
            throw r0     // Catch: java.lang.Throwable -> L75
        L81:
            if (r9 != 0) goto L86
            r1.j(r10)
        L86:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q13.h():a73");
    }

    public final IOException i(oe oeVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        oeVar.getClass();
        if (oeVar.equals(this.n)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (!this.j) {
                            if (z2 || !this.k) {
                                z4 = false;
                            }
                        }
                        if (z) {
                            this.j = false;
                        }
                        if (z2) {
                            this.k = false;
                        }
                        boolean z5 = this.j;
                        boolean z6 = (z5 || this.k) ? false : true;
                        if (!z5 && !this.k) {
                            if (!this.l) {
                                z3 = true;
                            }
                        }
                        z4 = z3;
                        z3 = z6;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.n = null;
                t13 t13Var = this.h;
                if (t13Var != null) {
                    synchronized (t13Var) {
                        t13Var.m++;
                    }
                }
            }
            if (z4) {
                return e(iOException);
            }
        }
        return iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.l) {
                this.l = false;
                if (!this.j) {
                    if (!this.k) {
                        z = true;
                    }
                }
            }
        }
        return z ? e(iOException) : iOException;
    }

    public final Socket k() {
        t13 t13Var = this.h;
        t13Var.getClass();
        byte[] bArr = k74.a;
        ArrayList arrayList = t13Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (um1.d(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            xw.p("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.h = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        t13Var.q = System.nanoTime();
        u13 u13Var = this.c;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) u13Var.e;
        kx3 kx3Var = (kx3) u13Var.c;
        byte[] bArr2 = k74.a;
        if (!t13Var.j && u13Var.b != 0) {
            kx3Var.c((rg1) u13Var.d, 0L);
            return null;
        }
        t13Var.j = true;
        concurrentLinkedQueue.remove(t13Var);
        if (concurrentLinkedQueue.isEmpty()) {
            kx3Var.a();
        }
        Socket socket = t13Var.d;
        socket.getClass();
        return socket;
    }
}
