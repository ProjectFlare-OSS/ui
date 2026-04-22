package defpackage;

import java.net.URL;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n00 {
    public int a;
    public long b;
    public final Object c;

    public n00(int i) {
        switch (i) {
            case 2:
                if (u11.c == null) {
                    Pattern pattern = p74.b;
                    u11.c = new u11(29);
                }
                u11 u11Var = u11.c;
                if (p74.c == null) {
                    p74.c = new p74(u11Var);
                }
                this.c = p74.c;
                break;
            default:
                this.c = new Object();
                this.b = Long.MIN_VALUE;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.a     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r4.c     // Catch: java.lang.Throwable -> L1b
            p74 r0 = (defpackage.p74) r0     // Catch: java.lang.Throwable -> L1b
            u11 r0 = r0.a     // Catch: java.lang.Throwable -> L1b
            r0.getClass()     // Catch: java.lang.Throwable -> L1b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1b
            long r2 = r4.b     // Catch: java.lang.Throwable -> L1b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L19
            goto L1d
        L19:
            r0 = 0
            goto L1e
        L1b:
            r0 = move-exception
            goto L20
        L1d:
            r0 = 1
        L1e:
            monitor-exit(r4)
            return r0
        L20:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n00.a():boolean");
    }

    public synchronized void b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.a = 0;
            }
            return;
        }
        this.a++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                double dPow = Math.pow(2.0d, this.a);
                ((p74) this.c).getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
            } else {
                jMin = 86400000;
            }
            ((p74) this.c).a.getClass();
            this.b = System.currentTimeMillis() + jMin;
        }
        return;
    }

    public n00(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }
}
