package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ef extends us2 {
    public static final boolean e;
    public final ArrayList c;
    public final k40 d;

    static {
        boolean z = false;
        if (m51.w() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public ef() throws NoSuchMethodException {
        oq3 oq3Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            oq3Var = new oq3(cls);
        } catch (Exception e2) {
            us2.a.getClass();
            us2.i("unable to load android socket classes", 5, e2);
            oq3Var = null;
        }
        int i = 0;
        ArrayList arrayListG0 = bm.g0(new qo3[]{oq3Var, new cn0(hf.f), new cn0(fc0.a), new cn0(mw.a)});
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new k40(method3, method2, method);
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
    public final q34 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new df(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        k40 k40Var = this.d;
        k40Var.getClass();
        Method method = k40Var.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = k40Var.b;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.us2
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.us2
    public final void j(Object obj, String str) {
        k40 k40Var = this.d;
        k40Var.getClass();
        if (obj != null) {
            try {
                Method method = k40Var.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        us2.i(str, 5, null);
    }
}
