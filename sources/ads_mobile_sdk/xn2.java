package ads_mobile_sdk;

import defpackage.cw0;
import defpackage.ei4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.mk5;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xn2 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ defpackage.fq1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn2(defpackage.fq1 fq1Var) {
        super(0);
        this.a = fq1Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.o81
    public final Object invoke() {
        iq0 iq0Var = iq0.CUI_NAME_ADREQUEST_PARSERESPONSE;
        defpackage.fq1 fq1Var = this.a;
        p23 p23VarA = c33.a(iq0Var, cw0.a, true);
        try {
            defpackage.pp1 pp1VarB = fq1Var.B("responses");
            int i = 0;
            defpackage.fq1 fq1VarO = !pp1VarB.a.isEmpty() ? ((defpackage.xp1) pp1VarB.a.get(0)).o() : null;
            defpackage.pp1 pp1VarB2 = fq1VarO != null ? fq1VarO.B("ad_configs") : null;
            ArrayList arrayList = new ArrayList();
            if (pp1VarB2 != null) {
                ArrayList arrayList2 = pp1VarB2.a;
                int size = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var = (defpackage.xp1) obj;
                    xp1Var.getClass();
                    List list = h1.A0;
                    h1 h1VarB = defpackage.cf1.b(xp1Var.o(), i2);
                    if (h1VarB != null) {
                        arrayList.add(h1VarB);
                    }
                    i2 = i4;
                }
            }
            qs qsVarH = mk5.h(fq1VarO != null ? fq1VarO.D("common") : null);
            defpackage.xp1 xp1VarA = fq1Var.A("actions");
            defpackage.pp1 pp1VarK = xp1VarA != null ? xp1VarA.k() : null;
            ArrayList arrayList3 = new ArrayList();
            if (pp1VarK != null) {
                ArrayList arrayList4 = pp1VarK.a;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    int i6 = i + 1;
                    if (i < 0) {
                        ei4.A();
                        throw null;
                    }
                    defpackage.xp1 xp1Var2 = (defpackage.xp1) obj2;
                    xp1Var2.getClass();
                    wn2 wn2VarB = defpackage.um1.b(xp1Var2.o());
                    if (wn2VarB != null) {
                        arrayList3.add(wn2VarB);
                    }
                    i = i6;
                }
            }
            yn2 yn2Var = new yn2(arrayList, qsVarH, arrayList3);
            defpackage.t83.g(p23VarA, null);
            return yn2Var;
        } catch (Throwable th) {
            try {
                p23VarA.b(th);
                if (th instanceof gm4) {
                    throw th;
                }
                p23VarA.a(th);
                if (th instanceof i04) {
                    throw new xq0(th);
                }
                if (th instanceof CancellationException) {
                    throw new vo0(th);
                }
                if (th instanceof tp0) {
                    throw th;
                }
                throw new bp0(th);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    defpackage.t83.g(p23VarA, th2);
                    throw th3;
                }
            }
        }
    }
}
