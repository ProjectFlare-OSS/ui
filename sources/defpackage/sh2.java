package defpackage;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sh2 implements Cloneable {
    public static final List B = k74.j(wy2.e, wy2.c);
    public static final List C = k74.j(rb0.e, rb0.f);
    public final io2 A;
    public final o14 a;
    public final te2 b;
    public final List c;
    public final List d;
    public final tk3 e;
    public final boolean f;
    public final ju0 g;
    public final boolean h;
    public final boolean i;
    public final ke1 j;
    public final tx k;
    public final ProxySelector l;
    public final ju0 m;
    public final SocketFactory n;
    public final SSLSocketFactory o;
    public final X509TrustManager p;
    public final List q;
    public final List r;
    public final jh2 s;
    public final p00 t;
    public final qg0 u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final long z;

    public sh2(rh2 rh2Var) throws NoSuchAlgorithmException, KeyStoreException {
        this.a = rh2Var.a;
        this.b = rh2Var.b;
        this.c = k74.v(rh2Var.c);
        this.d = k74.v(rh2Var.d);
        this.e = rh2Var.e;
        this.f = rh2Var.f;
        this.g = rh2Var.g;
        this.h = rh2Var.h;
        this.i = rh2Var.i;
        this.j = rh2Var.j;
        this.k = rh2Var.k;
        ProxySelector proxySelector = rh2Var.l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.l = proxySelector == null ? pg2.a : proxySelector;
        this.m = rh2Var.m;
        this.n = rh2Var.n;
        List list = rh2Var.q;
        this.q = list;
        this.r = rh2Var.r;
        this.s = rh2Var.s;
        this.v = rh2Var.v;
        this.w = rh2Var.w;
        this.x = rh2Var.x;
        this.y = rh2Var.y;
        this.z = rh2Var.z;
        io2 io2Var = rh2Var.A;
        this.A = io2Var == null ? new io2(10) : io2Var;
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            this.o = null;
            this.u = null;
            this.p = null;
            this.t = p00.c;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((rb0) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = rh2Var.o;
                    if (sSLSocketFactory != null) {
                        this.o = sSLSocketFactory;
                        qg0 qg0Var = rh2Var.u;
                        qg0Var.getClass();
                        this.u = qg0Var;
                        X509TrustManager x509TrustManager = rh2Var.p;
                        x509TrustManager.getClass();
                        this.p = x509TrustManager;
                        p00 p00Var = rh2Var.t;
                        p00Var.getClass();
                        this.t = um1.d(p00Var.b, qg0Var) ? p00Var : new p00(p00Var.a, qg0Var);
                    } else {
                        us2 us2Var = us2.a;
                        X509TrustManager x509TrustManagerM = us2.a.m();
                        this.p = x509TrustManagerM;
                        this.o = us2.a.l(x509TrustManagerM);
                        qg0 qg0VarB = us2.a.b(x509TrustManagerM);
                        this.u = qg0VarB;
                        p00 p00Var2 = rh2Var.t;
                        p00Var2.getClass();
                        this.t = um1.d(p00Var2.b, qg0VarB) ? p00Var2 : new p00(p00Var2.a, qg0VarB);
                    }
                }
            }
            this.o = null;
            this.u = null;
            this.p = null;
            this.t = p00.c;
        }
        X509TrustManager x509TrustManager2 = this.p;
        qg0 qg0Var2 = this.u;
        SSLSocketFactory sSLSocketFactory2 = this.o;
        List list3 = this.d;
        List list4 = this.c;
        list4.getClass();
        if (list4.contains(null)) {
            ms1.o(list4, "Null interceptor: ");
            throw null;
        }
        list3.getClass();
        if (list3.contains(null)) {
            ms1.o(list3, "Null network interceptor: ");
            throw null;
        }
        List list5 = this.q;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                if (((rb0) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        xw.p("sslSocketFactory == null");
                        throw null;
                    }
                    if (qg0Var2 == null) {
                        xw.p("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager2 != null) {
                        return;
                    }
                    xw.p("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            xw.p("Check failed.");
            throw null;
        }
        if (qg0Var2 != null) {
            xw.p("Check failed.");
            throw null;
        }
        if (x509TrustManager2 != null) {
            xw.p("Check failed.");
            throw null;
        }
        if (um1.d(this.t, p00.c)) {
            return;
        }
        xw.p("Check failed.");
        throw null;
    }

    public final rh2 a() {
        rh2 rh2Var = new rh2();
        rh2Var.a = this.a;
        rh2Var.b = this.b;
        q50.G(this.c, rh2Var.c);
        q50.G(this.d, rh2Var.d);
        rh2Var.e = this.e;
        rh2Var.f = this.f;
        rh2Var.g = this.g;
        rh2Var.h = this.h;
        rh2Var.i = this.i;
        rh2Var.j = this.j;
        rh2Var.k = this.k;
        rh2Var.l = this.l;
        rh2Var.m = this.m;
        rh2Var.n = this.n;
        rh2Var.o = this.o;
        rh2Var.p = this.p;
        rh2Var.q = this.q;
        rh2Var.r = this.r;
        rh2Var.s = this.s;
        rh2Var.t = this.t;
        rh2Var.u = this.u;
        rh2Var.v = this.v;
        rh2Var.w = this.w;
        rh2Var.x = this.x;
        rh2Var.y = this.y;
        rh2Var.z = this.z;
        rh2Var.A = this.A;
        return rh2Var;
    }

    public final Object clone() {
        return super.clone();
    }
}
