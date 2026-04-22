package ads_mobile_sdk;

import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi0 {
    public final ExecutorService a;

    public hi0(ExecutorService executorService) {
        this.a = executorService;
    }

    public final gi0 a(File file, byte[] bArr, defpackage.m91 m91Var) {
        return new gi0(file, this.a, new ci0(bArr), m91Var);
    }
}
