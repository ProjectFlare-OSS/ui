package ads_mobile_sdk;

import android.net.Uri;
import defpackage.as4;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi2 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ji2 b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ h1 d;
    public final /* synthetic */ qs e;
    public final /* synthetic */ e2 f;
    public final /* synthetic */ Boolean g;
    public final /* synthetic */ e33 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi2(ji2 ji2Var, Uri uri, h1 h1Var, qs qsVar, e2 e2Var, Boolean bool, e33 e33Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ji2Var;
        this.c = uri;
        this.d = h1Var;
        this.e = qsVar;
        this.f = e2Var;
        this.g = bool;
        this.h = e33Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hi2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((hi2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i == 0) {
            wx4.L(obj);
            ji2 ji2Var = this.b;
            Uri uri = this.c;
            iu1 iu1Var = this.d.t0;
            iu1Var.getClass();
            ju1 ju1Var = iu1Var.a;
            int i2 = defpackage.es0.d;
            long jG = as4.G(0, defpackage.gs0.MILLISECONDS);
            String str = this.e.h;
            ji2 ji2Var2 = this.b;
            Map mapA = ji2Var2.g.a(this.c);
            e2 e2Var = this.f;
            h1 h1Var = this.d;
            Boolean bool = this.g;
            e33 e33Var = this.h;
            this.a = 1;
            Object objA = ji2Var.a(uri, ju1Var, 1, jG, str, mapA, e2Var, h1Var, bool, e33Var, this);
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
