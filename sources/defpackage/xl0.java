package defpackage;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl0 implements t80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kz2 b;

    public /* synthetic */ xl0(kz2 kz2Var, int i) {
        this.a = i;
        this.b = kz2Var;
    }

    @Override // defpackage.t80
    public final Object x(q7 q7Var) {
        int i = this.a;
        kz2 kz2Var = this.b;
        switch (i) {
            case 0:
                return new zl0((Context) q7Var.a(Context.class), ((a11) q7Var.a(a11.class)).c(), q7Var.b(kz2.a(ke1.class)), q7Var.c(wm0.class), (Executor) q7Var.h(kz2Var));
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(kz2Var, q7Var);
        }
    }
}
