package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface px extends ap3, ReadableByteChannel {
    boolean D(long j);

    long F(ex exVar);

    String H();

    int L(gl2 gl2Var);

    void O(long j);

    long Q();

    InputStream T();

    ly f(long j);

    ex i();

    byte[] m();

    byte readByte();

    int readInt();

    short readShort();

    String s(long j);

    void skip(long j);

    String z(Charset charset);
}
