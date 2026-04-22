package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tombayley.volumepanel.service.ui.panels.PanelParanoid;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lo2 implements View.OnTouchListener {
    public boolean a;
    public float b;
    public float c;
    public final int d;
    public final /* synthetic */ PanelParanoid e;

    public lo2(PanelParanoid panelParanoid) {
        this.e = panelParanoid;
        Context context = panelParanoid.getContext();
        this.d = nm4.f(context, 8, context);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
            this.a = false;
            return true;
        }
        if (action != 1) {
            if ((action != 2 && action != 3) || ((float) Math.sqrt(((float) Math.pow(motionEvent.getX() - this.b, 2.0d)) + ((float) Math.pow(motionEvent.getY() - this.c, 2.0d)))) <= this.d) {
                return true;
            }
            if (!this.a) {
                this.a = true;
                return false;
            }
        } else if (!this.a) {
            this.e.z();
            return true;
        }
        return false;
    }
}
