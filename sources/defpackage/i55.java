package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i55 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final n55 f;

    public i55(ji5 ji5Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        n55 n55Var;
        n95.g(str2);
        n95.g(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.j.c(if5.x(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            n55Var = new n55(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.b("Param name can't be null");
                    it.remove();
                } else {
                    iu5 iu5Var = ji5Var.i;
                    ji5.j(iu5Var);
                    Object objW = iu5Var.w(bundle2.get(next), next);
                    if (objW == null) {
                        if5 if5Var3 = ji5Var.f;
                        ji5.l(if5Var3);
                        if5Var3.j.c(ji5Var.j.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        iu5 iu5Var2 = ji5Var.i;
                        ji5.j(iu5Var2);
                        iu5Var2.E(bundle2, next, objW);
                    }
                }
            }
            n55Var = new n55(bundle2);
        }
        this.f = n55Var;
    }

    public final i55 a(ji5 ji5Var, long j) {
        return new i55(ji5Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        String string = this.f.toString();
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        pk4.u(sb, "Event{appId='", str, "', name='", str2);
        return pk4.q(sb, "', params=", string, "}");
    }

    public i55(ji5 ji5Var, String str, String str2, String str3, long j, long j2, n55 n55Var) {
        n95.g(str2);
        n95.g(str3);
        n95.j(n55Var);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.j.d(if5.x(str2), if5.x(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f = n55Var;
    }
}
