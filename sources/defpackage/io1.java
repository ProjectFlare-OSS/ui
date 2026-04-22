package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.util.Locale;
import org.chromium.net.UploadDataProvider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class io1 implements yo1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lo1 c;

    public /* synthetic */ io1(lo1 lo1Var, boolean z, int i) {
        this.a = i;
        this.c = lo1Var;
        this.b = z;
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run */
    public final void mo20run() throws IOException {
        int i = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vo1 vo1Var = (vo1) this.c;
                boolean z = this.b;
                m64 m64Var = vo1Var.d;
                long length = ((UploadDataProvider) m64Var.b).getLength();
                vo1Var.f = length;
                if (length != 0) {
                    if (length <= 0 || length >= 8192) {
                        vo1Var.e = ByteBuffer.allocateDirect(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                    } else {
                        vo1Var.e = ByteBuffer.allocateDirect(((int) length) + 1);
                    }
                    long j = vo1Var.f;
                    HttpURLConnection httpURLConnection = vo1Var.i;
                    if (j > 0) {
                        httpURLConnection.setFixedLengthStreamingMode(j);
                    } else {
                        httpURLConnection.setChunkedStreamingMode(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                    }
                    if (!z) {
                        vo1Var.a.set(1);
                        m64Var.rewind(vo1Var);
                    } else {
                        vo1Var.a(new no1(vo1Var.m, new jo1(vo1Var, i2), 2), "startRead");
                    }
                } else {
                    if (vo1Var.k != null && vo1Var.j.compareAndSet(false, true)) {
                        vo1Var.k.close();
                    }
                    xo1 xo1Var = vo1Var.m;
                    xo1Var.l = 13;
                    xo1Var.d(new no1(xo1Var, new oo1(xo1Var, i2), 2), "fireGetHeaders");
                }
                break;
            default:
                lo1 lo1Var = this.c;
                boolean z2 = this.b;
                long j2 = lo1Var.f;
                if (j2 != -1 && j2 - lo1Var.g < lo1Var.e.remaining()) {
                    lo1Var.c(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(lo1Var.g + ((long) lo1Var.e.remaining())), Long.valueOf(lo1Var.f))));
                } else if (lo1Var.e.remaining() == 0 && !z2) {
                    lo1Var.c(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
                } else {
                    long j3 = lo1Var.g;
                    ByteBuffer byteBuffer = lo1Var.e;
                    vo1 vo1Var2 = (vo1) lo1Var;
                    int iWrite = 0;
                    while (byteBuffer.hasRemaining()) {
                        iWrite += vo1Var2.k.write(byteBuffer);
                    }
                    vo1Var2.l.flush();
                    long j4 = j3 + ((long) iWrite);
                    lo1Var.g = j4;
                    long j5 = lo1Var.f;
                    if (j4 < j5 || (j5 == -1 && !z2)) {
                        lo1Var.a.set(0);
                        lo1Var.b(new jo1(lo1Var, i), "readFromProvider");
                    } else if (j5 == -1) {
                        if (vo1Var2.k != null && vo1Var2.j.compareAndSet(false, true)) {
                            vo1Var2.k.close();
                        }
                        xo1 xo1Var2 = vo1Var2.m;
                        xo1Var2.l = 13;
                        xo1Var2.d(new no1(xo1Var2, new oo1(xo1Var2, i2), 2), "fireGetHeaders");
                    } else if (j5 != j4) {
                        lo1Var.c(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(lo1Var.g), Long.valueOf(lo1Var.f))));
                    } else {
                        if (vo1Var2.k != null && vo1Var2.j.compareAndSet(false, true)) {
                            vo1Var2.k.close();
                        }
                        xo1 xo1Var3 = vo1Var2.m;
                        xo1Var3.l = 13;
                        xo1Var3.d(new no1(xo1Var3, new oo1(xo1Var3, i2), 2), "fireGetHeaders");
                    }
                }
                break;
        }
    }
}
