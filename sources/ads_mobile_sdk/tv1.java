package ads_mobile_sdk;

import android.database.sqlite.SQLiteDatabase;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tv1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vv1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(vv1 vv1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = vv1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        tv1 tv1Var = new tv1(this.b, ee0Var);
        tv1Var.a = obj;
        return tv1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        tv1 tv1Var = new tv1(this.b, (defpackage.ee0) obj2);
        tv1Var.a = (SQLiteDatabase) obj;
        return tv1Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        vv1.a(this.b, (SQLiteDatabase) this.a);
        return y44.a;
    }
}
