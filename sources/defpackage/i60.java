package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i60 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i60(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                o60 o60Var = (o60) obj;
                EditText editText = o60Var.z0;
                if (view == editText || !editText.hasFocus()) {
                    return false;
                }
                o60Var.z0.clearFocus();
                ((InputMethodManager) o60Var.o().getSystemService("input_method")).hideSoftInputFromWindow(o60Var.z0.getWindowToken(), 0);
                o60Var.z0.clearFocus();
                return true;
            default:
                hy1 hy1Var = (hy1) obj;
                fy1 fy1Var = hy1Var.r;
                Handler handler = hy1Var.v;
                aj ajVar = hy1Var.z;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && ajVar != null && ajVar.isShowing() && x >= 0 && x < ajVar.getWidth() && y >= 0 && y < ajVar.getHeight()) {
                    handler.postDelayed(fy1Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(fy1Var);
                }
                return false;
        }
    }
}
