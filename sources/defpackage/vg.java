package defpackage;

import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg {
    public static final ThreadLocal i = new ThreadLocal();
    public final ly2 e;
    public ly2 h;
    public final ul3 a = new ul3(0);
    public final ArrayList b = new ArrayList();
    public final b93 c = new b93(6, this);
    public final d5 d = new d5(5, this);
    public boolean f = false;
    public float g = 1.0f;

    public vg(ly2 ly2Var) {
        this.e = ly2Var;
    }

    public final boolean a() {
        ly2 ly2Var = this.e;
        ly2Var.getClass();
        return Thread.currentThread() == ((Looper) ly2Var.c).getThread();
    }
}
