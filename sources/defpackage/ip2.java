package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ip2 extends ll0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ ll0 f;

    public /* synthetic */ ip2(ll0 ll0Var, int i) {
        this.e = i;
        this.f = ll0Var;
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.e;
        ll0 ll0Var = this.f;
        switch (i) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        ll0Var.d(y53Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i2 = 0; i2 < length; i2++) {
                        ll0Var.d(y53Var, Array.get(obj, i2));
                    }
                    break;
                }
                break;
        }
    }
}
