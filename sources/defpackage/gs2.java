package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gs2 extends p2 {
    public final /* synthetic */ int a;
    public final as2 b;

    public /* synthetic */ gs2(as2 as2Var, int i) {
        this.a = i;
        this.b = as2Var;
    }

    @Override // defpackage.g0
    public final int a() {
        int i = this.a;
        as2 as2Var = this.b;
        switch (i) {
            case 0:
                as2Var.getClass();
                break;
            default:
                as2Var.getClass();
                break;
        }
        return as2Var.b;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i = this.a;
        as2 as2Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = as2Var.get(entry.getKey());
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && as2Var.containsKey(entry.getKey());
            default:
                return as2Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                c34 c34Var = this.b.a;
                d34[] d34VarArr = new d34[8];
                for (int i = 0; i < 8; i++) {
                    d34VarArr[i] = new e34(0);
                }
                return new hs2(c34Var, d34VarArr);
            default:
                c34 c34Var2 = this.b.a;
                d34[] d34VarArr2 = new d34[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    d34VarArr2[i2] = new e34(1);
                }
                return new hs2(c34Var2, d34VarArr2);
        }
    }
}
