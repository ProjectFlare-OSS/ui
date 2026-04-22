package ads_mobile_sdk;

import android.widget.Toolbar;
import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a53 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ Toolbar b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a53(bs0 bs0Var, Toolbar toolbar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = toolbar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new a53(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new a53(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        String url = this.a.getUrl();
        if (url == null) {
            return null;
        }
        this.b.setSubtitle(url);
        return y44.a;
    }
}
