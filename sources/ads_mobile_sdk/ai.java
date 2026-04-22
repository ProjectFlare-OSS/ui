package ads_mobile_sdk;

import android.net.Uri;
import android.view.InputEvent;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import defpackage.y52;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ bi b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ InputEvent d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(bi biVar, Uri uri, InputEvent inputEvent, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = biVar;
        this.c = uri;
        this.d = inputEvent;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ai(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ai) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        try {
            if (i == 0) {
                wx4.L(obj);
                y52 y52VarE = defpackage.cf1.E(this.b.a);
                if (y52VarE == null) {
                    return new jp0(new IllegalStateException(), null, null, 6);
                }
                Uri uri = this.c;
                InputEvent inputEvent = this.d;
                this.a = 1;
                Object objF = y52VarE.f(uri, inputEvent, this);
                defpackage.lf0 lf0Var = defpackage.lf0.a;
                if (objF == lf0Var) {
                    return lf0Var;
                }
            } else {
                if (i != 1) {
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
            }
            return new op0(y44.a);
        } catch (Exception e) {
            return new jp0(e, null, null, 6);
        }
    }
}
