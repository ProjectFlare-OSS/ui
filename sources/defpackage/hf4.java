package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf4 implements yv1 {
    public final /* synthetic */ ce0 a;
    public final /* synthetic */ pf b;
    public final /* synthetic */ d23 c;
    public final /* synthetic */ v33 d;
    public final /* synthetic */ View e;

    public hf4(ce0 ce0Var, pf pfVar, d23 d23Var, v33 v33Var, View view) {
        this.a = ce0Var;
        this.b = pfVar;
        this.c = d23Var;
        this.d = v33Var;
        this.e = view;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        boolean z;
        pz pzVarU = null;
        switch (gf4.a[rv1Var.ordinal()]) {
            case 1:
                mk5.T(this.a, null, new jk0(this.d, this.c, bw1Var, this, this.e, null), 1);
                return;
            case 2:
                pf pfVar = this.b;
                if (pfVar != null) {
                    xt xtVar = (xt) pfVar.c;
                    synchronized (xtVar.c) {
                        try {
                            synchronized (xtVar.c) {
                                z = xtVar.b;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) xtVar.a;
                                xtVar.a = (ArrayList) xtVar.d;
                                xtVar.d = arrayList;
                                xtVar.b = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((ee0) arrayList.get(i)).resumeWith(y44.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                d23 d23Var = this.c;
                synchronized (d23Var.c) {
                    if (d23Var.t) {
                        d23Var.t = false;
                        pzVarU = d23Var.u();
                    }
                    break;
                }
                if (pzVarU != null) {
                    ((rz) pzVarU).resumeWith(y44.a);
                    return;
                }
                return;
            case 3:
                d23 d23Var2 = this.c;
                synchronized (d23Var2.c) {
                    d23Var2.t = true;
                }
                return;
            case 4:
                this.c.t();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                ki4.a();
                return;
        }
    }
}
