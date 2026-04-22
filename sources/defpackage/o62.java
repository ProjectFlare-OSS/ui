package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o62 extends p62 {
    public final Object a = new Object();
    public Executor b;
    public wa1 c;
    public l62 d;
    public ArrayList e;

    public final void j(l62 l62Var, ArrayList arrayList) {
        if (l62Var == null) {
            ki4.q("groupRoute must not be null");
            return;
        }
        synchronized (this.a) {
            try {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new mm0(this, this.c, l62Var, arrayList, 3));
                } else {
                    this.d = l62Var;
                    this.e = new ArrayList(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
