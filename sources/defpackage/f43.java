package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f43 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g43 b;

    public /* synthetic */ f43(g43 g43Var, int i) {
        this.a = i;
        this.b = g43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        g43 g43Var = this.b;
        switch (i) {
            case 0:
                SparseArray sparseArray = g43Var.h;
                int size = sparseArray.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((j43) sparseArray.valueAt(i2)).getClass();
                    j43.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                m43 m43Var = g43Var.i;
                if (m43Var.n == g43Var) {
                    m43Var.j();
                }
                break;
        }
    }
}
