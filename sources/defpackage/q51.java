package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q51 implements ld0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q51(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ld0
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                r51 r51Var = (r51) obj;
                if (r51Var == null) {
                    r51Var = new r51(-3);
                }
                ((ly2) this.b).s(r51Var);
                return;
            case 1:
                r51 r51Var2 = (r51) obj;
                synchronized (s51.c) {
                    try {
                        ul3 ul3Var = s51.d;
                        ArrayList arrayList = (ArrayList) ul3Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        ul3Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((ld0) arrayList.get(i)).accept(r51Var2);
                        }
                        return;
                    } finally {
                    }
                }
            case 2:
                zt ztVar = (zt) obj;
                ArrayList arrayList2 = new ArrayList();
                new ArrayList();
                q70 q70Var = (q70) ((wa1) this.b).b;
                ztVar.getClass();
                q70Var.N(new wx2(ztVar, arrayList2));
                return;
            default:
                ((te2) this.b).v((zt) obj);
                return;
        }
    }
}
