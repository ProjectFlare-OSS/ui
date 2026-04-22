package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import defpackage.dt4;
import defpackage.fu4;
import defpackage.ux4;
import defpackage.zu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ty1 implements dt4, zu4 {
    public static ty1 f;
    public float a = 0.0f;
    public final ux4 b;
    public final fu4 c;
    public ve0 d;
    public s4 e;

    public ty1(ux4 ux4Var, fu4 fu4Var) {
        this.b = ux4Var;
        this.c = fu4Var;
    }

    @Override // defpackage.dt4
    public final void a(boolean z) {
        if (!z) {
            l43.g.getClass();
            Handler handler = l43.i;
            if (handler != null) {
                handler.removeCallbacks(l43.k);
                l43.i = null;
                return;
            }
            return;
        }
        l43.g.getClass();
        if (l43.i == null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            l43.i = handler2;
            handler2.post(l43.j);
            l43.i.postDelayed(l43.k, 200L);
        }
    }

    public static ty1 a() {
        if (f == null) {
            f = new ty1(new ux4(), new fu4());
        }
        return f;
    }
}
