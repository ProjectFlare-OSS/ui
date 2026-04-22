package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.xl1;
import defpackage.y44;
import defpackage.yl1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f22 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ j22 b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f22(j22 j22Var, int i, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = j22Var;
        this.c = i;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        f22 f22Var = new f22(this.b, this.c, ee0Var);
        f22Var.a = obj;
        return f22Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((f22) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a;
        j22 j22Var = this.b;
        yl1 yl1VarQ = defpackage.ll0.Q(0, this.c);
        j22 j22Var2 = this.b;
        ArrayList arrayList = new ArrayList(defpackage.m50.E(yl1VarQ, 10));
        Iterator it = yl1VarQ.iterator();
        while (true) {
            xl1 xl1Var = (xl1) it;
            if (!xl1Var.c) {
                j22Var.g = arrayList;
                return y44.a;
            }
            xl1Var.nextInt();
            arrayList.add(mk5.T(kf0Var, j22Var2.b, new e22(j22Var2, null), 2));
        }
    }
}
