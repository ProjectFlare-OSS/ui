package ads_mobile_sdk;

import android.webkit.WebSettings;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nd1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qd1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd1(bs0 bs0Var, int i, int i2, qd1 qd1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = i;
        this.c = i2;
        this.d = qd1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new nd1(this.a, this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((nd1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.a(new dc3(cc3.FIXED_RECTANGLE, this.b, this.c, 8));
        WebSettings settings = this.a.getSettings();
        cm0 cm0Var = this.d.a;
        cm0Var.getClass();
        Boolean bool = Boolean.FALSE;
        fl flVar = vl.b;
        settings.setUseWideViewPort(((Boolean) cm0Var.a("gads:use_wide_viewport:enabled", bool, flVar)).booleanValue());
        WebSettings settings2 = this.a.getSettings();
        cm0 cm0Var2 = this.d.a;
        cm0Var2.getClass();
        settings2.setLoadWithOverviewMode(((Boolean) cm0Var2.a("gads:load_with_overview_mode:enabled", bool, flVar)).booleanValue());
        return y44.a;
    }
}
