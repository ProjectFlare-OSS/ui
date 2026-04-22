package defpackage;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends lo1 {
    public final HttpURLConnection i;
    public final AtomicBoolean j;
    public WritableByteChannel k;
    public OutputStream l;
    public final /* synthetic */ xo1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo1(xo1 xo1Var, Executor executor, wo1 wo1Var, HttpURLConnection httpURLConnection, m64 m64Var) {
        super(executor, wo1Var, m64Var);
        this.m = xo1Var;
        this.j = new AtomicBoolean(false);
        this.i = httpURLConnection;
    }

    @Override // defpackage.lo1
    public final void c(Exception exc) {
        this.m.c(new jc("Exception received from UploadDataProvider", exc));
    }
}
