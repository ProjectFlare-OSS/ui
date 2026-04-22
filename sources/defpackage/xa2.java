package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa2 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ ab2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa2(ab2 ab2Var, int i) {
        super(0);
        this.i = i;
        this.j = ab2Var;
    }

    @Override // defpackage.o81
    public final Object invoke() throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpen;
        int i = this.i;
        ab2 ab2Var = this.j;
        switch (i) {
            case 0:
                File file = new File(ab2Var.b.getAbsolutePath() + ab2Var.e);
                ab2.f(ab2Var, file);
                return file;
            case 1:
                System.loadLibrary("datastore_shared_counter");
                try {
                    parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) new xa2(ab2Var, 0).invoke(), 939524096);
                    try {
                        int fd = parcelFileDescriptorOpen.getFd();
                        NativeSharedCounter nativeSharedCounter = qj3.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) != 0) {
                            throw new IOException("Failed to truncate counter file");
                        }
                        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                        if (jNativeCreateSharedCounter < 0) {
                            throw new IOException("Failed to mmap counter file");
                        }
                        qj3 qj3Var = new qj3(jNativeCreateSharedCounter);
                        parcelFileDescriptorOpen.close();
                        return qj3Var;
                    } catch (Throwable th) {
                        th = th;
                        if (parcelFileDescriptorOpen != null) {
                            parcelFileDescriptorOpen.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptorOpen = null;
                }
                break;
            default:
                File file2 = new File(ab2Var.b.getAbsolutePath() + ab2Var.d);
                ab2.f(ab2Var, file2);
                return file2;
        }
    }
}
