package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface ox extends dm3, WritableByteChannel {
    ox B(long j);

    ox P(long j);

    ox S(ly lyVar);

    @Override // defpackage.dm3, java.io.Flushable
    void flush();

    ex i();

    ox w(int i, byte[] bArr);

    ox write(byte[] bArr);

    ox writeByte(int i);

    ox writeInt(int i);

    ox writeShort(int i);

    ox x(String str);
}
