package defpackage;

import android.content.Context;
import android.os.UserManager;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zl0 implements le1, me1 {
    public final lu1 a;
    public final Context b;
    public final az2 c;
    public final Set d;
    public final Executor e;

    public zl0(Context context, String str, Set set, az2 az2Var, Executor executor) {
        this.a = new lu1(new v80(1, context, str));
        this.d = set;
        this.e = executor;
        this.c = az2Var;
        this.b = context;
    }

    public final ey5 a() {
        return !((UserManager) this.b.getSystemService(UserManager.class)).isUserUnlocked() ? wx4.A("") : wx4.q(new yl0(this, 0), this.e);
    }

    public final void b() {
        if (this.d.size() <= 0) {
            wx4.A(null);
        } else if (((UserManager) this.b.getSystemService(UserManager.class)).isUserUnlocked()) {
            wx4.q(new yl0(this, 1), this.e);
        } else {
            wx4.A(null);
        }
    }
}
