package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z6 {
    public final tx a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final p00 e;
    public final ju0 f;
    public final ProxySelector g;
    public final ih1 h;
    public final List i;
    public final List j;

    public z6(String str, int i, tx txVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, p00 p00Var, ju0 ju0Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        txVar.getClass();
        socketFactory.getClass();
        ju0Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = txVar;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = p00Var;
        this.f = ju0Var;
        this.g = proxySelector;
        hh1 hh1Var = new hh1(0);
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            hh1Var.c = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                xw.l("unexpected scheme: ".concat(str2));
                throw null;
            }
            hh1Var.c = "https";
        }
        String strB = jw.B(u11.s(0, 0, 7, str));
        if (strB == null) {
            xw.l("unexpected host: ".concat(str));
            throw null;
        }
        hh1Var.f = strB;
        if (1 > i || i >= 65536) {
            xw.o(pk4.k(i, "unexpected port: "));
            throw null;
        }
        hh1Var.b = i;
        this.h = hh1Var.b();
        this.i = k74.v(list);
        this.j = k74.v(list2);
    }

    public final boolean a(z6 z6Var) {
        z6Var.getClass();
        return um1.d(this.a, z6Var.a) && um1.d(this.f, z6Var.f) && um1.d(this.i, z6Var.i) && um1.d(this.j, z6Var.j) && um1.d(this.g, z6Var.g) && um1.d(this.c, z6Var.c) && um1.d(this.d, z6Var.d) && um1.d(this.e, z6Var.e) && this.h.e == z6Var.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z6)) {
            return false;
        }
        z6 z6Var = (z6) obj;
        return um1.d(this.h, z6Var.h) && a(z6Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.f.hashCode() + ((this.a.hashCode() + s82.k(527, this.h.i, 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        ih1 ih1Var = this.h;
        sb.append(ih1Var.d);
        sb.append(':');
        sb.append(ih1Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
