package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.gx1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wr2 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ defpackage.fq1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr2(defpackage.fq1 fq1Var) {
        super(0);
        this.a = fq1Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Iterator it = ((defpackage.hx1) this.a.a.entrySet()).iterator();
        String strS = "";
        List listD0 = null;
        while (((gx1) it).hasNext()) {
            defpackage.ix1 ix1VarC = ((gx1) it).c();
            String str = (String) ix1VarC.getKey();
            defpackage.xp1 xp1Var = (defpackage.xp1) ix1VarC.getValue();
            if (defpackage.um1.d(str, "params")) {
                strS = xp1Var.s();
                strS.getClass();
            } else if (defpackage.um1.d(str, "csrb_errors")) {
                String strS2 = xp1Var.s();
                strS2.getClass();
                listD0 = bs3.d0(strS2, 6, new String[]{","});
            }
        }
        return new yr2(strS, listD0);
    }
}
