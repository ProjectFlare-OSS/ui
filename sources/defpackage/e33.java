package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e33 {
    public SparseArray a;
    public int b;
    public Set c;

    public final void a() {
        SparseArray sparseArray = this.a;
        for (int i = 0; i < sparseArray.size(); i++) {
            d33 d33Var = (d33) sparseArray.valueAt(i);
            ArrayList arrayList = d33Var.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                d55.h(((o33) obj).a);
            }
            d33Var.a.clear();
        }
    }

    public final d33 b(int i) {
        SparseArray sparseArray = this.a;
        d33 d33Var = (d33) sparseArray.get(i);
        if (d33Var != null) {
            return d33Var;
        }
        d33 d33Var2 = new d33();
        sparseArray.put(i, d33Var2);
        return d33Var2;
    }
}
