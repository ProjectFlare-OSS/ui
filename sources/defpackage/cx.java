package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cx extends InputStream {
    public final /* synthetic */ int a;
    public final /* synthetic */ px b;

    public /* synthetic */ cx(px pxVar, int i) {
        this.a = i;
        this.b = pxVar;
    }

    private final void b() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i = this.a;
        px pxVar = this.b;
        switch (i) {
            case 0:
                return (int) Math.min(((ex) pxVar).b, 2147483647L);
            default:
                m13 m13Var = (m13) pxVar;
                if (!m13Var.c) {
                    return (int) Math.min(m13Var.b.b, 2147483647L);
                }
                zz0.j("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((m13) this.b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.a;
        px pxVar = this.b;
        switch (i) {
            case 0:
                ex exVar = (ex) pxVar;
                if (exVar.b > 0) {
                    return exVar.readByte() & 255;
                }
                return -1;
            default:
                m13 m13Var = (m13) pxVar;
                ex exVar2 = m13Var.b;
                if (m13Var.c) {
                    zz0.j("closed");
                    return 0;
                }
                if (exVar2.b == 0 && m13Var.a.J(exVar2, 8192L) == -1) {
                    return -1;
                }
                return exVar2.readByte() & 255;
        }
    }

    public final String toString() {
        int i = this.a;
        px pxVar = this.b;
        switch (i) {
            case 0:
                return ((ex) pxVar) + ".inputStream()";
            default:
                return ((m13) pxVar) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a;
        px pxVar = this.b;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((ex) pxVar).read(bArr, i, i2);
            default:
                m13 m13Var = (m13) pxVar;
                ex exVar = m13Var.b;
                if (!m13Var.c) {
                    jw.h(bArr.length, i, i2);
                    if (exVar.b == 0 && m13Var.a.J(exVar, 8192L) == -1) {
                        return -1;
                    }
                    return exVar.read(bArr, i, i2);
                }
                zz0.j("closed");
                return 0;
        }
    }
}
