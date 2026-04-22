package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h21 implements mi3 {
    public gf2 a;
    public Bitmap b;
    public Bitmap c;
    public final GradientDrawable d;
    public final GradientDrawable e;

    public h21(gf2 gf2Var) {
        gf2Var.getClass();
        this.a = gf2Var;
        this.d = new GradientDrawable();
        this.e = new GradientDrawable();
    }

    public static final void e(GradientDrawable gradientDrawable, Rect rect, ff2 ff2Var) {
        int i = ff2Var.a;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            gradientDrawable.setShape(1);
            return;
        }
        gradientDrawable.setShape(0);
        float fMin = Math.min(rect.width() / 2.0f, rect.height() / 2.0f);
        float fMin2 = Math.min(fMin, ff2Var.b);
        float fMin3 = Math.min(fMin, ff2Var.c);
        float fMin4 = Math.min(fMin, ff2Var.d);
        float fMin5 = Math.min(fMin, ff2Var.e);
        gradientDrawable.setCornerRadii(new float[]{fMin2, fMin2, fMin3, fMin3, fMin4, fMin4, fMin5, fMin5});
    }

    @Override // defpackage.mi3
    public final void a(gf2 gf2Var) {
        this.a = gf2Var;
    }

    @Override // defpackage.mi3
    public final void b(Rect rect) {
        int i = this.a.l;
        GradientDrawable gradientDrawable = this.d;
        gradientDrawable.setColor(i);
        e(gradientDrawable, rect, this.a.a);
        int i2 = this.a.m;
        GradientDrawable gradientDrawable2 = this.e;
        gradientDrawable2.setColor(i2);
        e(gradientDrawable2, rect, this.a.a);
        int iWidth = rect.width();
        int iHeight = rect.height();
        gradientDrawable.setSize(iWidth, iHeight);
        gradientDrawable.setBounds(0, 0, iWidth, iHeight);
        gradientDrawable2.setSize(iWidth, iHeight);
        gradientDrawable2.setBounds(0, 0, iWidth, iHeight);
        this.b = d(gradientDrawable, iWidth, iHeight);
        this.c = d(gradientDrawable2, iWidth, iHeight);
    }

    @Override // defpackage.mi3
    public final void c(Canvas canvas, Path path) {
        path.getClass();
        int iSave = canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        try {
            gf2 gf2Var = this.a;
            int i = gf2Var.i;
            float f = gf2Var.k;
            float f2 = gf2Var.n + f;
            Rect rect = gf2Var.d;
            float f3 = rect.left;
            float f4 = rect.top;
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, ((i == 0 || i == 1) ? (-f) - f2 : (-f) + f2) + f3, ((i == 0 || i == 2) ? (-f) - f2 : (-f) + f2) + f4, (Paint) null);
            }
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, ((i == 0 || i == 1) ? (-f) + f2 : (-f) - f2) + f3, ((i == 0 || i == 2) ? (-f) + f2 : (-f) - f2) + f4, (Paint) null);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final Bitmap d(GradientDrawable gradientDrawable, int i, int i2) {
        float f = this.a.k;
        float f2 = 2.0f * f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(n52.A(i + f2), n52.A(i2 + f2), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iSave = canvas.save();
        canvas.translate(f, f);
        try {
            gradientDrawable.draw(canvas);
            canvas.restoreToCount(iSave);
            gf2 gf2Var = this.a;
            return gf2Var.c ? bitmapCreateBitmap : y75.b(gf2Var.b, bitmapCreateBitmap);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
