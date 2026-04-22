package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh1 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xh1(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                bi1 bi1Var = (bi1) obj2;
                eo2 eo2Var = (eo2) obj;
                int action = motionEvent.getAction();
                if (action == 0 || action == 2) {
                    bi1Var.l(motionEvent.getDownTime());
                    eo2Var.h();
                }
                break;
            case 1:
                cl3 cl3Var = ((fl3) obj2).d;
                zk3 zk3Var = (zk3) obj;
                int action2 = motionEvent.getAction();
                if (action2 == 0) {
                    so2 so2Var = cl3Var.i;
                    view.getClass();
                    so2Var.f(view);
                } else if (action2 == 1) {
                    cl3Var.h.a(zk3Var.a());
                    so2 so2Var2 = cl3Var.i;
                    view.getClass();
                    so2Var2.q(view);
                } else if (action2 == 3) {
                    so2 so2Var3 = cl3Var.i;
                    view.getClass();
                    so2Var3.q(view);
                }
                break;
            case 2:
                mn3 mn3Var = (mn3) obj2;
                o33 o33Var = (o33) obj;
                if (motionEvent.getActionMasked() == 0) {
                    sn1 sn1Var = mn3Var.e;
                    sn1Var.getClass();
                    sn1Var.s(o33Var);
                }
                break;
            default:
                dh4 dh4Var = (dh4) obj2;
                o33 o33Var2 = (o33) obj;
                if (motionEvent.getActionMasked() == 0) {
                    sn1 sn1Var2 = dh4Var.e;
                    sn1Var2.getClass();
                    sn1Var2.s(o33Var2);
                }
                break;
        }
        return false;
    }
}
