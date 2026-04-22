package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rb extends us2 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = m51.w() && Build.VERSION.SDK_INT >= 29;
    }

    public rb() {
        int i = 0;
        ArrayList arrayListG0 = bm.g0(new qo3[]{(!m51.w() || Build.VERSION.SDK_INT < 29) ? null : new sb(), new cn0(hf.f), new cn0(fc0.a), new cn0(mw.a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListG0.size();
        while (i < size) {
            Object obj = arrayListG0.get(i);
            i++;
            if (((qo3) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.us2
    public final qg0 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        mc mcVar = x509TrustManagerExtensions != null ? new mc(x509TrustManager, x509TrustManagerExtensions) : null;
        return mcVar != null ? mcVar : new ns(c(x509TrustManager));
    }

    @Override // defpackage.us2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((qo3) obj).b(sSLSocket)) {
                break;
            }
        }
        qo3 qo3Var = (qo3) obj;
        if (qo3Var != null) {
            qo3Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.us2
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((qo3) obj).b(sSLSocket)) {
                break;
            }
        }
        qo3 qo3Var = (qo3) obj;
        if (qo3Var != null) {
            return qo3Var.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.us2
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
