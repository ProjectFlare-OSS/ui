package defpackage;

import android.os.Trace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p63 {
    public final HashMap a;

    public p63() {
        this.a = new HashMap();
    }

    public static int[] a(String str) {
        try {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Version string is empty");
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            int iCountTokens = stringTokenizer.countTokens();
            int[] iArr = new int[iCountTokens];
            for (int i = 0; i < iCountTokens; i++) {
                iArr[i] = Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(s82.q("Unable to parse HTTP flags version string: `", str, "`"), e);
        }
    }

    public static p63 b(g21 g21Var, String str, boolean z) {
        ud3.b("Cronet ResolvedFlags#resolve");
        try {
            a(str);
            HashMap map = new HashMap();
            for (Map.Entry entry : Collections.unmodifiableMap(g21Var.e).entrySet()) {
                try {
                    Iterator it = ((d21) entry.getValue()).e.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        if (z) {
                            throw null;
                        }
                        throw null;
                    }
                } catch (RuntimeException e) {
                    throw new IllegalArgumentException("Unable to resolve HTTP flag `" + ((String) entry.getKey()) + "`", e);
                }
            }
            p63 p63Var = new p63(map);
            Trace.endSection();
            return p63Var;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public p63(HashMap map) {
        this.a = map;
    }
}
