package ads_mobile_sdk;

import defpackage.ei4;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dh1 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(defpackage.mk4 r19, java.lang.StringBuilder r20, int r21) {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dh1.a(mk4, java.lang.StringBuilder, int):void");
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        int i2;
        String strReplace;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i3 = i;
        while (true) {
            int i4 = 80;
            if (i3 <= 0) {
                break;
            }
            char[] cArr = a;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(cArr, 0, i4);
            i3 -= i4;
        }
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i5 = 1; i5 < str.length(); i5++) {
                char cCharAt = str.charAt(i5);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            String strReplace2 = (String) obj;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (i2 = 0; i2 < strReplace2.length(); i2++) {
                char cCharAt2 = strReplace2.charAt(i2);
                if (cCharAt2 < ' ' || cCharAt2 > '~') {
                    strReplace = ei4.b(strReplace2.getBytes(StandardCharsets.UTF_8));
                    break;
                }
                if (cCharAt2 == '\"') {
                    z3 = true;
                } else if (cCharAt2 == '\'') {
                    z2 = true;
                } else if (cCharAt2 == '\\') {
                    z = true;
                }
            }
            if (z) {
                strReplace2 = strReplace2.replace("\\", "\\\\");
            }
            strReplace = z2 ? strReplace2.replace("'", "\\'") : strReplace2;
            if (z3) {
                strReplace = strReplace.replace("\"", "\\\"");
            }
            sb.append(strReplace);
            sb.append('\"');
            return;
        }
        if (obj instanceof go) {
            sb.append(": \"");
            sb.append(ei4.b(((go) obj).c()));
            sb.append('\"');
            return;
        }
        if (obj instanceof ro0) {
            sb.append(" {");
            a((ro0) obj, sb, i + 2);
            sb.append("\n");
            while (i > 0) {
                char[] cArr2 = a;
                int i6 = i > 80 ? 80 : i;
                sb.append(cArr2, 0, i6);
                i -= i6;
            }
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i7 = i + 2;
            a(sb, i7, "key", entry.getKey());
            a(sb, i7, "value", entry.getValue());
            sb.append("\n");
            while (i > 0) {
                char[] cArr3 = a;
                int i8 = i > 80 ? 80 : i;
                sb.append(cArr3, 0, i8);
                i -= i8;
            }
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj);
    }
}
