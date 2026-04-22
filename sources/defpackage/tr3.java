package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tr3 implements Callable {
    public final InputStream a;
    public final List b;
    public final /* synthetic */ int c;

    public tr3(InputStream inputStream, List list, int i) {
        this.c = i;
        this.a = inputStream;
        this.b = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(boolean r8) throws java.io.IOException {
        /*
            r7 = this;
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.io.InputStream r2 = r7.a
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r2, r3)
            r0.<init>(r1)
        Le:
            java.lang.String r1 = r0.readLine()
            r2 = 0
            if (r1 != 0) goto L16
            goto L36
        L16:
            int r3 = r1.length()
            java.lang.String r4 = defpackage.jr2.g
            int r5 = r3 + (-36)
            boolean r4 = r1.startsWith(r4, r5)
            if (r4 == 0) goto L2d
            r6 = 36
            if (r3 != r6) goto L29
            goto L36
        L29:
            java.lang.String r1 = r1.substring(r2, r5)
        L2d:
            java.util.List r2 = r7.b
            if (r2 == 0) goto L34
            r2.add(r1)
        L34:
            r2 = r4 ^ 1
        L36:
            if (r2 != 0) goto Le
            if (r8 == 0) goto L3f
            java.lang.String r7 = r0.readLine()
            return r7
        L3f:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr3.a(boolean):java.lang.String");
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        int i;
        switch (this.c) {
            case 0:
                a(false);
                return null;
            default:
                String strA = a(true);
                if (strA == null) {
                    i = 1;
                } else {
                    try {
                        i = Integer.parseInt(strA);
                    } catch (NumberFormatException unused) {
                        return 1;
                    }
                }
                return Integer.valueOf(i);
        }
    }
}
