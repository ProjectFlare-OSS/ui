package ads_mobile_sdk;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pp1 implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public final tl1 a;
    public final WeakReference b;

    public pp1(tl1 tl1Var, WeakReference weakReference) {
        tl1Var.getClass();
        weakReference.getClass();
        this.a = tl1Var;
        this.b = weakReference;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int i;
        float x;
        int i2;
        motionEvent2.getClass();
        if (motionEvent == null) {
            return false;
        }
        if (Math.abs(f) > Math.abs(f2)) {
            i = f > 0.0f ? 1 : 2;
        } else {
            if (f2 <= 0.0f) {
                if (f2 < 0.0f) {
                    i = 4;
                }
                return false;
            }
            i = 8;
        }
        if (i != this.a.e()) {
            return false;
        }
        if (i == 1 || i == 2) {
            x = (motionEvent2.getX() - motionEvent.getX()) / f;
        } else {
            if (i != 4 && i != 8) {
                i2 = 0;
                this.a.a((View) this.b.get(), i2);
                return false;
            }
            x = (motionEvent2.getY() - motionEvent.getY()) / f2;
        }
        i2 = (int) (x * 1000.0f);
        this.a.a((View) this.b.get(), i2);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!this.a.d()) {
            return false;
        }
        this.a.c();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }
}
