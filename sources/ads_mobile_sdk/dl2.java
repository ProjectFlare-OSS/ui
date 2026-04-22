package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dl2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ il2 b;
    public final /* synthetic */ Map.Entry c;
    public final /* synthetic */ defpackage.rr d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ String f;
    public final /* synthetic */ defpackage.k6 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl2(il2 il2Var, Map.Entry entry, defpackage.rr rrVar, Map map, String str, defpackage.k6 k6Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = il2Var;
        this.c = entry;
        this.d = rrVar;
        this.e = map;
        this.f = str;
        this.g = k6Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new dl2(this.b, this.c, this.d, this.e, this.f, this.g, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((dl2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            il2 il2Var = this.b;
            Map.Entry entry = this.c;
            defpackage.rr rrVar = this.d;
            Map map = this.e;
            String str = this.f;
            defpackage.k6 k6Var = this.g;
            this.a = 1;
            Object objA = il2.a(il2Var, entry, rrVar, map, str, k6Var, this);
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (objA == lf0Var) {
                return lf0Var;
            }
        } else {
            if (i != 1) {
                xw.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wx4.L(obj);
        }
        return y44.a;
    }
}
