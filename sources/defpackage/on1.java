package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class on1 implements b33 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ on1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void b(boolean z) {
    }

    @Override // defpackage.b33
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                sn1 sn1Var = (sn1) this.b;
                cd cdVar = sn1Var.s;
                sn1Var.x.onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = sn1Var.t;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (sn1Var.l != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int iFindPointerIndex = motionEvent.findPointerIndex(sn1Var.l);
                    if (iFindPointerIndex >= 0) {
                        sn1Var.k(actionMasked, iFindPointerIndex, motionEvent);
                    }
                    o33 o33Var = sn1Var.c;
                    if (o33Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (iFindPointerIndex >= 0) {
                                    sn1Var.t(sn1Var.o, iFindPointerIndex, motionEvent);
                                    sn1Var.q(o33Var);
                                    sn1Var.r.removeCallbacks(cdVar);
                                    cdVar.run();
                                    sn1Var.r.invalidate();
                                }
                                break;
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = sn1Var.t;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == sn1Var.l) {
                                    sn1Var.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    sn1Var.t(sn1Var.o, actionIndex, motionEvent);
                                }
                                break;
                            }
                        }
                        sn1Var.r(null, 0);
                        sn1Var.l = -1;
                        break;
                    }
                }
                break;
            default:
                motionEvent.getClass();
                break;
        }
    }

    @Override // defpackage.b33
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int iFindPointerIndex;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                sn1 sn1Var = (sn1) obj;
                sn1Var.x.onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                pn1 pn1Var = null;
                if (actionMasked == 0) {
                    sn1Var.l = motionEvent.getPointerId(0);
                    sn1Var.d = motionEvent.getX();
                    sn1Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker = sn1Var.t;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                    }
                    sn1Var.t = VelocityTracker.obtain();
                    if (sn1Var.c == null) {
                        ArrayList arrayList = sn1Var.p;
                        if (!arrayList.isEmpty()) {
                            View viewN = sn1Var.n(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    pn1 pn1Var2 = (pn1) arrayList.get(size);
                                    if (pn1Var2.e.a == viewN) {
                                        pn1Var = pn1Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (pn1Var != null) {
                            o33 o33Var = pn1Var.e;
                            sn1Var.d -= pn1Var.i;
                            sn1Var.e -= pn1Var.j;
                            sn1Var.m(o33Var, true);
                            if (sn1Var.a.remove(o33Var.a)) {
                                sn1Var.m.b(sn1Var.r, o33Var);
                            }
                            sn1Var.r(o33Var, pn1Var.f);
                            sn1Var.t(sn1Var.o, 0, motionEvent);
                        }
                    }
                } else if (actionMasked == 3 || actionMasked == 1) {
                    sn1Var.l = -1;
                    sn1Var.r(null, 0);
                } else {
                    int i2 = sn1Var.l;
                    if (i2 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i2)) >= 0) {
                        sn1Var.k(actionMasked, iFindPointerIndex, motionEvent);
                    }
                }
                VelocityTracker velocityTracker2 = sn1Var.t;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (sn1Var.c == null) {
                    break;
                }
                break;
            default:
                motionEvent.getClass();
                if (motionEvent.getAction() == 0 && recyclerView.D(motionEvent.getX(), motionEvent.getY()) == null) {
                    ((vo2) obj).o();
                }
                break;
        }
        return false;
    }

    @Override // defpackage.b33
    public final void e(boolean z) {
        switch (this.a) {
            case 0:
                if (z) {
                    ((sn1) this.b).r(null, 0);
                    break;
                }
                break;
        }
    }
}
