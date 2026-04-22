package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.dk4;
import defpackage.es4;
import defpackage.sw4;
import defpackage.sy1;
import defpackage.yc4;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do0 implements sw4, es4 {
    public final Context a;
    public final n33 b;
    public final sy1 c;
    public final j5 d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public defpackage.my1 f = defpackage.kj1.b;

    public do0(Context context, j5 j5Var, n33 n33Var, sy1 sy1Var) {
        this.a = context;
        this.b = n33Var;
        this.c = sy1Var;
        this.d = j5Var;
    }

    @Override // defpackage.es4
    public final defpackage.my1 a() {
        return (this.e.getAndSet(true) || !this.d.v()) ? defpackage.kj1.b : this.c.submit((Runnable) new yc4(11, this));
    }

    public final void b() {
        this.f = this.b.a(zg0.EVENT_ID_INIT_GASS_TRACKER, this.c.submit((Callable) new defpackage.oa0(7, this)));
    }

    public final ib c() {
        ib ibVar;
        Context context = this.a;
        try {
            try {
                ibVar = (ib) new co0(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode)).d.poll(5000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                ibVar = null;
            }
            if (ibVar == null) {
                dk4 dk4VarT = ib.t();
                dk4VarT.e(32768L);
                ibVar = (ib) dk4VarT.a();
            }
            return ibVar;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // defpackage.sw4
    public final void b(HashMap map) {
        map.put("gs", this.f);
    }

    @Override // defpackage.sw4
    public final void a(HashMap map, Context context, View view) {
        map.put("gs", this.f);
    }

    @Override // defpackage.sw4
    public final void a(HashMap map) {
        map.put("gs", this.f);
    }
}
