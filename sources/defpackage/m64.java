package defpackage;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m64 extends UploadDataProvider {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ m64(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch (this.a) {
            case 1:
                ((UploadDataProvider) this.b).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        switch (this.a) {
            case 0:
                return ((ByteBuffer) this.b).limit();
            default:
                return ((UploadDataProvider) this.b).getLength();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ByteBuffer byteBuffer2 = (ByteBuffer) obj;
                if (!byteBuffer.hasRemaining()) {
                    xw.p("Cronet passed a buffer with no bytes remaining");
                } else {
                    if (byteBuffer.remaining() >= byteBuffer2.remaining()) {
                        byteBuffer.put(byteBuffer2);
                    } else {
                        int iLimit = byteBuffer2.limit();
                        byteBuffer.put(byteBuffer2);
                    }
                    uploadDataSink.onReadSucceeded(false);
                }
                break;
            default:
                ((UploadDataProvider) obj).read(uploadDataSink, byteBuffer);
                break;
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                uploadDataSink.onRewindSucceeded();
                break;
            default:
                ((UploadDataProvider) obj).rewind(uploadDataSink);
                break;
        }
    }
}
