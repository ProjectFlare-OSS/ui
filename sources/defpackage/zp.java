package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.WindowManager;
import com.tombayley.volumepanel.service.MyAccessibilityService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zp {
    public static volatile zp i;
    public final MyAccessibilityService a;
    public final WindowManager b;
    public final HandlerThread c;
    public final Handler d;
    public View e;
    public int f;
    public ValueAnimator g;
    public volatile int h;

    public zp(MyAccessibilityService myAccessibilityService) {
        this.a = myAccessibilityService;
        Object systemService = myAccessibilityService.getSystemService("window");
        systemService.getClass();
        this.b = (WindowManager) systemService;
        HandlerThread handlerThread = new HandlerThread("BackgroundDimThread");
        handlerThread.start();
        this.c = handlerThread;
        this.d = new Handler(handlerThread.getLooper());
        i = this;
    }

    public final void a(int i2, Runnable runnable) {
        if (this.f == i2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.g;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.f), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(400L);
        valueAnimatorOfObject.addUpdateListener(new tb(1, this));
        valueAnimatorOfObject.addListener(new yp(0, runnable));
        valueAnimatorOfObject.start();
        this.g = valueAnimatorOfObject;
    }
}
