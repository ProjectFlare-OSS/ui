package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lh2 implements ap3 {
    public ByteBuffer a = ByteBuffer.allocateDirect(32768);
    public volatile boolean b = false;
    public final /* synthetic */ mh2 c;

    public lh2(mh2 mh2Var) {
        this.c = mh2Var;
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        int iWrite;
        kh2 kh2Var;
        if (this.c.g.get()) {
            zz0.j("The request was canceled!");
            return 0L;
        }
        if (!(exVar != null)) {
            xw.l("sink == null");
            return 0L;
        }
        mk5.t("closed", !this.b);
        if (this.c.f.get()) {
            return -1L;
        }
        if (this.a.position() == 0) {
            mk5.t("Buffer position is not 0", this.a.position() == 0);
            mk5.t("Buffer limit is not capacity", this.a.limit() == this.a.capacity());
            this.c.m.read(this.a);
            try {
                mh2 mh2Var = this.c;
                kh2Var = (kh2) mh2Var.h.poll(mh2Var.j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                kh2Var = null;
            }
            if (kh2Var == null) {
                this.c.m.cancel();
                throw new a50();
            }
            int iQ = nm4.q(kh2Var.a);
            if (iQ != 0) {
                if (iQ == 1) {
                    this.c.f.set(true);
                    this.a = null;
                    return -1L;
                }
                if (iQ == 2) {
                    this.c.f.set(true);
                    this.a = null;
                    throw new IOException(kh2Var.b);
                }
                if (iQ != 3) {
                    xw.i("The switch block above is exhaustive!");
                    return 0L;
                }
                this.a = null;
                zz0.j("The request was canceled!");
                return 0L;
            }
            this.a.flip();
            mk5.t("Buffer should have remaining bytes after flip", this.a.hasRemaining());
        }
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer.remaining() <= 8192) {
            iWrite = exVar.write(byteBuffer);
        } else {
            int iLimit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + UserMetadata.MAX_INTERNAL_KEY_SIZE);
                iWrite = exVar.write(byteBuffer);
            } finally {
                byteBuffer.limit(iLimit);
            }
        }
        mk5.t("Bytes written should be positive", iWrite > 0);
        if (!this.a.hasRemaining()) {
            this.a.clear();
        }
        return iWrite;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.c.f.get()) {
            return;
        }
        this.c.m.cancel();
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return h04.d;
    }
}
