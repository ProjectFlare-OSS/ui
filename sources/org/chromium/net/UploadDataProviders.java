package org.chromium.net;

import android.os.ParcelFileDescriptor;
import defpackage.io2;
import defpackage.m64;
import defpackage.n95;
import defpackage.o64;
import defpackage.s42;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File file) {
        return new o64(new s42(28, file));
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new o64(new io2(19, parcelFileDescriptor));
    }

    public static UploadDataProvider create(byte[] bArr, int i, int i2) {
        return n95.n(bArr, i, i2);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new m64(0, byteBuffer.slice());
    }

    public static UploadDataProvider create(byte[] bArr) {
        return n95.n(bArr, 0, bArr.length);
    }
}
