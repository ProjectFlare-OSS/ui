package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fc0 implements qo3 {
    public static final ec0 a = new ec0();

    @Override // defpackage.qo3
    public final boolean a() {
        boolean z = dc0.d;
        return dc0.d;
    }

    @Override // defpackage.qo3
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.qo3
    public final String c(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.qo3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            us2 us2Var = us2.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) m51.m(list).toArray(new String[0]));
        }
    }
}
