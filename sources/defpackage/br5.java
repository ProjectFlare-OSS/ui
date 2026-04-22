package defpackage;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class br5 extends ys5 {
    public final HashMap e;
    public final mg5 f;
    public final mg5 g;
    public final mg5 h;
    public final mg5 i;
    public final mg5 j;
    public final mg5 k;

    public br5(ut5 ut5Var) {
        super(ut5Var);
        this.e = new HashMap();
        ug5 ug5Var = ((ji5) this.b).e;
        ji5.j(ug5Var);
        this.f = new mg5(ug5Var, "last_delete_stale", 0L);
        ug5 ug5Var2 = ((ji5) this.b).e;
        ji5.j(ug5Var2);
        this.g = new mg5(ug5Var2, "last_delete_stale_batch", 0L);
        ug5 ug5Var3 = ((ji5) this.b).e;
        ji5.j(ug5Var3);
        this.h = new mg5(ug5Var3, "backoff", 0L);
        ug5 ug5Var4 = ((ji5) this.b).e;
        ji5.j(ug5Var4);
        this.i = new mg5(ug5Var4, "last_upload", 0L);
        ug5 ug5Var5 = ((ji5) this.b).e;
        ji5.j(ug5Var5);
        this.j = new mg5(ug5Var5, "last_upload_attempt", 0L);
        ug5 ug5Var6 = ((ji5) this.b).e;
        ji5.j(ug5Var6);
        this.k = new mg5(ug5Var6, "midnight_offset", 0L);
    }

    @Override // defpackage.ys5
    public final void s() {
    }

    public final Pair t(String str) {
        ar5 ar5Var;
        r7 r7VarA;
        p();
        ji5 ji5Var = (ji5) this.b;
        ke1 ke1Var = ji5Var.k;
        u35 u35Var = ji5Var.d;
        ke1Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.e;
        ar5 ar5Var2 = (ar5) map.get(str);
        if (ar5Var2 != null && jElapsedRealtime < ar5Var2.c) {
            return new Pair(ar5Var2.a, Boolean.valueOf(ar5Var2.b));
        }
        long jW = u35Var.w(str, nd5.b) + jElapsedRealtime;
        try {
            try {
                r7VarA = s7.a(ji5Var.a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (ar5Var2 != null && jElapsedRealtime < ar5Var2.c + u35Var.w(str, nd5.c)) {
                    return new Pair(ar5Var2.a, Boolean.valueOf(ar5Var2.b));
                }
                r7VarA = null;
            }
        } catch (Exception e) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.n.c(e, "Unable to get advertising id");
            ar5Var = new ar5(jW, false, "");
        }
        if (r7VarA == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String str2 = r7VarA.a;
        ar5Var = str2 != null ? new ar5(jW, r7VarA.b, str2) : new ar5(jW, r7VarA.b, "");
        map.put(str, ar5Var);
        return new Pair(ar5Var.a, Boolean.valueOf(ar5Var.b));
    }

    public final String u(String str, boolean z) {
        p();
        String str2 = z ? (String) t(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestG = iu5.G();
        if (messageDigestG == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestG.digest(str2.getBytes())));
    }
}
