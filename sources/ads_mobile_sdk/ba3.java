package ads_mobile_sdk;

import defpackage.bd4;
import defpackage.cw0;
import defpackage.dv3;
import defpackage.ed4;
import defpackage.fp4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.oo4;
import defpackage.qk4;
import defpackage.qu4;
import defpackage.vl4;
import defpackage.vu4;
import defpackage.vw4;
import defpackage.wx4;
import defpackage.y44;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ba3 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ oo4 a;
    public final /* synthetic */ ea3 b;
    public final /* synthetic */ e33 c;
    public final /* synthetic */ t32 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ n40 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ dc3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba3(oo4 oo4Var, ea3 ea3Var, e33 e33Var, t32 t32Var, boolean z, n40 n40Var, String str, dc3 dc3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = oo4Var;
        this.b = ea3Var;
        this.c = e33Var;
        this.d = t32Var;
        this.e = z;
        this.f = n40Var;
        this.g = str;
        this.h = dc3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ba3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ba3) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        bs0 bs0Var;
        ks0 qu4Var;
        wx4.L(obj);
        iq0 iq0Var = iq0.CUI_NAME_WEBVIEW_INITIALIZATION;
        ea3 ea3Var = this.b;
        n40 n40Var = this.f;
        String str = this.g;
        dc3 dc3Var = this.h;
        WeakHashMap weakHashMap = c33.a;
        cw0 cw0Var = cw0.a;
        p23 p23VarA = c33.a(iq0Var, cw0Var, false);
        try {
            bs0 bs0Var2 = new bs0(ea3Var.d, ea3Var.c, ea3Var.b, n40Var, ea3Var.g, ea3Var.f, ea3Var.a, str, dc3Var, ea3Var.m, ea3Var.j, ea3Var.l);
            defpackage.t83.g(p23VarA, null);
            oo4 ua3Var = this.a;
            if (ua3Var == null) {
                ea3 ea3Var2 = this.b;
                ua3Var = new ua3(bs0Var2, ea3Var2.e, this.c, ea3Var2.h, ea3Var2.b, ea3Var2.l);
            }
            qk4 qk4Var = ks0.s;
            ea3 ea3Var3 = this.b;
            defpackage.kf0 kf0Var = ea3Var3.b;
            dr0 dr0Var = ea3Var3.h;
            g6 g6Var = ea3Var3.f;
            cm0 cm0Var = ea3Var3.l;
            fp4 fp4Var = ea3Var3.p;
            vl4 vl4Var = ea3Var3.n;
            qk4Var.getClass();
            kf0Var.getClass();
            dr0Var.getClass();
            g6Var.getClass();
            cm0Var.getClass();
            vl4Var.getClass();
            Boolean bool = Boolean.FALSE;
            fl flVar = vl.b;
            if (((Boolean) cm0Var.a("gads:gma_webview_client_without_should_intercept_request:enabled", bool, flVar)).booleanValue()) {
                kf0Var.getClass();
                dr0Var.getClass();
                g6Var.getClass();
                cm0Var.getClass();
                qu4Var = new qu4(ua3Var, bs0Var2, kf0Var, dr0Var, g6Var, cm0Var);
                bs0Var = bs0Var2;
            } else {
                ps0 ps0Var = new ps0(ua3Var, bs0Var2, kf0Var, dr0Var, g6Var, cm0Var, fp4Var, vl4Var);
                bs0Var = bs0Var2;
                qu4Var = ps0Var;
            }
            vu4 vu4Var = this.b.k;
            e33 e33Var = this.c;
            t32 t32Var = this.d;
            u61 u61Var = ((t61) vu4Var).a;
            r61 r61Var = new r61(bs0Var, e33Var, t32Var, (kk2) u61Var.a.get(), (g6) u61Var.b.get(), (cm0) u61Var.c.get());
            bs0 bs0Var3 = bs0Var;
            bs0Var3.addJavascriptInterface(r61Var, "googleAdsJsInterface");
            bs0Var3.setWebViewClient(qu4Var);
            bs0Var3.x = qu4Var;
            bs0Var3.w = ua3Var;
            if (!this.e) {
                cm0 cm0Var2 = this.b.l;
                cm0Var2.getClass();
                if (((Boolean) cm0Var2.a("creative_webview_init_set_profile:enabled", bool, flVar)).booleanValue()) {
                    vw4 vw4Var = this.b.m;
                    vw4Var.getClass();
                    try {
                        String strB = ((ac3) vw4Var.b).b();
                        if (strB != null) {
                            p23VarA = c33.a(iq0.CUI_NAME_WEBVIEW_PROFILE_SET, cw0Var, true);
                            try {
                                WeakHashMap weakHashMap2 = bd4.a;
                                if (!ed4.f.b()) {
                                    throw ed4.a();
                                }
                                bd4.b(bs0Var3).a.setProfile(strB);
                                defpackage.t83.g(p23VarA, null);
                                return bs0Var3;
                            } catch (Throwable th) {
                                try {
                                    p23VarA.b(th);
                                    if (th instanceof gm4) {
                                        throw th;
                                    }
                                    p23VarA.a(th);
                                    if (th instanceof i04) {
                                        throw new xq0(th);
                                    }
                                    if (th instanceof CancellationException) {
                                        throw new vo0(th);
                                    }
                                    if (th instanceof tp0) {
                                        throw th;
                                    }
                                    throw new bp0(th);
                                } finally {
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return bs0Var3;
        } catch (Throwable th2) {
            try {
                p23VarA.b(th2);
                if (th2 instanceof gm4) {
                    throw th2;
                }
                p23VarA.a(th2);
                if (th2 instanceof i04) {
                    throw new xq0(th2);
                }
                if (th2 instanceof CancellationException) {
                    throw new vo0(th2);
                }
                if (th2 instanceof tp0) {
                    throw th2;
                }
                throw new bp0(th2);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } finally {
                }
            }
        }
    }
}
