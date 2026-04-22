package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sb0 {
    public int a;
    public boolean b;
    public boolean c;
    public final Object d;

    public sb0(if5 if5Var, int i, boolean z, boolean z2) {
        this.d = if5Var;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public rb0 a(SSLSocket sSLSocket) throws UnknownServiceException {
        rb0 rb0Var;
        int i;
        boolean z;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i2 = this.a;
        List list = (List) this.d;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                rb0Var = null;
                break;
            }
            rb0Var = (rb0) list.get(i2);
            if (rb0Var.b(sSLSocket)) {
                this.a = i2 + 1;
                break;
            }
            i2++;
        }
        if (rb0Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.c);
            sb.append(", modes=");
            sb.append(list);
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            String string = Arrays.toString(enabledProtocols2);
            string.getClass();
            sb.append(", supported protocols=");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i3 = this.a;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((rb0) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.b = z;
        boolean z2 = this.c;
        String[] strArr = rb0Var.d;
        String[] strArr2 = rb0Var.c;
        if (strArr2 != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            enabledCipherSuites2.getClass();
            enabledCipherSuites = k74.n(enabledCipherSuites2, strArr2, g30.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (strArr != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            enabledProtocols3.getClass();
            enabledProtocols = k74.n(enabledProtocols3, strArr, zd2.b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        w41 w41Var = g30.c;
        byte[] bArr = k74.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (w41Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            enabledCipherSuites.getClass();
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        du duVar = new du();
        duVar.a = rb0Var.a;
        duVar.c = strArr2;
        duVar.d = strArr;
        duVar.b = rb0Var.b;
        enabledCipherSuites.getClass();
        duVar.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        enabledProtocols.getClass();
        duVar.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        rb0 rb0VarA = duVar.a();
        if (rb0VarA.c() != null) {
            sSLSocket.setEnabledProtocols(rb0VarA.d);
        }
        if (rb0VarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(rb0VarA.c);
        }
        return rb0Var;
    }

    public void b(String str) {
        ((if5) this.d).y(this.a, this.b, this.c, str, null, null, null);
    }

    public void c(Object obj, String str) {
        ((if5) this.d).y(this.a, this.b, this.c, str, obj, null, null);
    }

    public void d(Object obj, Object obj2, String str) {
        ((if5) this.d).y(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public void e(String str, Object obj, Object obj2, Object obj3) {
        ((if5) this.d).y(this.a, this.b, this.c, str, obj, obj2, obj3);
    }

    public sb0(List list) {
        list.getClass();
        this.d = list;
    }
}
