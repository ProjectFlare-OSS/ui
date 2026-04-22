package ads_mobile_sdk;

import defpackage.s82;
import defpackage.xw;
import java.net.URL;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tv0 {
    public URL a;
    public String b;
    public final LinkedHashMap c;
    public byte[] d;
    public final wi0 e;

    public tv0(uv0 uv0Var) {
        uv0Var.getClass();
        this.b = "GET";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.c = linkedHashMap;
        this.a = uv0Var.e();
        this.b = uv0Var.d();
        linkedHashMap.putAll(uv0Var.c());
        this.d = uv0Var.a();
        this.e = uv0Var.b();
    }

    public final tv0 a(String str, byte[] bArr) {
        str.getClass();
        if (str.length() <= 0) {
            xw.l("HTTP method must not be empty");
            return null;
        }
        if (bArr == null && (str.equals("POST") || str.equals("PUT") || str.equals("PATCH"))) {
            xw.o(s82.q("Method ", str, " must have a request body."));
            return null;
        }
        this.b = str;
        this.d = bArr;
        return this;
    }

    public final tv0 b(String str, byte[] bArr) {
        bArr.getClass();
        str.getClass();
        tv0 tv0VarA = a("POST", bArr);
        tv0VarA.c.put("Content-Type", str);
        return tv0VarA;
    }

    public final tv0 b() {
        return a("GET", (byte[]) null);
    }

    public final tv0 b(String str) {
        str.getClass();
        this.a = new URL(str);
        return this;
    }

    public tv0() {
        this.b = "GET";
        this.c = new LinkedHashMap();
    }

    public final uv0 a() {
        URL url = this.a;
        if (url != null) {
            return new uv0(url, this.b, defpackage.y32.P(this.c), this.d, this.e);
        }
        xw.p("HttpRequest.Builder: URL must be set before calling build()");
        return null;
    }

    public final tv0 a(String str, String str2) {
        str.getClass();
        str2.getClass();
        String str3 = (String) this.c.get(str);
        LinkedHashMap linkedHashMap = this.c;
        if (str3 != null) {
            str2 = s82.y(str3, ", ", str2);
        }
        linkedHashMap.put(str, str2);
        return this;
    }

    public final void a(String str) {
        str.getClass();
        this.c.remove(str);
    }

    public final void a(URL url) {
        url.getClass();
        this.a = url;
    }
}
