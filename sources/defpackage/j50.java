package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j50 extends na {
    public List p;

    public j50(qj1 qj1Var) {
        List arrayList;
        super(qj1Var, true, true);
        if (qj1Var.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size = qj1Var.size();
            z34.i(size, "initialArraySize");
            arrayList = new ArrayList(size);
        }
        for (int i = 0; i < qj1Var.size(); i++) {
            arrayList.add(null);
        }
        this.p = arrayList;
        w();
    }

    @Override // defpackage.na
    public final void r(int i, Object obj) {
        List list = this.p;
        if (list != null) {
            list.set(i, new k50(obj));
        }
    }

    @Override // defpackage.na
    public final void u() {
        List<k50> list = this.p;
        if (list != null) {
            int size = list.size();
            z34.i(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (k50 k50Var : list) {
                arrayList.add(k50Var != null ? k50Var.a : null);
            }
            m(Collections.unmodifiableList(arrayList));
        }
    }

    @Override // defpackage.na
    public final void x(int i) {
        if (i == 0) {
            throw null;
        }
        this.l = null;
        this.p = null;
    }
}
