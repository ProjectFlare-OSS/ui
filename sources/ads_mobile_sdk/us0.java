package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import defpackage.y84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class us0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ zs0 a;
    public final /* synthetic */ ts0 b;
    public final /* synthetic */ ts0 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us0(zs0 zs0Var, ts0 ts0Var, ts0 ts0Var2, boolean z, boolean z2, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = zs0Var;
        this.b = ts0Var;
        this.c = ts0Var2;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new us0(this.a, this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((us0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        y44 y44Var;
        y84 videoLifecycleCallbacks;
        y84 videoLifecycleCallbacks2;
        y84 videoLifecycleCallbacks3;
        y84 videoLifecycleCallbacks4;
        y84 videoLifecycleCallbacks5;
        wx4.L(obj);
        zs0 zs0Var = this.a;
        Object obj2 = zs0Var.f;
        ts0 ts0Var = this.b;
        ts0 ts0Var2 = this.c;
        boolean z = this.d;
        boolean z2 = this.e;
        synchronized (obj2) {
            boolean z3 = ts0Var != ts0Var2;
            try {
                boolean z4 = zs0Var.k;
                boolean z5 = !z4 && ts0Var2 == ts0.PLAYING;
                boolean z6 = z3 && ts0Var2 == ts0.PLAYING;
                boolean z7 = z3 && ts0Var2 == ts0.PAUSED;
                boolean z8 = z3 && ts0Var2 == ts0.ENDED;
                boolean z9 = z != z2;
                zs0Var.k = z4 || z5;
                if (z5 && (videoLifecycleCallbacks5 = zs0Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks5.onVideoStart();
                }
                if (z6 && (videoLifecycleCallbacks4 = zs0Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks4.onVideoPlay();
                }
                if (z7 && (videoLifecycleCallbacks3 = zs0Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks3.onVideoPause();
                }
                if (z8 && (videoLifecycleCallbacks2 = zs0Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks2.onVideoEnd();
                }
                if (z9 && (videoLifecycleCallbacks = zs0Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks.onVideoMute(z2);
                }
                y44Var = y44.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y44Var;
    }
}
