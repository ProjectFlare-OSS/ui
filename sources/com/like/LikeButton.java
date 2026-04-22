package com.like;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tombayley.volumepanel.R;
import defpackage.cf1;
import defpackage.d03;
import defpackage.j4;
import defpackage.oi1;
import defpackage.qi2;
import defpackage.wi1;
import defpackage.xw;
import defpackage.yh2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class LikeButton extends FrameLayout implements View.OnClickListener {
    public static final DecelerateInterpolator m = new DecelerateInterpolator();
    public static final AccelerateDecelerateInterpolator n = new AccelerateDecelerateInterpolator();
    public static final OvershootInterpolator o = new OvershootInterpolator(4.0f);
    public final ImageView a;
    public final DotsView b;
    public final CircleView c;
    public oi1 d;
    public qi2 e;
    public int f;
    public float g;
    public boolean h;
    public boolean i;
    public AnimatorSet j;
    public Drawable k;
    public Drawable l;

    public LikeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            return;
        }
        LayoutInflater.from(getContext()).inflate(R.layout.likeview, (ViewGroup) this, true);
        this.a = (ImageView) findViewById(R.id.icon);
        this.b = (DotsView) findViewById(R.id.dots);
        this.c = (CircleView) findViewById(R.id.circle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d03.a, i, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
        this.f = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f = 40;
        }
        String string = typedArrayObtainStyledAttributes.getString(6);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(8, -1);
        Drawable drawable = -1 != resourceId ? getContext().getDrawable(resourceId) : null;
        this.k = drawable;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(10, -1);
        Drawable drawable2 = -1 != resourceId2 ? getContext().getDrawable(resourceId2) : null;
        this.l = drawable2;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            ArrayList arrayListW = cf1.w();
            int size = arrayListW.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListW.get(i2);
                i2++;
                oi1 oi1Var = (oi1) obj;
                if (oi1Var.c.name().toLowerCase().equals(string.toLowerCase())) {
                    this.d = oi1Var;
                }
            }
            xw.l("Correct icon type not specified.");
            throw null;
        }
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        if (color != 0) {
            this.c.setStartColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (color2 != 0) {
            this.c.setEndColor(color2);
        }
        int color3 = typedArrayObtainStyledAttributes.getColor(3, 0);
        int color4 = typedArrayObtainStyledAttributes.getColor(4, 0);
        if (color3 != 0 && color4 != 0) {
            DotsView dotsView = this.b;
            dotsView.a = color3;
            dotsView.b = color4;
            dotsView.c = color3;
            dotsView.d = color4;
            dotsView.invalidate();
        }
        if (this.k == null && this.l == null) {
            oi1 oi1Var2 = this.d;
            if (oi1Var2 != null) {
                setLikeDrawableRes(oi1Var2.a);
                setUnlikeDrawableRes(this.d.b);
                this.a.setImageDrawable(this.l);
            } else {
                setIcon(wi1.a);
            }
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(7, true));
        Boolean boolValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(9, false));
        setAnimationScaleFactor(typedArrayObtainStyledAttributes.getFloat(0, 3.0f));
        setLiked(boolValueOf);
        setOnClickListener(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        int i = this.f;
        if (i != 0) {
            float f = this.g;
            int i2 = (int) (i * f);
            int i3 = (int) (i * f);
            DotsView dotsView = this.b;
            dotsView.e = i2;
            dotsView.f = i3;
            dotsView.invalidate();
            int i4 = this.f;
            CircleView circleView = this.c;
            circleView.j = i4;
            circleView.k = i4;
            circleView.invalidate();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.i) {
            boolean z = this.h;
            this.h = !z;
            Drawable drawable = !z ? this.k : this.l;
            ImageView imageView = this.a;
            imageView.setImageDrawable(drawable);
            qi2 qi2Var = this.e;
            if (qi2Var != null) {
                if (this.h) {
                    qi2Var.i(this);
                } else {
                    qi2Var.k(this);
                }
            }
            AnimatorSet animatorSet = this.j;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.h) {
                imageView.animate().cancel();
                imageView.setScaleX(0.0f);
                imageView.setScaleY(0.0f);
                CircleView circleView = this.c;
                circleView.setInnerCircleRadiusProgress(0.0f);
                circleView.setOuterCircleRadiusProgress(0.0f);
                DotsView dotsView = this.b;
                dotsView.setCurrentProgress(0.0f);
                this.j = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(circleView, CircleView.n, 0.1f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                DecelerateInterpolator decelerateInterpolator = m;
                objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(circleView, CircleView.m, 0.1f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setStartDelay(200L);
                objectAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) ImageView.SCALE_Y, 0.2f, 1.0f);
                objectAnimatorOfFloat3.setDuration(350L);
                objectAnimatorOfFloat3.setStartDelay(250L);
                OvershootInterpolator overshootInterpolator = o;
                objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) ImageView.SCALE_X, 0.2f, 1.0f);
                objectAnimatorOfFloat4.setDuration(350L);
                objectAnimatorOfFloat4.setStartDelay(250L);
                objectAnimatorOfFloat4.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(dotsView, DotsView.s, 0.0f, 1.0f);
                objectAnimatorOfFloat5.setDuration(900L);
                objectAnimatorOfFloat5.setStartDelay(50L);
                objectAnimatorOfFloat5.setInterpolator(n);
                this.j.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                this.j.addListener(new j4(9, this));
                this.j.start();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.i) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                ImageView imageView = this.a;
                ViewPropertyAnimator duration = imageView.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L);
                DecelerateInterpolator decelerateInterpolator = m;
                duration.setInterpolator(decelerateInterpolator);
                imageView.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(decelerateInterpolator);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
                    z = true;
                }
                if (isPressed() != z) {
                    setPressed(z);
                }
            } else if (action == 3) {
                setPressed(false);
            }
        } else {
            setPressed(true);
        }
        return true;
    }

    public void setAnimationScaleFactor(float f) {
        this.g = f;
        a();
    }

    public void setCircleEndColorRes(int i) {
        this.c.setEndColor(getContext().getColor(i));
    }

    public void setCircleStartColorInt(int i) {
        this.c.setStartColor(i);
    }

    public void setCircleStartColorRes(int i) {
        this.c.setStartColor(getContext().getColor(i));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.i = z;
    }

    public void setIcon(wi1 wi1Var) {
        ArrayList arrayListW = cf1.w();
        int size = arrayListW.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListW.get(i);
            i++;
            oi1 oi1Var = (oi1) obj;
            if (oi1Var.c.equals(wi1Var)) {
                this.d = oi1Var;
                setLikeDrawableRes(oi1Var.a);
                setUnlikeDrawableRes(this.d.b);
                this.a.setImageDrawable(this.l);
                return;
            }
        }
        xw.l("Correct icon type not specified.");
    }

    public void setIconSizeDp(int i) {
        setIconSizePx((int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics()));
    }

    public void setIconSizePx(int i) {
        this.f = i;
        a();
        this.l = cf1.M(getContext(), this.l, i, i);
        this.k = cf1.M(getContext(), this.k, i, i);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.k = drawable;
        if (this.f != 0) {
            Context context = getContext();
            int i = this.f;
            this.k = cf1.M(context, drawable, i, i);
        }
        if (this.h) {
            this.a.setImageDrawable(this.k);
        }
    }

    public void setLikeDrawableRes(int i) {
        this.k = getContext().getDrawable(i);
        if (this.f != 0) {
            Context context = getContext();
            Drawable drawable = this.k;
            int i2 = this.f;
            this.k = cf1.M(context, drawable, i2, i2);
        }
        if (this.h) {
            this.a.setImageDrawable(this.k);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.h = true;
            this.a.setImageDrawable(this.k);
        } else {
            this.h = false;
            this.a.setImageDrawable(this.l);
        }
    }

    public void setOnAnimationEndListener(yh2 yh2Var) {
    }

    public void setOnLikeListener(qi2 qi2Var) {
        this.e = qi2Var;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.l = drawable;
        if (this.f != 0) {
            Context context = getContext();
            int i = this.f;
            this.l = cf1.M(context, drawable, i, i);
        }
        if (this.h) {
            return;
        }
        this.a.setImageDrawable(this.l);
    }

    public void setUnlikeDrawableRes(int i) {
        this.l = getContext().getDrawable(i);
        if (this.f != 0) {
            Context context = getContext();
            Drawable drawable = this.l;
            int i2 = this.f;
            this.l = cf1.M(context, drawable, i2, i2);
        }
        if (this.h) {
            return;
        }
        this.a.setImageDrawable(this.l);
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeButton(Context context) {
        this(context, null);
    }
}
