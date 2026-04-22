package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import defpackage.dv3;
import defpackage.fw4;
import defpackage.sp3;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ms0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ ps0 b;
    public final /* synthetic */ WebResourceRequest c;
    public final /* synthetic */ Uri d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(Uri uri, WebResourceRequest webResourceRequest, ps0 ps0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = ps0Var;
        this.c = webResourceRequest;
        this.d = uri;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        ps0 ps0Var = this.b;
        return new ms0(this.d, this.c, ps0Var, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ms0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        try {
            if (i == 0) {
                wx4.L(obj);
                fw4 fw4VarE = this.b.e();
                if (fw4VarE == null) {
                    return null;
                }
                WebResourceRequest webResourceRequest = this.c;
                this.a = 1;
                obj = ((xc3) fw4VarE).a(webResourceRequest, this);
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
            return (WebResourceResponse) obj;
        } catch (Exception e) {
            sp3 sp3Var = fp0.a;
            fp0.c("Failed to intercept request using WebViewFirebaseAnalyticsEventsHandler: " + this.d, e);
            return null;
        }
    }
}
