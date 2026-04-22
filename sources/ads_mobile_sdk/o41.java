package ads_mobile_sdk;

import defpackage.ki4;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o41 {
    public static final byte[] a;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static Object a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        ki4.q(str);
        return null;
    }

    public static void a(Object obj) {
        obj.getClass();
    }
}
