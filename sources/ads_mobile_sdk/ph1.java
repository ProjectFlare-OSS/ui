package ads_mobile_sdk;

import android.view.MotionEvent;
import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ph1 {
    public MotionEvent b;
    public final ArrayDeque a = new ArrayDeque();
    public nh1 c = new nh1();

    public final synchronized void a(MotionEvent motionEvent) {
        try {
            if (motionEvent.getAction() == 1) {
                this.b = MotionEvent.obtain(motionEvent);
            }
            nh1 nh1Var = this.c;
            nh1Var.getClass();
            int action = motionEvent.getAction();
            if (action == 0) {
                nh1Var.a++;
                nh1Var.g = 0.0d;
                nh1Var.e = motionEvent.getRawX();
                nh1Var.f = motionEvent.getRawY();
                nh1Var.h = motionEvent.getX();
                nh1Var.i = motionEvent.getY();
                nh1Var.j = motionEvent.getRawX();
                nh1Var.k = motionEvent.getRawY();
            } else if (action == 1) {
                nh1Var.c++;
                nh1Var.g = Math.hypot(((double) motionEvent.getRawX()) - nh1Var.e, ((double) motionEvent.getRawY()) - nh1Var.f) + nh1Var.g;
                nh1Var.e = motionEvent.getRawX();
                nh1Var.f = motionEvent.getRawY();
            } else if (action == 2) {
                nh1Var.b += (long) (motionEvent.getHistorySize() + 1);
                nh1Var.g = Math.hypot(((double) motionEvent.getRawX()) - nh1Var.e, ((double) motionEvent.getRawY()) - nh1Var.f) + nh1Var.g;
                nh1Var.e = motionEvent.getRawX();
                nh1Var.f = motionEvent.getRawY();
            } else if (action == 3) {
                nh1Var.d++;
            }
            if (this.a.size() >= 6) {
                this.a.remove();
            }
            this.a.add(new oh1(motionEvent));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(HashMap map) {
        try {
            MotionEvent motionEvent = this.b;
            if (motionEvent != null) {
                map.put("nv", motionEvent);
            }
            map.put("oe", this.c);
            ArrayDeque arrayDeque = this.a;
            map.put("ro", arrayDeque.toArray(new oh1[arrayDeque.size()]));
            this.c = new nh1();
            this.a.clear();
            MotionEvent motionEvent2 = this.b;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                this.b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
