package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lx3 {
    public static final lx3 h = new lx3(new io2(new i74(pk4.p(new StringBuilder(), k74.g, " TaskRunner"), true)));
    public static final Logger i;
    public final io2 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final cd g = new cd(25, this);

    static {
        Logger logger = Logger.getLogger(lx3.class.getName());
        logger.getClass();
        i = logger;
    }

    public lx3(io2 io2Var) {
        this.a = io2Var;
    }

    public static final void a(lx3 lx3Var, fx3 fx3Var) {
        byte[] bArr = k74.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(fx3Var.a);
        try {
            long jA = fx3Var.a();
            synchronized (lx3Var) {
                lx3Var.b(fx3Var, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (lx3Var) {
                lx3Var.b(fx3Var, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(fx3 fx3Var, long j) {
        byte[] bArr = k74.a;
        kx3 kx3Var = fx3Var.c;
        kx3Var.getClass();
        if (kx3Var.d != fx3Var) {
            xw.p("Check failed.");
            return;
        }
        boolean z = kx3Var.f;
        kx3Var.f = false;
        kx3Var.d = null;
        this.e.remove(kx3Var);
        if (j != -1 && !z && !kx3Var.c) {
            kx3Var.d(fx3Var, j, true);
        }
        if (kx3Var.e.isEmpty()) {
            return;
        }
        this.f.add(kx3Var);
    }

    public final fx3 c() {
        long j;
        fx3 fx3Var;
        boolean z;
        byte[] bArr = k74.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            fx3 fx3Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j = jNanoTime;
                    fx3Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                fx3 fx3Var3 = (fx3) ((kx3) obj).e.get(0);
                j = jNanoTime;
                fx3Var = null;
                long jMax = Math.max(0L, fx3Var3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (fx3Var2 != null) {
                        z = true;
                        break;
                    }
                    fx3Var2 = fx3Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.e;
            if (fx3Var2 != null) {
                byte[] bArr2 = k74.a;
                fx3Var2.d = -1L;
                kx3 kx3Var = fx3Var2.c;
                kx3Var.getClass();
                kx3Var.e.remove(fx3Var2);
                arrayList.remove(kx3Var);
                kx3Var.d = fx3Var2;
                arrayList2.add(kx3Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    cd cdVar = this.g;
                    cdVar.getClass();
                    ((ThreadPoolExecutor) this.a.b).execute(cdVar);
                }
                return fx3Var2;
            }
            if (this.c) {
                if (jMin >= this.d - j) {
                    return fx3Var;
                }
                notify();
                return fx3Var;
            }
            this.c = true;
            this.d = j + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((kx3) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        kx3 kx3Var2 = (kx3) arrayList.get(size3);
                        kx3Var2.b();
                        if (kx3Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
            } finally {
                this.c = false;
            }
        }
    }

    public final void d(kx3 kx3Var) {
        kx3Var.getClass();
        byte[] bArr = k74.a;
        if (kx3Var.d == null) {
            boolean zIsEmpty = kx3Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(kx3Var);
            } else {
                arrayList.getClass();
                if (!arrayList.contains(kx3Var)) {
                    arrayList.add(kx3Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        cd cdVar = this.g;
        cdVar.getClass();
        ((ThreadPoolExecutor) this.a.b).execute(cdVar);
    }

    public final kx3 e() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new kx3(this, pk4.k(i2, "Q"));
    }
}
