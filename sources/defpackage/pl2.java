package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pl2 {
    public static final my a = my.a(new byte[0]);

    public static final my a(int i) {
        return my.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final my b(int i) {
        return my.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
