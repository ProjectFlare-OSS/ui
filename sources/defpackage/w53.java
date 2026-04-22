package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w53 extends UploadDataProvider {
    public volatile boolean a = false;
    public final ex b = new ex();
    public final /* synthetic */ long c;
    public final /* synthetic */ v53 d;

    public w53(u11 u11Var, long j, v53 v53Var) {
        this.c = j;
        this.d = v53Var;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.c;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!this.a) {
            this.d.c(this.b);
            this.b.getClass();
            this.a = true;
            long j = this.c;
            long j2 = this.b.b;
            if (j2 != j) {
                StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + String.valueOf(j).length() + 24);
                sb.append("Expected ");
                sb.append(j);
                sb.append(" bytes but got ");
                sb.append(j2);
                throw new IOException(sb.toString());
            }
        }
        if (this.b.read(byteBuffer) != -1) {
            uploadDataSink.onReadSucceeded(false);
        } else {
            xw.p("The source has been exhausted but we expected more!");
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        uploadDataSink.onRewindError(new UnsupportedOperationException());
    }
}
