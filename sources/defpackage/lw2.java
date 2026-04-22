package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lw2 implements mi3 {
    public gf2 a;
    public Bitmap b;
    public final GradientDrawable c;
    public final GradientDrawable d;

    public lw2(gf2 gf2Var) {
        gf2Var.getClass();
        this.a = gf2Var;
        this.c = new GradientDrawable();
        this.d = new GradientDrawable();
    }

    @Override // defpackage.mi3
    public final void a(gf2 gf2Var) {
        this.a = gf2Var;
    }

    @Override // defpackage.mi3
    public final void b(Rect rect) throws Throwable {
        float f;
        float f2;
        float[] fArr;
        float f3;
        float[] fArr2;
        int i = (int) this.a.k;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i2 = iWidth + i;
        int i3 = iHeight + i;
        GradientDrawable gradientDrawable = this.c;
        gradientDrawable.setSize(i2, i3);
        gradientDrawable.setStroke(i, this.a.l);
        int i4 = this.a.a.a;
        if (i4 != 0) {
            if (i4 == 1) {
                gradientDrawable.setShape(1);
            }
            f = 0.0f;
        } else {
            f = 0.0f;
            float fMin = Math.min(iWidth / 2.0f, iHeight / 2.0f);
            gf2 gf2Var = this.a;
            ff2 ff2Var = gf2Var.a;
            int i5 = gf2Var.i;
            if (i5 == 0) {
                f2 = ff2Var.d;
            } else if (i5 == 1) {
                f2 = ff2Var.c;
            } else if (i5 == 2) {
                f2 = ff2Var.e;
            } else {
                if (i5 != 3) {
                    xw.p(pk4.n(new StringBuilder("LightSource "), this.a.i, " is not supported."));
                    return;
                }
                f2 = ff2Var.b;
            }
            float fMin2 = Math.min(fMin, f2);
            gradientDrawable.setShape(0);
            int i6 = this.a.i;
            if (i6 == 0) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, fMin2, fMin2, 0.0f, 0.0f};
            } else if (i6 == 1) {
                fArr = new float[]{0.0f, 0.0f, fMin2, fMin2, 0.0f, 0.0f, 0.0f, 0.0f};
            } else if (i6 == 2) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fMin2, fMin2};
            } else {
                if (i6 != 3) {
                    xw.p(pk4.n(new StringBuilder("LightSource "), this.a.i, " is not supported."));
                    return;
                }
                fArr = new float[]{fMin2, fMin2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            gradientDrawable.setCornerRadii(fArr);
        }
        GradientDrawable gradientDrawable2 = this.d;
        gradientDrawable2.setSize(i2, i3);
        gradientDrawable2.setStroke(i, this.a.m);
        int i7 = this.a.a.a;
        if (i7 == 0) {
            float fMin3 = Math.min(iWidth / 2.0f, iHeight / 2.0f);
            gf2 gf2Var2 = this.a;
            ff2 ff2Var2 = gf2Var2.a;
            int i8 = gf2Var2.i;
            if (i8 == 0) {
                f3 = ff2Var2.b;
            } else if (i8 == 1) {
                f3 = ff2Var2.d;
            } else if (i8 == 2) {
                f3 = ff2Var2.c;
            } else {
                if (i8 != 3) {
                    xw.p(pk4.n(new StringBuilder("LightSource "), this.a.i, " is not supported."));
                    return;
                }
                f3 = ff2Var2.e;
            }
            float fMin4 = Math.min(fMin3, f3);
            gradientDrawable2.setShape(0);
            int i9 = this.a.i;
            if (i9 == 0) {
                fArr2 = new float[]{fMin4, fMin4, f, f, f, f, f, f};
            } else if (i9 == 1) {
                fArr2 = new float[]{f, f, f, f, f, f, fMin4, fMin4};
            } else if (i9 == 2) {
                fArr2 = new float[]{f, f, fMin4, fMin4, f, f, f, f};
            } else {
                if (i9 != 3) {
                    xw.p(pk4.n(new StringBuilder("LightSource "), this.a.i, " is not supported."));
                    return;
                }
                fArr2 = new float[]{f, f, f, f, fMin4, fMin4, f, f};
            }
            gradientDrawable2.setCornerRadii(fArr2);
        } else if (i7 == 1) {
            gradientDrawable2.setShape(1);
        }
        gradientDrawable.setSize(i2, i3);
        gradientDrawable.setBounds(0, 0, i2, i3);
        gradientDrawable2.setSize(i2, i3);
        gradientDrawable2.setBounds(0, 0, i2, i3);
        gf2 gf2Var3 = this.a;
        float f4 = gf2Var3.k;
        int i10 = gf2Var3.i;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f5 = (i10 == 0 || i10 == 1) ? -f4 : f;
        float f6 = (i10 == 0 || i10 == 2) ? -f4 : f;
        int iSave = canvas.save();
        canvas.translate(f5, f6);
        try {
            gradientDrawable.draw(canvas);
            float f7 = (i10 == 2 || i10 == 3) ? -f4 : f;
            float f8 = (i10 == 1 || i10 == 3) ? -f4 : f;
            iSave = canvas.save();
            canvas.translate(f7, f8);
            try {
                gradientDrawable2.draw(canvas);
                canvas.restoreToCount(iSave);
                gf2 gf2Var4 = this.a;
                if (!gf2Var4.c) {
                    bitmapCreateBitmap = y75.b(gf2Var4.b, bitmapCreateBitmap);
                }
                this.b = bitmapCreateBitmap;
            } finally {
            }
        } finally {
        }
    }

    @Override // defpackage.mi3
    public final void c(Canvas canvas, Path path) {
        path.getClass();
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                Rect rect = this.a.d;
                canvas.drawBitmap(bitmap, rect.left, rect.top, (Paint) null);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
