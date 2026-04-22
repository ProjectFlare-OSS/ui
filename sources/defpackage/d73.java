package defpackage;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d73 {
    public static final uj1 a = uj1.q(4, "br", "deflate", "gzip", "x-gzip");
    public static final sp3 b;

    static {
        sp3 sp3VarA = sp3.a(',');
        c20 c20Var = c20.i;
        c20Var.getClass();
        b = new sp3(sp3VarA.c, true, c20Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static y63 a(s53 s53Var, UrlResponseInfo urlResponseInfo, ap3 ap3Var) {
        long j;
        List<String> list;
        y63 y63Var = new y63();
        List<String> list2 = urlResponseInfo.getAllHeaders().get("Content-Type");
        w13 w13Var = null;
        e72VarO = null;
        e72 e72VarO = null;
        String str = (list2 == null || list2.isEmpty()) ? null : (String) n95.v(list2);
        ArrayList arrayList = new ArrayList();
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        List<String> list3 = Collections.EMPTY_LIST;
        List<String> list4 = allHeaders.get("Content-Encoding");
        if (list4 == null) {
            list3.getClass();
        } else {
            list3 = list4;
        }
        for (String str2 : list3) {
            sp3 sp3Var = b;
            sp3Var.getClass();
            str2.getClass();
            cw2 cw2Var = new cw2(sp3Var, str2);
            if (cw2Var instanceof Collection) {
                arrayList.addAll((Collection) cw2Var);
            } else {
                Iterator it = cw2Var.iterator();
                while (true) {
                    qp3 qp3Var = (qp3) it;
                    if (qp3Var.hasNext()) {
                        arrayList.add(qp3Var.next());
                    }
                }
            }
        }
        boolean z = true;
        if (!arrayList.isEmpty() && a.containsAll(arrayList)) {
            z = false;
        }
        String str3 = (!z || (list = urlResponseInfo.getAllHeaders().get("Content-Length")) == null || list.isEmpty()) ? null : (String) n95.v(list);
        if (ap3Var != null) {
            int httpStatusCode = urlResponseInfo.getHttpStatusCode();
            if (s53Var.b.equals("HEAD")) {
                j = 0;
            } else {
                long j2 = -1;
                if (str3 != null) {
                    try {
                        j2 = Long.parseLong(str3);
                    } catch (NumberFormatException unused) {
                    }
                }
                j = j2;
            }
            if ((httpStatusCode == 204 || httpStatusCode == 205) && j > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + String.valueOf(httpStatusCode).length() + 35);
                sb.append("HTTP ");
                sb.append(httpStatusCode);
                sb.append(" had non-zero Content-Length: ");
                sb.append(str3);
                throw new ProtocolException(sb.toString());
            }
            if (str != null) {
                Pattern pattern = e72.d;
                try {
                    e72VarO = jw.o(str);
                } catch (IllegalArgumentException unused2) {
                }
            }
            w13Var = new w13(e72VarO, j, new m13(ap3Var), 1);
        }
        s53Var.getClass();
        y63Var.a = s53Var;
        y63Var.c = urlResponseInfo.getHttpStatusCode();
        String httpStatusText = urlResponseInfo.getHttpStatusText();
        httpStatusText.getClass();
        y63Var.d = httpStatusText;
        String negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
        boolean zContains = negotiatedProtocol.contains("quic");
        wy2 wy2Var = wy2.g;
        if (!zContains && !negotiatedProtocol.contains("h3")) {
            boolean zContains2 = negotiatedProtocol.contains("spdy");
            wy2Var = wy2.e;
            if (!zContains2 && !negotiatedProtocol.contains("h2")) {
                wy2Var = negotiatedProtocol.contains("http/1.1") ? wy2.c : wy2.b;
            }
        }
        y63Var.b = wy2Var;
        y63Var.g = w13Var;
        for (Map.Entry<String, String> entry : urlResponseInfo.getAllHeadersAsList()) {
            if (z || (!um1.i(entry.getKey(), "Content-Length") && !um1.i(entry.getKey(), "Content-Encoding"))) {
                String key = entry.getKey();
                String value = entry.getValue();
                key.getClass();
                value.getClass();
                y63Var.f.c(key, value);
            }
        }
        return y63Var;
    }
}
