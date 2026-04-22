package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai1 implements View.OnTouchListener {
    public final /* synthetic */ bi1 a;
    public final /* synthetic */ zh1 b;

    public ai1(bi1 bi1Var, zh1 zh1Var) {
        this.a = bi1Var;
        this.b = zh1Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        if (this.a.a() == motionEvent.getDownTime()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0 && action != 4) {
            return false;
        }
        this.b.c().o();
        return true;
    }
}
