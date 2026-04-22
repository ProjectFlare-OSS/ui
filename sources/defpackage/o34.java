package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o34 implements md0, kr {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final int c;
    public final w21 d;
    public final w21 e;
    public final w21 f;

    public o34(pr prVar, nj3 nj3Var) {
        this.a = nj3Var.e;
        this.c = nj3Var.a;
        w21 w21VarG = nj3Var.b.g();
        this.d = w21VarG;
        w21 w21VarG2 = nj3Var.c.g();
        this.e = w21VarG2;
        w21 w21VarG3 = nj3Var.d.g();
        this.f = w21VarG3;
        prVar.f(w21VarG);
        prVar.f(w21VarG2);
        prVar.f(w21VarG3);
        w21VarG.a(this);
        w21VarG2.a(this);
        w21VarG3.a(this);
    }

    @Override // defpackage.kr
    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((kr) arrayList.get(i)).a();
            i++;
        }
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
    }

    public final void c(kr krVar) {
        this.b.add(krVar);
    }
}
