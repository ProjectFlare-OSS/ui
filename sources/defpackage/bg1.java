package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bg1 {
    public static final be1[] a;
    public static final Map b;

    static {
        be1 be1Var = new be1(be1.i, "");
        ly lyVar = be1.f;
        be1 be1Var2 = new be1(lyVar, "GET");
        be1 be1Var3 = new be1(lyVar, "POST");
        ly lyVar2 = be1.g;
        be1 be1Var4 = new be1(lyVar2, "/");
        be1 be1Var5 = new be1(lyVar2, "/index.html");
        ly lyVar3 = be1.h;
        be1 be1Var6 = new be1(lyVar3, "http");
        be1 be1Var7 = new be1(lyVar3, "https");
        ly lyVar4 = be1.e;
        be1[] be1VarArr = {be1Var, be1Var2, be1Var3, be1Var4, be1Var5, be1Var6, be1Var7, new be1(lyVar4, "200"), new be1(lyVar4, "204"), new be1(lyVar4, "206"), new be1(lyVar4, "304"), new be1(lyVar4, "400"), new be1(lyVar4, "404"), new be1(lyVar4, "500"), new be1("accept-charset", ""), new be1("accept-encoding", "gzip, deflate"), new be1("accept-language", ""), new be1("accept-ranges", ""), new be1("accept", ""), new be1("access-control-allow-origin", ""), new be1("age", ""), new be1("allow", ""), new be1("authorization", ""), new be1("cache-control", ""), new be1("content-disposition", ""), new be1("content-encoding", ""), new be1("content-language", ""), new be1("content-length", ""), new be1("content-location", ""), new be1("content-range", ""), new be1("content-type", ""), new be1("cookie", ""), new be1("date", ""), new be1("etag", ""), new be1("expect", ""), new be1("expires", ""), new be1("from", ""), new be1("host", ""), new be1("if-match", ""), new be1("if-modified-since", ""), new be1("if-none-match", ""), new be1("if-range", ""), new be1("if-unmodified-since", ""), new be1("last-modified", ""), new be1("link", ""), new be1("location", ""), new be1("max-forwards", ""), new be1("proxy-authenticate", ""), new be1("proxy-authorization", ""), new be1("range", ""), new be1("referer", ""), new be1("refresh", ""), new be1("retry-after", ""), new be1("server", ""), new be1("set-cookie", ""), new be1("strict-transport-security", ""), new be1("transfer-encoding", ""), new be1("user-agent", ""), new be1("vary", ""), new be1("via", ""), new be1("www-authenticate", "")};
        a = be1VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(be1VarArr[i].a)) {
                linkedHashMap.put(be1VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(ly lyVar) {
        lyVar.getClass();
        int iA = lyVar.a();
        for (int i = 0; i < iA; i++) {
            byte bD = lyVar.d(i);
            if (65 <= bD && bD < 91) {
                zz0.j("PROTOCOL_ERROR response malformed: mixed case name: ".concat(lyVar.h()));
                return;
            }
        }
    }
}
