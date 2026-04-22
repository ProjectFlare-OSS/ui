package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o92 {
    public final SparseArray a;
    public k44 b;

    public o92(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(k44 k44Var, int i, int i2) {
        int iA = k44Var.a(i);
        SparseArray sparseArray = this.a;
        o92 o92Var = sparseArray == null ? null : (o92) sparseArray.get(iA);
        if (o92Var == null) {
            o92Var = new o92(1);
            sparseArray.put(k44Var.a(i), o92Var);
        }
        if (i2 > i) {
            o92Var.a(k44Var, i + 1, i2);
        } else {
            o92Var.b = k44Var;
        }
    }
}
