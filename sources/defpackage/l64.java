package defpackage;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l64 implements dm3 {
    public final ArrayBlockingQueue a = new ArrayBlockingQueue(1);
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference c = new AtomicReference();

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) throws IOException {
        if (this.b.get()) {
            ki4.i();
            return;
        }
        while (j != 0) {
            try {
                Pair pair = (Pair) this.a.take();
                ByteBuffer byteBuffer = (ByteBuffer) pair.first;
                ai3 ai3Var = (ai3) pair.second;
                int iLimit = byteBuffer.limit();
                byteBuffer.limit((int) Math.min(iLimit, j));
                try {
                    long j2 = exVar.read(byteBuffer);
                    if (j2 == -1) {
                        IOException iOException = new IOException("The source has been exhausted but we expected more!");
                        ai3Var.n(iOException);
                        throw iOException;
                    }
                    j -= j2;
                    byteBuffer.limit(iLimit);
                    ai3Var.m(k64.a);
                } catch (IOException e) {
                    ai3Var.n(e);
                    throw e;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                zz0.j("Interrupted while waiting for a read to finish!");
                return;
            }
        }
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.set(true);
    }

    @Override // defpackage.dm3, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.dm3
    public final h04 j() {
        return h04.d;
    }
}
