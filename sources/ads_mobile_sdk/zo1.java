package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ defpackage.pp1 b;
    public final /* synthetic */ cp1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo1(cp1 cp1Var, defpackage.pp1 pp1Var, defpackage.ee0 ee0Var, boolean z) {
        super(2, ee0Var);
        this.b = pp1Var;
        this.c = cp1Var;
        this.d = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        zo1 zo1Var = new zo1(this.c, this.b, ee0Var, this.d);
        zo1Var.a = obj;
        return zo1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((zo1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a;
        defpackage.pp1 pp1Var = this.b;
        cp1 cp1Var = this.c;
        boolean z = this.d;
        ArrayList arrayList = new ArrayList(defpackage.m50.E(pp1Var, 10));
        ArrayList arrayList2 = pp1Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList.add(mk5.i(kf0Var, null, new yo1(cp1Var, (defpackage.xp1) obj2, z, null), 3));
        }
        return arrayList;
    }
}
