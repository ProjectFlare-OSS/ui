package ads_mobile_sdk;

import defpackage.es4;
import defpackage.vj4;
import defpackage.wx4;
import defpackage.xk4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oz0 {
    public final xk4 a;
    public final xk4 b;
    public final ExecutorService c;
    public final xk4 d;
    public defpackage.my1 e = null;

    public oz0(xk4 xk4Var, xk4 xk4Var2, ExecutorService executorService, xk4 xk4Var3) {
        this.a = xk4Var;
        this.b = xk4Var2;
        this.c = executorService;
        this.d = xk4Var3;
    }

    public final synchronized defpackage.my1 a() {
        try {
            defpackage.my1 my1Var = this.e;
            if (my1Var != null) {
                return my1Var;
            }
            Set set = (Set) this.b.get();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((es4) it.next()).a());
            }
            this.e = ((n33) this.d.get()).a(zg0.EVENT_ID_INITIALIZATION, (defpackage.my1) wx4.Q(new defpackage.j50(defpackage.qj1.q(arrayList)), new vj4(3), this.c));
            Iterator it2 = ((Set) this.a.get()).iterator();
            while (it2.hasNext()) {
                ((es4) it2.next()).a();
            }
            defpackage.my1 my1Var2 = this.e;
            my1Var2.getClass();
            return my1Var2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ Void a(List list) {
        return null;
    }
}
