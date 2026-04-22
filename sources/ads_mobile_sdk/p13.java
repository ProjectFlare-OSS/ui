package ads_mobile_sdk;

import defpackage.mk5;
import defpackage.y84;
import defpackage.z84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p13 implements y84 {
    public final cl1 a;
    public final defpackage.kf0 b;

    public p13(cl1 cl1Var, defpackage.kf0 kf0Var) {
        cl1Var.getClass();
        kf0Var.getClass();
        this.a = cl1Var;
        this.b = kf0Var;
    }

    @Override // defpackage.y84
    public final void onVideoEnd() {
        y84 videoLifecycleCallbacks;
        z84 z84Var = this.a.m;
        if (z84Var == null || (videoLifecycleCallbacks = z84Var.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        defpackage.kf0 kf0Var = this.b;
        i13 i13Var = new i13(videoLifecycleCallbacks, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(i13Var, null), 2);
    }

    @Override // defpackage.y84
    public final void onVideoMute(boolean z) {
        y84 videoLifecycleCallbacks;
        z84 z84Var = this.a.m;
        if (z84Var == null || (videoLifecycleCallbacks = z84Var.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        defpackage.kf0 kf0Var = this.b;
        k13 k13Var = new k13(videoLifecycleCallbacks, null, z);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(k13Var, null), 2);
    }

    @Override // defpackage.y84
    public final void onVideoPause() {
        y84 videoLifecycleCallbacks;
        z84 z84Var = this.a.m;
        if (z84Var == null || (videoLifecycleCallbacks = z84Var.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        defpackage.kf0 kf0Var = this.b;
        m13 m13Var = new m13(videoLifecycleCallbacks, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(m13Var, null), 2);
    }

    @Override // defpackage.y84
    public final void onVideoPlay() {
        y84 videoLifecycleCallbacks;
        z84 z84Var = this.a.m;
        if (z84Var == null || (videoLifecycleCallbacks = z84Var.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        defpackage.kf0 kf0Var = this.b;
        o13 o13Var = new o13(videoLifecycleCallbacks, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(o13Var, null), 2);
    }

    @Override // defpackage.y84
    public final void onVideoStart() {
    }
}
