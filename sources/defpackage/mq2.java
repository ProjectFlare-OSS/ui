package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mq2 {
    public final k01 a;
    public final ArrayList b;
    public final int[] c;

    public mq2(k01 k01Var) {
        k01Var.getClass();
        this.a = k01Var;
        this.b = new ArrayList();
        this.c = new int[nq2.g.a()];
    }

    public final void a(lq2 lq2Var) {
        int i;
        nq2 nq2Var = lq2Var.h;
        int iOrdinal = nq2Var.ordinal();
        int iOrdinal2 = nq2Var.ordinal();
        k01 k01Var = this.a;
        if (iOrdinal2 == 0) {
            i = k01Var.j;
        } else if (iOrdinal2 == 1) {
            i = k01Var.k;
        } else if (iOrdinal2 == 2) {
            i = k01Var.l;
        } else if (iOrdinal2 == 3) {
            i = k01Var.m;
        } else {
            if (iOrdinal2 != 4) {
                ki4.a();
                return;
            }
            i = k01Var.n;
        }
        int[] iArr = this.c;
        if (iArr[iOrdinal] >= i) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() >= k01Var.d) {
            return;
        }
        arrayList.add(lq2Var);
        iArr[iOrdinal] = iArr[iOrdinal] + 1;
    }
}
