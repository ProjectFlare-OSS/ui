package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wj2 extends zk2 {
    public static final wj2 c = new wj2(0, 2, 1);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        int i = ((am1) y40Var.e(0)).a;
        List list = (List) y40Var.e(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            ilVar.a(i3, obj);
            ilVar.k(i3, obj);
        }
    }
}
