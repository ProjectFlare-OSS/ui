package defpackage;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xv3 extends tv3 {
    public float A;
    public final RectF x;
    public float y;
    public float z;

    public xv3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnClickOffset(float f) {
        float shadowOffset = getShadowOffset() + f;
        RectF rectF = this.x;
        rectF.left = shadowOffset;
        rectF.top = (getShadowOffset() / 2.0f) + f;
        rectF.right = (getWidth() - f) - getShadowOffset();
        rectF.bottom = ((getHeight() - f) - getShadowOffset()) - (getShadowOffset() / 2.0f);
        invalidate();
    }

    public final void b(boolean z) {
        if (this.f != z) {
            setChecked(z);
            float f = 1.0f;
            if (getWidth() == 0) {
                AnimatorSet animatorSet = getAnimatorSet();
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z) {
                    setCurrentColor(getOnColor());
                    setIconProgress(0.0f);
                    this.z = -getShadowOffset();
                } else {
                    setCurrentColor(getOffColor());
                    setIconProgress(1.0f);
                    this.z = -((getWidth() - getShadowOffset()) - (this.y * 2.0f));
                }
                q81 listener = getListener();
                if (listener != null) {
                    listener.invoke(Boolean.valueOf(this.f));
                    return;
                }
                return;
            }
            AnimatorSet animatorSet2 = getAnimatorSet();
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            setAnimatorSet(new AnimatorSet());
            setOnClickOffset(2.0f);
            s33 s33Var = new s33();
            s33 s33Var2 = new s33();
            float f2 = -(getIconRadius() + ((getWidth() - getShadowOffset()) - (this.y * 2.0f)));
            s33Var2.a = f2;
            if (this.f) {
                s33Var.a = f2;
                s33Var2.a = -getShadowOffset();
                f = 0.0f;
            }
            final int i = 0;
            final int i2 = 1;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getIconProgress(), f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: uv3
                public final /* synthetic */ xv3 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i3 = i;
                    xv3 xv3Var = this.b;
                    switch (i3) {
                        case 0:
                            valueAnimator.getClass();
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            animatedValue.getClass();
                            xv3Var.setIconProgress(((Float) animatedValue).floatValue());
                            break;
                        default:
                            valueAnimator.getClass();
                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                            animatedValue2.getClass();
                            xv3Var.setCurrentColor(((Integer) animatedValue2).intValue());
                            break;
                    }
                }
            });
            valueAnimatorOfFloat.setInterpolator(new iw(0));
            valueAnimatorOfFloat.setDuration(800L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new pm2(this, s33Var, s33Var2, 2));
            valueAnimatorOfFloat2.addListener(new wv3(this, i));
            valueAnimatorOfFloat2.setDuration(200L);
            int onColor = this.f ? getOnColor() : getOffColor();
            getIconClipPaint().setColor(onColor);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: uv3
                public final /* synthetic */ xv3 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i3 = i2;
                    xv3 xv3Var = this.b;
                    switch (i3) {
                        case 0:
                            valueAnimator2.getClass();
                            Object animatedValue = valueAnimator2.getAnimatedValue();
                            animatedValue.getClass();
                            xv3Var.setIconProgress(((Float) animatedValue).floatValue());
                            break;
                        default:
                            valueAnimator2.getClass();
                            Object animatedValue2 = valueAnimator2.getAnimatedValue();
                            animatedValue2.getClass();
                            xv3Var.setCurrentColor(((Integer) animatedValue2).intValue());
                            break;
                    }
                }
            });
            valueAnimator.setIntValues(getCurrentColor(), onColor);
            valueAnimator.setEvaluator(new ArgbEvaluator());
            valueAnimator.setDuration(300L);
            AnimatorSet animatorSet3 = getAnimatorSet();
            if (animatorSet3 != null) {
                animatorSet3.addListener(new wv3(this, i2));
                animatorSet3.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimator);
                animatorSet3.start();
            }
        }
    }

    @Override // defpackage.tv3
    public float getIconProgress() {
        return this.A;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float f = this.y;
        canvas.drawRoundRect(this.x, f, f, getSwitcherPaint());
        float f2 = this.z;
        int iSave = canvas.save();
        canvas.translate(f2, 0.0f);
        try {
            RectF iconRect = getIconRect();
            float f3 = this.y;
            canvas.drawRoundRect(iconRect, f3, f3, getIconPaint());
            if (getIconClipRect().width() > getIconCollapsedWidth()) {
                canvas.drawRoundRect(getIconClipRect(), getIconRadius(), getIconRadius(), getIconClipPaint());
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            size = getDefWidth();
            size2 = getDefHeight();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.y = (getHeight() - (getShadowOffset() * 2.0f)) / 2.0f;
        setOutlineProvider(new vv3(i, this.y, i2));
        setElevation(getSwitchElevation());
        float shadowOffset = getShadowOffset();
        RectF rectF = this.x;
        rectF.left = shadowOffset;
        rectF.top = getShadowOffset() / 2.0f;
        rectF.right = getWidth() - getShadowOffset();
        rectF.bottom = (getHeight() - getShadowOffset()) - (getShadowOffset() / 2.0f);
        setIconRadius(this.y * 0.6f);
        setIconClipRadius(getIconRadius() / 2.25f);
        setIconHeight(getIconRadius() * 2.0f);
        getIconRect().set((getWidth() - this.y) - getIconRadius(), ((getHeight() - getIconHeight()) / 2.0f) - (getShadowOffset() / 2.0f), getIconRadius() + (getWidth() - this.y), (getHeight() - ((getHeight() - getIconHeight()) / 2.0f)) - (getShadowOffset() / 2.0f));
        if (this.f) {
            return;
        }
        getIconRect().left = getWidth() - this.y;
        getIconRect().right = (getIconRadius() * 2.0f) + (getWidth() - this.y);
        getIconClipRect().set(getIconRect().centerX() - getIconClipRadius(), getIconRect().centerY() - getIconClipRadius(), getIconClipRadius() + getIconRect().centerX(), getIconClipRadius() + getIconRect().centerY());
        this.z = -(getIconRadius() + ((getWidth() - getShadowOffset()) - (this.y * 2.0f)));
    }

    @Override // defpackage.tv3
    public void setIconProgress(float f) {
        if (this.A == f) {
            return;
        }
        this.A = f;
        float iconRadius = ((getIconRadius() - 0.0f) * f) + 0.0f;
        getIconRect().left = ((getWidth() - this.y) - getIconRadius()) + iconRadius;
        getIconRect().right = getIconRadius() + (getWidth() - this.y) + iconRadius;
        float iconClipRadius = ((getIconClipRadius() - 0.0f) * f) + 0.0f;
        getIconClipRect().set(getIconRect().centerX() - iconClipRadius, getIconRect().centerY() - iconClipRadius, getIconRect().centerX() + iconClipRadius, getIconRect().centerY() + iconClipRadius);
        postInvalidateOnAnimation();
    }
}
