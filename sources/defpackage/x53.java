package defpackage;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x53 extends UploadDataProvider {
    public final v53 a;
    public final l64 b;
    public final sy1 c;
    public final long d;
    public my1 e;
    public long f;

    public x53(v53 v53Var, l64 l64Var, ExecutorService executorService, long j) {
        sy1 fa2Var;
        this.a = v53Var;
        this.b = l64Var;
        boolean z = executorService instanceof sy1;
        if (z) {
            this.c = (sy1) executorService;
        } else {
            if (z) {
                fa2Var = (sy1) executorService;
            } else {
                fa2Var = executorService instanceof ScheduledExecutorService ? new fa2((ScheduledExecutorService) executorService) : new ca2(executorService);
            }
            this.c = fa2Var;
        }
        this.d = j == 0 ? 2147483647L : j;
    }

    public static IOException c(long j, long j2) {
        StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + " bytes but got at least ".length() + String.valueOf(j).length() + "Expected ".length());
        sb.append("Expected ");
        sb.append(j);
        sb.append(" bytes but got at least ");
        sb.append(j2);
        return new IOException(sb.toString());
    }

    public final void b(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        if (!d(byteBuffer).equals(k64.b)) {
            throw c(this.a.a(), this.f);
        }
        Object[] objArr = new Object[0];
        if (!(byteBuffer.position() == 0)) {
            throw new x70(ll0.C("END_OF_BODY reads shouldn't write anything to the buffer", objArr));
        }
        byteBuffer.position(iPosition);
        uploadDataSink.onReadSucceeded(false);
    }

    public final k64 d(ByteBuffer byteBuffer) {
        m1 jj1Var;
        int iPosition = byteBuffer.position();
        l64 l64Var = this.b;
        AtomicReference atomicReference = l64Var.c;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            jj1Var = new jj1();
            jj1Var.n(th);
        } else {
            m1 ai3Var = new ai3();
            l64Var.a.add(Pair.create(byteBuffer, ai3Var));
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 != null) {
                ai3Var.n(th2);
            }
            jj1Var = ai3Var;
        }
        boolean z = false;
        try {
            long nanos = TimeUnit.MILLISECONDS.toNanos(this.d);
            while (true) {
                try {
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    nanos = (System.nanoTime() + nanos) - System.nanoTime();
                }
            }
            k64 k64Var = (k64) jj1Var.get(nanos, TimeUnit.NANOSECONDS);
            this.f += (long) (byteBuffer.position() - iPosition);
            return k64Var;
        } finally {
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.a.a();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        if (this.e == null) {
            my1 my1VarSubmit = this.c.submit((Callable) new oa0(5, this));
            this.e = my1VarSubmit;
            my1VarSubmit.a(new t91(i, my1VarSubmit, new gj2(this)), ep0.a);
        }
        v53 v53Var = this.a;
        if (v53Var.a() == -1) {
            try {
                uploadDataSink.onReadSucceeded(d(byteBuffer).equals(k64.b));
                return;
            } catch (ExecutionException | TimeoutException e) {
                this.e.cancel(true);
                uploadDataSink.onReadError(new IOException(e));
                return;
            }
        }
        try {
            k64 k64VarD = d(byteBuffer);
            if (this.f > v53Var.a()) {
                throw c(v53Var.a(), this.f);
            }
            if (this.f >= v53Var.a()) {
                b(uploadDataSink, byteBuffer);
                return;
            }
            int iOrdinal = k64VarD.ordinal();
            if (iOrdinal == 0) {
                uploadDataSink.onReadSucceeded(false);
            } else if (iOrdinal == 1) {
                throw new IOException("The source has been exhausted but we expected more data!");
            }
        } catch (ExecutionException e2) {
            e = e2;
            this.e.cancel(true);
            uploadDataSink.onReadError(new IOException(e));
        } catch (TimeoutException e3) {
            e = e3;
            this.e.cancel(true);
            uploadDataSink.onReadError(new IOException(e));
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        uploadDataSink.onRewindError(new UnsupportedOperationException("Rewind is not supported!"));
    }
}
