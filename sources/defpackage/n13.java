package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n13 implements Runnable {
    public final cz a;
    public volatile AtomicInteger b = new AtomicInteger(0);
    public final /* synthetic */ q13 c;

    public n13(q13 q13Var, cz czVar) {
        this.c = q13Var;
        this.a = czVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sh2 sh2Var;
        String strConcat = "OkHttp ".concat(this.c.b.a.f());
        q13 q13Var = this.c;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            q13Var.d.h();
            boolean z = false;
            try {
                try {
                } catch (Throwable th) {
                    q13Var.a.a.v(this);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.a.onResponse(q13Var, q13Var.h());
                sh2Var = q13Var.a;
            } catch (IOException e2) {
                e = e2;
                z = true;
                if (z) {
                    us2 us2Var = us2.a;
                    us2 us2Var2 = us2.a;
                    String strConcat2 = "Callback failure for ".concat(q13.a(q13Var));
                    us2Var2.getClass();
                    us2.i(strConcat2, 4, e);
                } else {
                    this.a.onFailure(q13Var, e);
                }
                sh2Var = q13Var.a;
            } catch (Throwable th3) {
                th = th3;
                z = true;
                q13Var.cancel();
                if (!z) {
                    IOException iOException = new IOException("canceled due to " + th);
                    sg0.f(iOException, th);
                    this.a.onFailure(q13Var, iOException);
                }
                throw th;
            }
            sh2Var.a.v(this);
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
