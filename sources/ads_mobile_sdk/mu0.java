package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.cs3;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mu0 {
    public static final Pattern c;
    public static final Pattern d;
    public static final Pattern e;
    public static final Pattern f;
    public final cm0 a;
    public final String b;

    static {
        Pattern patternCompile = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);
        patternCompile.getClass();
        c = patternCompile;
        Pattern patternCompile2 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);
        patternCompile2.getClass();
        d = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>[.\\s]*<\\s*html[^>]*>", 2);
        patternCompile3.getClass();
        e = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>[.\\s]*<\\s*html[^>]*>[.\\s]*<\\s*head[^>]*>", 2);
        patternCompile4.getClass();
        f = patternCompile4;
    }

    public mu0(cm0 cm0Var, String str) {
        cm0Var.getClass();
        str.getClass();
        this.a = cm0Var;
        this.b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[PHI: r0
      0x005a: PHI (r0v4 java.lang.Integer) = (r0v3 java.lang.Integer), (r0v10 java.lang.Integer), (r0v17 java.lang.Integer) binds: [B:7:0x0021, B:13:0x003d, B:19:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r4, java.util.List r5) {
        /*
            r4.getClass()
            r5.getClass()
            java.util.regex.Pattern r0 = ads_mobile_sdk.mu0.f
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r0.getClass()
            boolean r1 = r0.find()
            r2 = 0
            if (r1 == 0) goto L1f
            int r0 = r0.end()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L20
        L1f:
            r0 = r2
        L20:
            r1 = 0
            if (r0 == 0) goto L24
            goto L5a
        L24:
            java.util.regex.Pattern r0 = ads_mobile_sdk.mu0.e
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r0.getClass()
            boolean r3 = r0.find()
            if (r3 == 0) goto L3c
            int r0 = r0.end()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L3d
        L3c:
            r0 = r2
        L3d:
            if (r0 == 0) goto L40
            goto L5a
        L40:
            java.util.regex.Pattern r0 = ads_mobile_sdk.mu0.d
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r0.getClass()
            boolean r3 = r0.find()
            if (r3 == 0) goto L57
            int r0 = r0.end()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L57:
            if (r2 == 0) goto L5f
            r0 = r2
        L5a:
            int r0 = r0.intValue()
            goto L6d
        L5f:
            java.util.regex.Pattern r0 = ads_mobile_sdk.mu0.c
            java.util.regex.Matcher r0 = r0.matcher(r4)
            boolean r0 = r0.find()
            if (r0 == 0) goto L6c
            return r4
        L6c:
            r0 = r1
        L6d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = r4.substring(r1, r0)
            r2.append(r1)
            java.util.Iterator r5 = r5.iterator()
        L7d:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            r2.append(r1)
            goto L7d
        L8d:
            java.lang.String r4 = r4.substring(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.mu0.a(java.lang.String, java.util.List):java.lang.String");
    }

    public final String a() {
        return a("MRAID_ENV", bs3.i0("\n      {\"version\": \"" + this.a.P() + "\", \"sdk\": \"Google Mobile Ads\", \"sdkVersion\": \"" + this.b + "\"}\n    ").toString());
    }

    public final String a(h1 h1Var) {
        cx cxVar;
        h1Var.getClass();
        if (!this.a.T() || !h1Var.N) {
            return null;
        }
        tz1 tz1Var = h1Var.R;
        if (!tz1Var.c) {
            return null;
        }
        if (tz1Var.a == sz1.VIDEO) {
            cxVar = cx.e;
        } else {
            cxVar = cx.c;
        }
        return a("GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV", cs3.B("\n      {\"creativeType\": \"" + cxVar + "\", \"contentUrl\": \"" + h1Var.x + "\"}\n    "));
    }

    public static String a(String str, String str2) {
        return bs3.i0("\n      <script>Object.defineProperty(window,'" + str + "',{get:function(){return " + str2 + "}});</script>\n    ").toString();
    }
}
