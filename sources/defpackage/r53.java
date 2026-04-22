package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r53 {
    public ih1 a;
    public v53 d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public te2 c = new te2(25);

    public final s53 a() {
        Map mapUnmodifiableMap;
        ih1 ih1Var = this.a;
        if (ih1Var == null) {
            xw.p("url == null");
            return null;
        }
        String str = this.b;
        ge1 ge1VarQ = this.c.q();
        v53 v53Var = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = k74.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = dw0.a;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            mapUnmodifiableMap.getClass();
        }
        return new s53(ih1Var, str, ge1VarQ, v53Var, mapUnmodifiableMap);
    }

    public final void b(String str, String str2) {
        str2.getClass();
        te2 te2Var = this.c;
        te2Var.getClass();
        sg0.m(str);
        sg0.o(str2, str);
        te2Var.y(str);
        te2Var.o(str, str2);
    }

    public final void c(String str, v53 v53Var) {
        str.getClass();
        if (str.length() <= 0) {
            xw.l("method.isEmpty() == true");
            return;
        }
        if (v53Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                xw.o(s82.q("method ", str, " must have a request body."));
                return;
            }
        } else if (!rx.G(str)) {
            xw.o(s82.q("method ", str, " must not have a request body."));
            return;
        }
        this.b = str;
        this.d = v53Var;
    }

    public final void d(Class cls, Object obj) {
        cls.getClass();
        LinkedHashMap linkedHashMap = this.e;
        if (obj == null) {
            linkedHashMap.remove(cls);
            return;
        }
        if (linkedHashMap.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = this.e;
        Object objCast = cls.cast(obj);
        objCast.getClass();
        linkedHashMap2.put(cls, objCast);
    }

    public final void e(String str) {
        str.getClass();
        if (is3.K(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (is3.K(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        hh1 hh1Var = new hh1(0);
        hh1Var.e(null, str);
        this.a = hh1Var.b();
    }
}
