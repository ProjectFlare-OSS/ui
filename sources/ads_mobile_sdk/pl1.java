package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pl1 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ zs0 b;
    public final /* synthetic */ cl1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl1(zs0 zs0Var, cl1 cl1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = zs0Var;
        this.c = cl1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new pl1(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new pl1(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            zs0 zs0Var = this.b;
            this.a = 1;
            obj = zs0Var.e.d(this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (obj == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        String str = (String) obj;
        if (str == null) {
            throw new tp0(new mp0("Immersive video media data does not exist.", h61.INTERNAL_ERROR));
        }
        this.c.r.putString("mediaUrl", str);
        return y44.a;
    }
}
