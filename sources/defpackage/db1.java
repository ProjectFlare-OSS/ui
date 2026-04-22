package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class db1 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ db1(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        long j;
        switch (this.a) {
            case 0:
                do3 do3Var = (do3) obj;
                synchronized (fo3.c) {
                    j = fo3.e;
                    fo3.e = 1 + j;
                }
                return new rc2(j, do3Var, (q81) this.b, (q81) this.c);
            default:
                xt xtVar = (xt) this.b;
                Object obj2 = xtVar.c;
                rz rzVar = (rz) this.c;
                synchronized (obj2) {
                    ((ArrayList) xtVar.a).remove(rzVar);
                }
                return y44.a;
        }
    }
}
