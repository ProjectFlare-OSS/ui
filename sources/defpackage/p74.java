package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p74 {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static p74 c;
    public final u11 a;

    public p74(u11 u11Var) {
        this.a = u11Var;
    }

    public final boolean a(uo uoVar) {
        if (TextUtils.isEmpty(uoVar.c)) {
            return true;
        }
        long j = uoVar.f + uoVar.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
