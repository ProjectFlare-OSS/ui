package ads_mobile_sdk;

import android.view.View;
import defpackage.bs3;
import defpackage.z15;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 extends s41 {
    public final View k;
    public final z15 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a61(View view, String str, h1 h1Var, qs qsVar, e33 e33Var, Optional optional, e2 e2Var, pd0 pd0Var, q32 q32Var, zl2 zl2Var, t32 t32Var, z15 z15Var) {
        super(str, h1Var, qsVar, e33Var, optional, e2Var, pd0Var, q32Var, zl2Var, t32Var);
        view.getClass();
        str.getClass();
        h1Var.getClass();
        qsVar.getClass();
        e33Var.getClass();
        optional.getClass();
        e2Var.getClass();
        pd0Var.getClass();
        q32Var.getClass();
        zl2Var.getClass();
        t32Var.getClass();
        z15Var.getClass();
        this.k = view;
        this.l = z15Var;
    }

    public final defpackage.k6 j() {
        if (b().p0) {
            List list = b().Y;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (bs3.N((String) it.next(), "FirstParty", false)) {
                    }
                }
            }
            return new defpackage.k6(this.k.getWidth(), this.k.getHeight());
        }
        n1 n1Var = !b().y.isEmpty() ? (n1) b().y.get(0) : (n1) b().g.get(0);
        return n1Var.c ? defpackage.k6.h : new defpackage.k6(n1Var.a, n1Var.b);
    }

    public final z15 k() {
        return this.l;
    }

    public final View l() {
        return this.k;
    }
}
