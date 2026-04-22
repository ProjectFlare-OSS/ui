package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.mk5;
import defpackage.wx4;
import defpackage.y44;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mp1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ defpackage.pp1 b;
    public final /* synthetic */ np1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp1(defpackage.pp1 pp1Var, np1 np1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = pp1Var;
        this.c = np1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        mp1 mp1Var = new mp1(this.b, this.c, ee0Var);
        mp1Var.a = obj;
        return mp1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((mp1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a;
        defpackage.pp1 pp1Var = this.b;
        np1 np1Var = this.c;
        ArrayList arrayList = new ArrayList(defpackage.m50.E(pp1Var, 10));
        ArrayList arrayList2 = pp1Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList.add(mk5.i(kf0Var, null, new lp1((defpackage.xp1) obj2, np1Var, null), 3));
        }
        return arrayList;
    }
}
