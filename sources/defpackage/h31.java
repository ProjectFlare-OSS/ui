package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.Choreographer;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h31 extends Drawable implements Choreographer.FrameCallback {
    public final int a;
    public final int b;
    public final int c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final Rect f = new Rect();
    public final TextPaint g = new TextPaint(1);
    public long h;
    public boolean i;
    public g31 j;

    public h31(Context context) {
        this.a = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_particle_min_size);
        this.b = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_particle_max_size);
        this.c = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_anchor_offset);
    }

    public final void a(Canvas canvas, g31 g31Var) {
        float f = g31Var.e;
        TextPaint textPaint = this.g;
        textPaint.setTextSize(f);
        String str = g31Var.a;
        textPaint.getTextBounds(str, 0, str.length(), this.f);
        canvas.drawText(str, g31Var.b - (r5.width() / 2.0f), (g31Var.c + g31Var.d) - (r5.height() / 2.0f), textPaint);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        g31 g31Var = this.j;
        if (g31Var != null) {
            g31Var.d = (float) ((Math.sin(Math.toRadians(System.currentTimeMillis() / 8)) * 16.0d) - ((double) this.c));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.h;
        ArrayList arrayList = this.d;
        if (j2 != 0) {
            float f = (jCurrentTimeMillis - j2) / 1000.0f;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    g31 g31Var2 = (g31) obj;
                    g31Var2.f = (1000.0f * f) + g31Var2.f;
                    int iOrdinal = g31Var2.g.ordinal();
                    if (iOrdinal == 0) {
                        g31Var2.c -= g31Var2.f * f;
                    } else if (iOrdinal != 1) {
                        ki4.a();
                        return;
                    } else {
                        g31Var2.c = (g31Var2.f * f) + g31Var2.c;
                    }
                    float f2 = g31Var2.c;
                    float f3 = getBounds().top;
                    float f4 = g31Var2.e;
                    if (f2 < f3 - (2.0f * f4) || f4 < 0.0f) {
                        arrayList2.add(g31Var2);
                    }
                } else if (!arrayList2.isEmpty()) {
                    arrayList.removeAll(arrayList2);
                    arrayList2.clear();
                }
            }
        }
        this.h = jCurrentTimeMillis;
        if (this.j == null && arrayList.isEmpty()) {
            this.i = false;
        } else {
            Choreographer.getInstance().postFrameCallback(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        g31 g31Var = this.j;
        if (g31Var != null) {
            a(canvas, g31Var);
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a(canvas, (g31) arrayList.get(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
