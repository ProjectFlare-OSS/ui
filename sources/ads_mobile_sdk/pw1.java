package ads_mobile_sdk;

import defpackage.fl4;
import defpackage.xw;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ex1 a;
    public final /* synthetic */ bs0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ cx d;
    public final /* synthetic */ fx0 e;
    public final /* synthetic */ l12 f;
    public final /* synthetic */ l12 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw1(ex1 ex1Var, bs0 bs0Var, String str, cx cxVar, fx0 fx0Var, l12 l12Var, l12 l12Var2) {
        super(0);
        this.a = ex1Var;
        this.b = bs0Var;
        this.c = str;
        this.d = cxVar;
        this.e = fx0Var;
        this.f = l12Var;
        this.g = l12Var2;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        p4 p4VarA = p4.a(this.a.j, this.b, this.c, "");
        o4 o4VarA = o4.a(this.d, this.e, this.f, this.g, true);
        if (fl4.a.a) {
            return new r4(o4VarA, p4VarA, UUID.randomUUID().toString());
        }
        xw.p("Method called before OM SDK activation");
        return null;
    }
}
