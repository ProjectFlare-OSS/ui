package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a93 implements u52 {
    public static final a93 b = new a93(0);
    public final /* synthetic */ int a;

    public /* synthetic */ a93(int i) {
        this.a = i;
    }

    @Override // defpackage.u52
    public final s02 a(t02 t02Var, List list, long j) {
        switch (this.a) {
            case 0:
                int size = list.size();
                dw0 dw0Var = dw0.a;
                if (size == 0) {
                    return t02Var.k0(dd0.g(j), dd0.f(j), dw0Var, yc.G);
                }
                if (size == 1) {
                    rs2 rs2VarP = ((p52) list.get(0)).p(j);
                    return t02Var.k0(gd0.e(rs2VarP.b, j), gd0.d(rs2VarP.c, j), dw0Var, new sc(rs2VarP, 1));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    rs2 rs2VarP2 = ((p52) list.get(i)).p(j);
                    iMax = Math.max(rs2VarP2.b, iMax);
                    iMax2 = Math.max(rs2VarP2.c, iMax2);
                    arrayList.add(rs2VarP2);
                }
                return t02Var.k0(gd0.e(iMax, j), gd0.d(iMax2, j), dw0Var, new eb(16, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
