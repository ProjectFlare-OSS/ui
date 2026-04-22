package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ev4;
import defpackage.vl4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c4 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ e4 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(e4 e4Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = e4Var;
        this.c = str;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new c4(this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new c4(this.b, this.c, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            vl4 vl4Var = this.b.d;
            URL url = new URL(this.c);
            this.a = 1;
            obj = vl4Var.a(url, this);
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
        ev4 ev4Var = (ev4) obj;
        if (ev4Var instanceof op0) {
            ((wv0) ((op0) ev4Var).b).getClass();
        }
        return y44.a;
    }
}
