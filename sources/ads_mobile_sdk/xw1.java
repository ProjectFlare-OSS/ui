package ads_mobile_sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import defpackage.di3;
import defpackage.dv3;
import defpackage.fl4;
import defpackage.ut4;
import defpackage.ux4;
import defpackage.wx4;
import defpackage.xw;
import defpackage.y44;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xw1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ex1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw1(ex1 ex1Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = ex1Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new xw1(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new xw1(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        Context context = this.a.c;
        fy1 fy1Var = fl4.a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            xw.l("Application Context cannot be null");
            return null;
        }
        if (!fy1Var.a) {
            fy1Var.a = true;
            ty1 ty1VarA = ty1.a();
            ty1VarA.c.getClass();
            ut4 ut4Var = new ut4();
            ux4 ux4Var = ty1VarA.b;
            Handler handler = new Handler();
            ux4Var.getClass();
            ty1VarA.d = new ve0(handler, applicationContext, ut4Var, ty1VarA);
            n4.d.a(applicationContext);
            mx1.a(applicationContext);
            WindowManager windowManager = gy1.a;
            gy1.c = applicationContext.getResources().getDisplayMetrics().density;
            gy1.a = (WindowManager) applicationContext.getSystemService("window");
            applicationContext.registerReceiver(new di3(1), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
            f41.b.a = applicationContext.getApplicationContext();
            o oVar = o.f;
            if (!oVar.c) {
                oVar.d.a(applicationContext);
                qh qhVar = oVar.d;
                qhVar.c = oVar;
                qhVar.b();
                oVar.e = oVar.d.b;
                oVar.c = true;
            }
            wm2.d.a = new WeakReference(applicationContext);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            applicationContext.registerReceiver(new vm2(), intentFilter);
        }
        return y44.a;
    }
}
