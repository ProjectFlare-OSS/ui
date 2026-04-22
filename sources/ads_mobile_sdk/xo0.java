package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import defpackage.vk4;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xo0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ defpackage.kk1 c;
    public final /* synthetic */ Class d = AdActivity.class;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo0(Context context, Context context2, defpackage.kk1 kk1Var) {
        super(0);
        this.a = context;
        this.b = context2;
        this.c = kk1Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        e41 e41Var = vk4.a;
        WeakReference weakReference = new WeakReference(this.a);
        Context context = this.b;
        context.getClass();
        Context context2 = this.b;
        context2.getClass();
        defpackage.kk1 kk1Var = this.c;
        kk1Var.getClass();
        Class cls = this.d;
        cls.getClass();
        return new b80(context, (Application) context2, weakReference, kk1Var, cls);
    }
}
