package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u62 extends x62 {
    public final ArrayList w;
    public final xl x;

    public u62(w62 w62Var, String str, String str2) {
        super(w62Var, str, str2, false);
        this.w = new ArrayList();
        this.x = new xl(0);
    }

    public final void e(Collection collection) {
        this.v.clear();
        ArrayList arrayList = this.w;
        arrayList.clear();
        xl xlVar = this.x;
        xlVar.clear();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            n62 n62Var = (n62) it.next();
            x62 x62VarA = this.a.a(n62Var.a.d());
            if (x62VarA != null) {
                arrayList.add(x62VarA);
                xlVar.put(x62VarA.c, n62Var);
                int i = n62Var.b;
                if (i == 2 || i == 3) {
                    this.v.add(x62VarA);
                }
            }
        }
        y62.b().a.b(259, this);
    }
}
