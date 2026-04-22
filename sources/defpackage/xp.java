package defpackage;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xp implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zp b;

    public /* synthetic */ xp(zp zpVar, int i) {
        this.a = i;
        this.b = zpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        zp zpVar = this.b;
        switch (i) {
            case 0:
                ValueAnimator valueAnimator = zpVar.g;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                }
                ValueAnimator valueAnimator2 = zpVar.g;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                View view = zpVar.e;
                if (view != null && vk5.v(view)) {
                    vk5.A(view, zpVar.b);
                }
                zpVar.e = null;
                zpVar.c.quitSafely();
                break;
            case 1:
                zpVar.a(zpVar.h, null);
                break;
            case 2:
                View view2 = zpVar.e;
                if (view2 != null && vk5.v(view2)) {
                    vk5.A(view2, zpVar.b);
                }
                zpVar.e = null;
                zpVar.f = 0;
                break;
            default:
                View view3 = zpVar.e;
                if ((view3 != null ? view3.getParent() : null) == null) {
                    View view4 = new View(zpVar.a);
                    view4.setBackgroundColor(0);
                    try {
                        vk5.d(view4, new WindowManager.LayoutParams(-1, -1, 2032, 66328, -3), zpVar.b);
                        zpVar.e = view4;
                        zpVar.f = 0;
                    } catch (WindowManager.BadTokenException e) {
                        Log.e("VolumeStyles", "", e);
                        FirebaseCrashlytics.getInstance().recordException(e);
                        return;
                    } catch (IllegalStateException e2) {
                        Log.e("VolumeStyles", "", e2);
                        FirebaseCrashlytics.getInstance().recordException(e2);
                    } catch (RuntimeException e3) {
                        Log.e("VolumeStyles", "", e3);
                        FirebaseCrashlytics.getInstance().recordException(e3);
                        return;
                    }
                    break;
                }
                break;
        }
    }
}
