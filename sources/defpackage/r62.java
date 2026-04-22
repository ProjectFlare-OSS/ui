package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r62 {
    public final Context a;
    public final ye2 b;
    public final ju c = new ju(this);
    public ye2 d;
    public m62 e;
    public boolean f;
    public gv g;
    public boolean h;

    public r62(Context context, ye2 ye2Var) {
        if (context == null) {
            xw.l("context must not be null");
            throw null;
        }
        this.a = context;
        if (ye2Var != null) {
            this.b = ye2Var;
        } else {
            this.b = new ye2(28, new ComponentName(context, getClass()));
        }
    }

    public o62 a(String str, q62 q62Var) {
        if (str != null) {
            return null;
        }
        xw.l("initialMemberRouteId cannot be null.");
        return null;
    }

    public p62 b(String str) {
        if (str != null) {
            return null;
        }
        xw.l("routeId cannot be null");
        return null;
    }

    public p62 c(String str, q62 q62Var) {
        return b(str);
    }

    public p62 d(String str, String str2) {
        if (str == null) {
            xw.l("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return c(str, q62.b);
        }
        xw.l("routeGroupId cannot be null");
        return null;
    }

    public abstract void e(m62 m62Var);

    public final void f(gv gvVar) {
        y62.a();
        if (this.g != gvVar) {
            this.g = gvVar;
            if (this.h) {
                return;
            }
            this.h = true;
            this.c.sendEmptyMessage(1);
        }
    }

    public final void g(m62 m62Var) {
        y62.a();
        if (Objects.equals(this.e, m62Var)) {
            return;
        }
        this.e = m62Var;
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.sendEmptyMessage(2);
    }
}
