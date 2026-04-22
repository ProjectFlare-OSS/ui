package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vu5 extends ib1 {
    public final HashMap d = new HashMap();
    public final Context e;
    public volatile i43 f;
    public final b93 g;
    public final long h;
    public final long i;

    public vu5(Context context, Looper looper) {
        em emVar = new em(2, this);
        this.e = context.getApplicationContext();
        i43 i43Var = new i43(looper, emVar);
        Looper.getMainLooper();
        this.f = i43Var;
        this.g = b93.r();
        this.h = 5000L;
        this.i = 300000L;
    }

    @Override // defpackage.ib1
    public final pb0 b(kq5 kq5Var, ta5 ta5Var, String str, Executor executor) {
        pb0 pb0VarA;
        HashMap map = this.d;
        synchronized (map) {
            try {
                ur5 ur5Var = (ur5) map.get(kq5Var);
                if (executor == null) {
                    executor = null;
                }
                if (ur5Var == null) {
                    ur5Var = new ur5(this, kq5Var);
                    ur5Var.a.put(ta5Var, ta5Var);
                    pb0VarA = ur5Var.a(executor, str);
                    map.put(kq5Var, ur5Var);
                } else {
                    this.f.removeMessages(0, kq5Var);
                    if (ur5Var.a.containsKey(ta5Var)) {
                        String string = kq5Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    ur5Var.a.put(ta5Var, ta5Var);
                    int i = ur5Var.b;
                    if (i == 1) {
                        ta5Var.onServiceConnected(ur5Var.f, ur5Var.d);
                    } else if (i == 2) {
                        pb0VarA = ur5Var.a(executor, str);
                    }
                    pb0VarA = null;
                }
                if (ur5Var.c) {
                    return pb0.k;
                }
                if (pb0VarA == null) {
                    pb0VarA = new pb0(-1, null, null);
                }
                return pb0VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
