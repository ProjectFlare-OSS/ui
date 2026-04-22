package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rn1 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ sn1 b;

    public rn1(sn1 sn1Var) {
        this.b = sn1Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View viewN;
        o33 o33VarM;
        sn1 sn1Var = this.b;
        qn1 qn1Var = sn1Var.m;
        if (!this.a || (viewN = sn1Var.n(motionEvent)) == null || (o33VarM = sn1Var.r.M(viewN)) == null) {
            return;
        }
        RecyclerView recyclerView = sn1Var.r;
        if ((qn1.c(qn1Var.f(recyclerView, o33VarM), recyclerView.getLayoutDirection()) & 16711680) != 0) {
            int pointerId = motionEvent.getPointerId(0);
            int i = sn1Var.l;
            if (pointerId == i) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                sn1Var.d = x;
                sn1Var.e = y;
                sn1Var.i = 0.0f;
                sn1Var.h = 0.0f;
                if (qn1Var.m()) {
                    sn1Var.r(o33VarM, 2);
                }
            }
        }
    }
}
