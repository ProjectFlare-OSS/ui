package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl5 {
    public final ji5 a;

    public gl5(ji5 ji5Var) {
        this.a = ji5Var;
    }

    public boolean a() {
        if5 if5Var = this.a.f;
        ji5.l(if5Var);
        return Log.isLoggable(if5Var.z(), 3);
    }

    public void b(String str, Bundle bundle) {
        String string;
        ji5 ji5Var = this.a;
        ci5 ci5Var = ji5Var.g;
        ug5 ug5Var = ji5Var.e;
        ji5.l(ci5Var);
        ci5Var.p();
        if (ji5Var.d()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ji5.j(ug5Var);
        ug5Var.x.c(string);
        mg5 mg5Var = ug5Var.y;
        ji5Var.k.getClass();
        mg5Var.b(System.currentTimeMillis());
    }

    public boolean c() {
        if (!d()) {
            return false;
        }
        ji5 ji5Var = this.a;
        ji5Var.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        return jCurrentTimeMillis - ug5Var.y.a() > ji5Var.d.w(null, nd5.j0);
    }

    public boolean d() {
        ug5 ug5Var = this.a.e;
        ji5.j(ug5Var);
        return ug5Var.y.a() > 0;
    }

    public gl5(hl5 hl5Var, ji5 ji5Var) {
        this.a = ji5Var;
    }
}
