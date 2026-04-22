package defpackage;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class za0 {
    public static final Pattern e;
    public static final Pattern f;
    public final HashSet a = new HashSet();
    public final Executor b;
    public final ra0 c;
    public final ra0 d;

    static {
        Charset.forName("UTF-8");
        e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public za0(Executor executor, ra0 ra0Var, ra0 ra0Var2) {
        this.b = executor;
        this.c = ra0Var;
        this.d = ra0Var2;
    }

    public static void b(String str, String str2) {
        Log.w("FirebaseRemoteConfig", s82.r("No value of type '", str2, "' exists for parameter key '", str, "'."));
    }

    public final void a(String str, ta0 ta0Var) {
        if (ta0Var == null) {
            return;
        }
        synchronized (this.a) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    this.b.execute(new ya0((b53) it.next(), str, ta0Var, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
