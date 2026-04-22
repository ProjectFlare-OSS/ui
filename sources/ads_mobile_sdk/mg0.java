package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mg0 extends dv3 implements defpackage.e91 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ UUID e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg0(String str, String str2, UUID uuid, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.c = str;
        this.d = str2;
        this.e = uuid;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        mg0 mg0Var = new mg0(this.c, this.d, this.e, ee0Var);
        mg0Var.b = obj;
        return mg0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((mg0) create((b71) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                wx4.L(obj);
                return obj;
            }
            xw.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wx4.L(obj);
        b71 b71Var = (b71) this.b;
        String str = this.c;
        String str2 = this.d;
        UUID uuid = this.e;
        this.a = 1;
        b71Var.getClass();
        Object objA = b71.a(b71Var, str, str2, uuid, this);
        defpackage.lf0 lf0Var = defpackage.lf0.a;
        return objA == lf0Var ? lf0Var : objA;
    }
}
