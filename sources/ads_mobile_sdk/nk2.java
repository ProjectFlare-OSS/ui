package ads_mobile_sdk;

import defpackage.xw;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nk2 {
    public final ArrayDeque a = new ArrayDeque();

    public final void a(go goVar) {
        if (!goVar.b()) {
            if (!(goVar instanceof pk2)) {
                xw.l("Has a new type of ByteString been created? Found ".concat(String.valueOf(goVar.getClass())));
                return;
            }
            pk2 pk2Var = (pk2) goVar;
            a(pk2Var.e);
            a(pk2Var.f);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(pk2.i, goVar.size());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iC = pk2.c(iBinarySearch + 1);
        if (this.a.isEmpty() || ((go) this.a.peek()).size() >= iC) {
            this.a.push(goVar);
            return;
        }
        int iC2 = pk2.c(iBinarySearch);
        go pk2Var2 = (go) this.a.pop();
        while (!this.a.isEmpty() && ((go) this.a.peek()).size() < iC2) {
            pk2Var2 = new pk2((go) this.a.pop(), pk2Var2);
        }
        pk2 pk2Var3 = new pk2(pk2Var2, goVar);
        while (!this.a.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(pk2.i, pk2Var3.d);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((go) this.a.peek()).size() >= pk2.c(iBinarySearch2 + 1)) {
                break;
            } else {
                pk2Var3 = new pk2((go) this.a.pop(), pk2Var3);
            }
        }
        this.a.push(pk2Var3);
    }

    public final go a(go goVar, go goVar2) {
        a(goVar);
        a(goVar2);
        go pk2Var = (go) this.a.pop();
        while (!this.a.isEmpty()) {
            pk2Var = new pk2((go) this.a.pop(), pk2Var);
        }
        return pk2Var;
    }
}
