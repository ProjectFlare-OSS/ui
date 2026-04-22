package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ pd0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(defpackage.ee0 ee0Var, pd0 pd0Var, String str, String str2) {
        super(2, ee0Var);
        this.a = pd0Var;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new bd0(ee0Var, this.a, this.b, this.c);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((bd0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        defpackage.zh2 zh2Var;
        wx4.L(obj);
        pd0 pd0Var = this.a;
        synchronized (pd0Var) {
            zh2Var = pd0Var.e;
        }
        if (zh2Var != null) {
            this.b.getClass();
        }
        return y44.a;
    }
}
