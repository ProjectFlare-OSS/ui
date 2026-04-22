package ads_mobile_sdk;

import defpackage.bs3;
import defpackage.cw0;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ql1 a;
    public final /* synthetic */ defpackage.fq1 b;
    public final /* synthetic */ cl1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll1(cl1 cl1Var, ql1 ql1Var, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = ql1Var;
        this.b = fq1Var;
        this.c = cl1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ll1(this.c, this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ll1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [cw0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? arrayList;
        defpackage.fq1 fq1VarD;
        defpackage.fq1 fq1VarD2;
        defpackage.pp1 pp1VarD;
        String strA;
        String strA2;
        wx4.L(obj);
        np1 np1Var = this.a.d;
        defpackage.fq1 fq1Var = this.b;
        np1Var.getClass();
        fq1Var.getClass();
        x71 x71Var = null;
        defpackage.fq1 fq1VarA = xc1.a(fq1Var, "mute", (defpackage.fq1) null);
        if (fq1VarA == null || (pp1VarD = xc1.d(fq1VarA, "reasons")) == null) {
            arrayList = cw0.a;
        } else {
            arrayList = new ArrayList();
            ArrayList arrayList2 = pp1VarD.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                try {
                    defpackage.fq1 fq1VarO = ((defpackage.xp1) obj2).o();
                    strA = xc1.a(fq1VarO, "reason", "");
                    strA2 = xc1.a(fq1VarO, "ping_url", "");
                } catch (Exception unused) {
                }
                x71 x71Var2 = (bs3.U(strA) || bs3.U(strA2)) ? null : new x71(strA, strA2);
                if (x71Var2 != null) {
                    arrayList.add(x71Var2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.c.p.add((x71) it.next());
        }
        cl1 cl1Var = this.c;
        np1 np1Var2 = this.a.d;
        defpackage.fq1 fq1Var2 = this.b;
        np1Var2.getClass();
        fq1Var2.getClass();
        try {
            fq1VarD = fq1Var2.D("mute");
        } catch (Exception unused2) {
            fq1VarD = null;
        }
        if (fq1VarD != null) {
            try {
                fq1VarD2 = fq1VarD.D("default_reason");
            } catch (Exception unused3) {
                fq1VarD2 = null;
            }
            if (fq1VarD2 != null) {
                String strA3 = xc1.a(fq1VarD2, "reason", "");
                String strA4 = xc1.a(fq1VarD2, "ping_url", "");
                if (!bs3.U(strA3) && !bs3.U(strA4)) {
                    x71Var = new x71(strA3, strA4);
                }
            }
        }
        cl1Var.q = x71Var;
        return y44.a;
    }
}
