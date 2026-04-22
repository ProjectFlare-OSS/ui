package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n61 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ n61(o61 o61Var, int i) {
        this.a = i;
        this.b = o61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        o61 o61Var = this.b;
        switch (i) {
            case 0:
                ViewParent parent = o61Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                o61Var.a();
                View view = o61Var.d;
                if (view.isEnabled() && !view.isLongClickable() && o61Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    o61Var.g = true;
                    break;
                }
                break;
        }
    }
}
