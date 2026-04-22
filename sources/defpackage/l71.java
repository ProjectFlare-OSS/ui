package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l71 implements k71 {
    public final int a;
    public final /* synthetic */ m71 b;

    public l71(m71 m71Var, int i) {
        this.b = m71Var;
        this.a = i;
    }

    @Override // defpackage.k71
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        m71 m71Var = this.b;
        w61 w61Var = m71Var.w;
        int i = this.a;
        if (w61Var == null || i >= 0 || !w61Var.p().Q(-1, 0)) {
            return m71Var.R(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
