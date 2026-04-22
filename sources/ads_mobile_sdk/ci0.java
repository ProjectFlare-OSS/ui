package ads_mobile_sdk;

import defpackage.jm4;
import defpackage.zk4;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ci0 implements jm4 {
    public final byte[] a;

    public ci0(byte[] bArr) {
        this.a = bArr;
    }

    @Override // defpackage.jm4
    public final Object a(FileInputStream fileInputStream) {
        try {
            return defpackage.yx.b(fileInputStream);
        } catch (IOException e) {
            throw new zk4("Cannot read bytes.", e);
        }
    }

    @Override // defpackage.jm4
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.jm4
    public final void a(Object obj, FileOutputStream fileOutputStream) throws IOException {
        fileOutputStream.write((byte[]) obj);
    }
}
