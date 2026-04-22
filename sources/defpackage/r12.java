package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r12 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ u12 b;

    public /* synthetic */ r12(u12 u12Var, int i) {
        this.a = i;
        this.b = u12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        u12 u12Var = this.b;
        switch (i) {
            case 0:
                Drawable.Callback callback = u12Var.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(u12Var);
                    return;
                }
                return;
            default:
                Semaphore semaphore = u12Var.M;
                da0 da0Var = u12Var.o;
                if (da0Var == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    da0Var.r(u12Var.b.a());
                    if (u12.S && u12Var.K) {
                        if (u12Var.N == null) {
                            u12Var.N = new Handler(Looper.getMainLooper());
                            u12Var.O = new r12(u12Var, 0);
                        }
                        u12Var.N.post(u12Var.O);
                    }
                    break;
                } catch (InterruptedException unused) {
                } catch (Throwable th) {
                    semaphore.release();
                    throw th;
                }
                semaphore.release();
                return;
        }
    }
}
