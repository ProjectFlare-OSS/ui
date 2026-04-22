package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n51 implements bv0 {
    public final Context a;
    public final l51 b;
    public final m51 c;
    public final Object d = new Object();
    public Handler e;
    public ThreadPoolExecutor f;
    public ThreadPoolExecutor g;
    public mk5 h;

    public n51(Context context, l51 l51Var) {
        vl5.l(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = l51Var;
        this.c = o51.d;
    }

    @Override // defpackage.bv0
    public final void a(mk5 mk5Var) {
        synchronized (this.d) {
            this.h = mk5Var;
        }
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ia0("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                this.f.execute(new d5(19, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final f61 c() {
        try {
            m51 m51Var = this.c;
            Context context = this.a;
            l51 l51Var = this.b;
            m51Var.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{l51Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            l21 l21VarA = k51.a(context, Collections.unmodifiableList(arrayList));
            int i = l21VarA.a;
            if (i != 0) {
                ki4.g(pk4.l(i, "fetchFonts failed (", ")"));
                return null;
            }
            f61[] f61VarArr = (f61[]) l21VarA.b.get(0);
            if (f61VarArr != null && f61VarArr.length != 0) {
                return f61VarArr[0];
            }
            ki4.g("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            ki4.m("provider not found", e);
            return null;
        }
    }
}
