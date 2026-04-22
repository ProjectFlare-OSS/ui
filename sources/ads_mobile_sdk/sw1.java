package ads_mobile_sdk;

import defpackage.fl4;
import defpackage.xw;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sw1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ex1 b;
    public final /* synthetic */ bs0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ cx e;
    public final /* synthetic */ fx0 f;
    public final /* synthetic */ l12 g;
    public final /* synthetic */ l12 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw1(String str, ex1 ex1Var, bs0 bs0Var, String str2, cx cxVar, fx0 fx0Var, l12 l12Var, l12 l12Var2) {
        super(0);
        this.a = str;
        this.b = ex1Var;
        this.c = bs0Var;
        this.d = str2;
        this.e = cxVar;
        this.f = fx0Var;
        this.g = l12Var;
        this.h = l12Var2;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        p4 p4VarB = p4.b(p22.a(this.a, this.b.h), this.c, this.d, "");
        o4 o4VarA = o4.a(this.e, this.f, this.g, this.h, true);
        if (fl4.a.a) {
            return new r4(o4VarA, p4VarB, UUID.randomUUID().toString());
        }
        xw.p("Method called before OM SDK activation");
        return null;
    }
}
