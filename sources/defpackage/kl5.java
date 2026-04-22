package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kl5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ do5 b;

    public /* synthetic */ kl5(do5 do5Var, int i) {
        this.a = i;
        this.b = do5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        do5 do5Var = this.b;
        switch (i) {
            case 0:
                do5Var.M();
                break;
            case 1:
                gl5 gl5Var = do5Var.s;
                ji5 ji5Var = gl5Var.a;
                ci5 ci5Var = ji5Var.g;
                do5 do5Var2 = ji5Var.m;
                ug5 ug5Var = ji5Var.e;
                ji5.l(ci5Var);
                ci5Var.p();
                if (gl5Var.d()) {
                    if (gl5Var.c()) {
                        ji5.j(ug5Var);
                        ug5Var.x.c(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        ji5.k(do5Var2);
                        do5Var2.w("auto", "_cmpx", bundle);
                    } else {
                        ji5.j(ug5Var);
                        xt xtVar = ug5Var.x;
                        String strB = xtVar.b();
                        if (TextUtils.isEmpty(strB)) {
                            if5 if5Var = ji5Var.f;
                            ji5.l(if5Var);
                            if5Var.h.b("Cache still valid but referrer not found");
                        } else {
                            long j = 3600000;
                            long jA = ug5Var.y.a() / 3600000;
                            Uri uri = Uri.parse(strB);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                                j = j;
                            }
                            ((Bundle) pair.second).putLong("_cc", (jA - 1) * j);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            ji5.k(do5Var2);
                            do5Var2.w(str2, "_cmp", (Bundle) pair.second);
                        }
                        xtVar.c(null);
                    }
                    ji5.j(ug5Var);
                    ug5Var.y.b(0L);
                    break;
                }
                break;
            case 2:
                do5Var.p();
                ji5 ji5Var2 = (ji5) do5Var.b;
                ug5 ug5Var2 = ji5Var2.e;
                if5 if5Var2 = ji5Var2.f;
                ji5.j(ug5Var2);
                gg5 gg5Var = ug5Var2.u;
                if (gg5Var.a()) {
                    ji5.l(if5Var2);
                    if5Var2.n.b("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    mg5 mg5Var = ug5Var2.v;
                    long jA2 = mg5Var.a();
                    mg5Var.b(1 + jA2);
                    if (jA2 >= 5) {
                        ji5.l(if5Var2);
                        if5Var2.j.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        gg5Var.b(true);
                    } else {
                        if (do5Var.u == null) {
                            do5Var.u = new ml5(do5Var, ji5Var2, 3);
                        }
                        do5Var.u.b(0L);
                    }
                }
                break;
            default:
                do5Var.M();
                break;
        }
    }
}
