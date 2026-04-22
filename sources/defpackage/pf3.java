package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pf3 {
    public final kf3 a;
    public final tb2 b;

    public pf3(of3 of3Var, ul1 ul1Var) {
        this.a = of3Var.d;
        this.b = new tb2(of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0).size());
        List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            of3 of3Var2 = (of3) listI.get(i);
            if (ul1Var.a(of3Var2.g)) {
                this.b.a(of3Var2.g);
            }
        }
    }
}
