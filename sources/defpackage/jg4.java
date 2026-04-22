package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jg4 implements Executor {
    public final /* synthetic */ int a;
    public final Object b;

    public jg4() {
        this.a = 2;
        i43 i43Var = new i43(Looper.getMainLooper());
        Looper.getMainLooper();
        this.b = i43Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((Handler) ((x24) obj).c).post(runnable);
                break;
            case 1:
                ci5 ci5Var = ((ji5) ((do5) obj).b).g;
                ji5.l(ci5Var);
                ci5Var.y(runnable);
                break;
            default:
                ((i43) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ jg4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
