package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class li3 {
    public static final int[] i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};
    public int a;
    public int b;
    public int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public li3(xm5 xm5Var) {
        this.d = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new gb0(false));
        this.e = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new gb0(true));
        this.f = new tg4();
        this.g = new z51(5);
        this.h = new ye2(16);
        this.a = 4;
        this.b = Integer.MAX_VALUE;
        this.c = 20;
    }

    public void a(int i2) {
        this.a = x60.f(i2, 68);
        this.b = x60.f(i2, 20);
        this.c = x60.f(i2, 0);
        ((Paint) this.d).setColor(this.a);
    }

    public li3() {
        this.h = new Path();
        Paint paint = new Paint();
        this.g = paint;
        this.d = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f = new Paint(paint2);
    }
}
