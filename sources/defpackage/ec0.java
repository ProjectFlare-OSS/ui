package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ec0 implements bn0 {
    @Override // defpackage.bn0
    public final boolean b(SSLSocket sSLSocket) {
        return dc0.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.bn0
    public final qo3 c(SSLSocket sSLSocket) {
        return new fc0();
    }
}
