package defpackage;

import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataSink;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lo1 extends UploadDataSink {
    public final AtomicInteger a = new AtomicInteger(3);
    public final ko1 b;
    public final Executor c;
    public final m64 d;
    public ByteBuffer e;
    public long f;
    public long g;
    public int h;

    public lo1(Executor executor, Executor executor2, m64 m64Var) {
        this.b = new ko1(this, executor);
        this.c = executor2;
        this.d = new m64(1, m64Var);
    }

    public final void a(no1 no1Var, String str) {
        ud3.b("JavaUploadDataSinkBase#executeOnExecutor ".concat(str));
        try {
            this.c.execute(new ma(17, str, no1Var));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(yo1 yo1Var, String str) {
        try {
            ud3.b("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor ".concat(str));
            try {
                this.b.execute(new ya0(this, str, yo1Var, 5));
                Trace.endSection();
            } finally {
            }
        } catch (RejectedExecutionException e) {
            c(e);
        }
    }

    public abstract void c(Exception exc);

    @Override // org.chromium.net.UploadDataSink
    public final void onReadError(Exception exc) {
        c(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onReadSucceeded(boolean z) {
        AtomicInteger atomicInteger = this.a;
        if (!atomicInteger.compareAndSet(0, 2)) {
            xw.p(pk4.k(atomicInteger.get(), "onReadSucceeded() called when not awaiting a read result; in state: "));
        } else {
            a(new no1(((vo1) this).m, new io1(this, z, 1), 2), "onReadSucceeded");
        }
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindError(Exception exc) {
        c(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public final void onRewindSucceeded() {
        AtomicInteger atomicInteger = this.a;
        if (!atomicInteger.compareAndSet(1, 2)) {
            xw.p(pk4.k(atomicInteger.get(), "onRewindSucceeded() called when not awaiting a rewind; in state: "));
        } else {
            a(new no1(((vo1) this).m, new jo1(this, 0), 2), "startRead");
        }
    }
}
