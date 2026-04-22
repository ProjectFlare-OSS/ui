package ads_mobile_sdk;

import defpackage.k74;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uv0 {
    public final URL a;
    public final String b;
    public final Map c;
    public final byte[] d;
    public final wi0 e;

    public uv0(URL url, String str, Map map, byte[] bArr, wi0 wi0Var) {
        this.a = url;
        this.b = str;
        this.c = map;
        this.d = bArr;
        this.e = wi0Var;
    }

    public final byte[] a() {
        return this.d;
    }

    public final wi0 b() {
        return this.e;
    }

    public final Map c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final URL e() {
        return this.a;
    }

    public final tv0 f() {
        return new tv0(this);
    }

    public final defpackage.s53 g() {
        defpackage.r53 r53Var = new defpackage.r53();
        URL url = this.a;
        url.getClass();
        String string = url.toString();
        string.getClass();
        defpackage.hh1 hh1Var = new defpackage.hh1(0);
        defpackage.u53 u53Var = null;
        hh1Var.e(null, string);
        r53Var.a = hh1Var.b();
        String str = this.b;
        byte[] bArr = this.d;
        if (bArr != null) {
            int length = bArr.length;
            k74.b(bArr.length, 0L, length);
            u53Var = new defpackage.u53(length, bArr);
        }
        r53Var.c(str, u53Var);
        for (Map.Entry entry : this.c.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            str2.getClass();
            str3.getClass();
            r53Var.c.c(str2, str3);
        }
        return r53Var.a();
    }

    public final String toString() {
        return "HttpRequest{method=" + this.b + ", url=" + this.a + ", headers=" + this.c + "}";
    }
}
