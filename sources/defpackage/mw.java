package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mw implements qo3 {
    public static final lw a = new lw();

    @Override // defpackage.qo3
    public final boolean a() {
        boolean z = kw.d;
        return kw.d;
    }

    @Override // defpackage.qo3
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.qo3
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.qo3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            us2 us2Var = us2.a;
            parameters.setApplicationProtocols((String[]) m51.m(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
