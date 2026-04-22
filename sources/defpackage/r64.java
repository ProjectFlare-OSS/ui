package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r64 implements Runnable {
    public final /* synthetic */ l35 a;
    public final /* synthetic */ cp b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ r64(l35 l35Var, cp cpVar, int i, Runnable runnable) {
        this.a = l35Var;
        this.b = cpVar;
        this.c = i;
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final cp cpVar = this.b;
        final int i = this.c;
        Runnable runnable = this.d;
        final l35 l35Var = this.a;
        qb3 qb3Var = (qb3) l35Var.f;
        int i2 = 1;
        try {
            try {
                qb3 qb3Var2 = (qb3) l35Var.c;
                Objects.requireNonNull(qb3Var2);
                qb3Var.n(new s64(qb3Var2, i2));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) l35Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    qb3Var.n(new zv3() { // from class: q64
                        @Override // defpackage.zv3
                        public final Object c() {
                            ((bk1) l35Var.d).y(cpVar, i + 1, false);
                            return null;
                        }
                    });
                } else {
                    l35Var.m(cpVar, i);
                }
                runnable.run();
            } catch (yv3 unused) {
                ((bk1) l35Var.d).y(cpVar, i + 1, false);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
