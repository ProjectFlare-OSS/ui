package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fv0 implements bv0, vu3 {
    public final Context a;

    public fv0(Context context, int i) {
        switch (i) {
            case 1:
                this.a = context;
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    @Override // defpackage.bv0
    public void a(mk5 mk5Var) {
        ia0 ia0Var = new ia0("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ia0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ya0(this, mk5Var, threadPoolExecutor, 4));
    }

    @Override // defpackage.vu3
    public wu3 c(xt xtVar) {
        String str = (String) xtVar.d;
        qn1 qn1Var = (qn1) xtVar.a;
        qn1Var.getClass();
        if (str == null || str.length() == 0) {
            xw.l("Must set a non-null database name to a configuration that uses the no backup directory.");
            return null;
        }
        xt xtVar2 = new xt(this.a, str, qn1Var, true);
        return new j81((Context) xtVar2.c, (String) xtVar2.d, (qn1) xtVar2.a, xtVar2.b);
    }
}
