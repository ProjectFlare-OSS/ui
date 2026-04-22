package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ic2 {
    public static final ic2 b = new ic2();
    public final AtomicReference a;

    public ic2() {
        cx0 cx0Var = new cx0();
        cx0Var.a = new HashMap();
        cx0Var.b = new HashMap();
        this.a = new AtomicReference(new bx2(cx0Var));
    }

    public final synchronized void a(vw2 vw2Var) {
        cx0 cx0Var = new cx0((bx2) this.a.get());
        HashMap map = cx0Var.a;
        if (vw2Var != null) {
            ax2 ax2Var = new ax2(vw2Var.a, vw2Var.b);
            if (map.containsKey(ax2Var)) {
                vw2 vw2Var2 = (vw2) map.get(ax2Var);
                if (!vw2Var2.equals(vw2Var) || vw2Var != vw2Var2) {
                    ms1.l(ax2Var, "Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ");
                }
            } else {
                map.put(ax2Var, vw2Var);
            }
        } else {
            ki4.q("primitive constructor must be non-null");
        }
        this.a.set(new bx2(cx0Var));
    }

    public final synchronized void b(y7 y7Var) {
        cx0 cx0Var = new cx0((bx2) this.a.get());
        cx0Var.c(y7Var);
        this.a.set(new bx2(cx0Var));
    }
}
