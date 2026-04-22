package ads_mobile_sdk;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wh2 implements Closeable {
    public final byte[] a;

    public wh2(byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
    }

    public static String a(wh2 wh2Var) {
        Charset charset = defpackage.e20.a;
        charset.getClass();
        return new String(wh2Var.a, charset);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final ByteArrayInputStream a() {
        return new ByteArrayInputStream(this.a);
    }
}
