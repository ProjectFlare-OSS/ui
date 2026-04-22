package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ui2 implements View.OnTouchListener {
    public final GestureDetector a;

    public ui2(Context context) {
        context.getClass();
        this.a = new GestureDetector(context, new ti2(this));
    }

    public void a() {
    }

    public void b() {
    }

    public abstract void c();

    public abstract void d();

    public void e() {
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        return this.a.onTouchEvent(motionEvent);
    }
}
