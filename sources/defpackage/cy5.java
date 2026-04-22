package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cy5 extends uv1 {
    public final ArrayList b;

    public cy5(zv1 zv1Var) {
        super(zv1Var);
        this.b = new ArrayList();
        zv1Var.a("TaskOnStopCallback", this);
    }

    @Override // defpackage.uv1
    public final void h() {
        ArrayList arrayList = this.b;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uu5 uu5Var = (uu5) ((WeakReference) obj).get();
                    if (uu5Var != null) {
                        uu5Var.g();
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
