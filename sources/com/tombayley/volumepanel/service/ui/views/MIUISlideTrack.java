package com.tombayley.volumepanel.service.ui.views;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;
import defpackage.ec1;
import defpackage.ei4;
import defpackage.hn3;
import defpackage.kn3;
import defpackage.pl0;
import defpackage.v50;
import defpackage.z2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MIUISlideTrack extends kn3 {
    public static final /* synthetic */ int R = 0;
    public final hn3 N;
    public final hn3 O;
    public v50 P;
    public final Path Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MIUISlideTrack(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        hn3 hn3Var = new hn3();
        final int i3 = 1;
        hn3Var.e = true;
        final int i4 = 0;
        hn3Var.c = new Runnable(this) { // from class: i22
            public final /* synthetic */ MIUISlideTrack b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                MIUISlideTrack mIUISlideTrack = this.b;
                switch (i5) {
                    case 0:
                        int i6 = MIUISlideTrack.R;
                        mIUISlideTrack.invalidate();
                        break;
                    default:
                        int i7 = MIUISlideTrack.R;
                        mIUISlideTrack.invalidate();
                        break;
                }
            }
        };
        this.N = hn3Var;
        hn3 hn3Var2 = new hn3();
        hn3Var2.e = true;
        hn3Var2.c = new Runnable(this) { // from class: i22
            public final /* synthetic */ MIUISlideTrack b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i3;
                MIUISlideTrack mIUISlideTrack = this.b;
                switch (i5) {
                    case 0:
                        int i6 = MIUISlideTrack.R;
                        mIUISlideTrack.invalidate();
                        break;
                    default:
                        int i7 = MIUISlideTrack.R;
                        mIUISlideTrack.invalidate();
                        break;
                }
            }
        };
        this.O = hn3Var2;
        this.Q = new Path();
    }

    @Override // defpackage.mm3
    public final void b() {
        int thumbUnselectedColor = getThumbUnselectedColor();
        this.P.getClass();
        hn3 hn3Var = this.O;
        hn3Var.getClass();
        hn3Var.c(new ec1(ei4.e(Integer.valueOf(thumbUnselectedColor), Integer.valueOf(thumbUnselectedColor)), z2.a, -1L));
    }

    @Override // defpackage.mm3
    public final void c() {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        RectF rectF = this.i;
        float f = rectF.bottom;
        float f2 = rectF.top;
        int i = (int) (f - f2);
        int i2 = i / 2;
        float f3 = paddingLeft;
        float f4 = (((this.e - f3) - paddingRight) * this.n) + f3;
        float f5 = rectF.left;
        float f6 = i;
        if (f4 - f5 < f6) {
            f4 = f5 + f6;
        }
        rectF.right = f4;
        int i3 = this.j / 2;
        Drawable drawable = this.q;
        if (drawable != null) {
            int i4 = ((int) f4) - i2;
            drawable.setBounds(i4 - i3, (((int) f2) + i2) - i3, i4 + i3, (((int) f) - i2) + i3);
        }
        Path path = this.Q;
        path.reset();
        path.addRoundRect(getRectThumb(), getCornerRadius(), getCornerRadius(), Path.Direction.CW);
    }

    @Override // defpackage.kn3
    public final void e() {
        if (this.E) {
            float f = getRectBackground().right - getRectBackground().left;
            float f2 = getRectBackground().left;
            RectF rectF = this.B;
            rectF.left = f2;
            float f3 = getRectBackground().left;
            float f4 = this.H;
            rectF.right = (f * f4) + f3;
            Paint paint = this.A;
            if (f4 > 0.5f) {
                paint.setColor(getThumbIconSelectedColor());
            } else {
                paint.setColor(getPaintMainText().getColor());
            }
        }
        RectF rectCountDownProgress = getRectCountDownProgress();
        Rect rect = new Rect();
        rectCountDownProgress.roundOut(rect);
        this.N.setBounds(rect);
    }

    public final Path getThumbClipPath() {
        return this.Q;
    }

    public final void setProgressColorData(v50 v50Var) {
        v50Var.getClass();
        this.P = v50Var;
        this.N.b(v50Var);
        b();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MIUISlideTrack(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MIUISlideTrack(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MIUISlideTrack(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ MIUISlideTrack(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
