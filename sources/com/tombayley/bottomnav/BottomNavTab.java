package com.tombayley.bottomnav;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import defpackage.ev;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class BottomNavTab extends LinearLayout {
    public AppCompatImageView a;
    public AppCompatTextView b;
    public int c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavTab(Context context) {
        super(context);
        context.getClass();
    }

    public static void a(BottomNavTab bottomNavTab, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        bottomNavTab.setTextColorNow(((Integer) animatedValue).intValue());
    }

    public static void b(BottomNavTab bottomNavTab, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        bottomNavTab.setIconColorNow(((Integer) animatedValue).intValue());
    }

    public static void c(BottomNavTab bottomNavTab, int i) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(bottomNavTab.c), Integer.valueOf(i));
        valueAnimatorOfObject.setDuration(300L);
        valueAnimatorOfObject.addUpdateListener(new ev(bottomNavTab, 0));
        valueAnimatorOfObject.start();
    }

    public static void d(BottomNavTab bottomNavTab, int i) {
        AppCompatTextView appCompatTextView = bottomNavTab.b;
        if (appCompatTextView == null) {
            um1.w("title");
            throw null;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(appCompatTextView.getCurrentTextColor()), Integer.valueOf(i));
        valueAnimatorOfObject.setDuration(300L);
        valueAnimatorOfObject.addUpdateListener(new ev(bottomNavTab, 1));
        valueAnimatorOfObject.start();
    }

    private final void setIconColorNow(int i) {
        this.c = i;
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView == null) {
            um1.w("icon");
            throw null;
        }
        Drawable drawable = appCompatImageView.getDrawable();
        if (drawable != null) {
            drawable.setTint(i);
        }
    }

    private final void setTextColorNow(int i) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(i);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final int getIconColorActive() {
        return this.d;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.icon);
        viewFindViewById.getClass();
        this.a = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        viewFindViewById2.getClass();
        this.b = (AppCompatTextView) viewFindViewById2;
    }

    public final void setBold(boolean z) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTypeface(null, z ? 1 : 0);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final void setIcon(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        } else {
            um1.w("icon");
            throw null;
        }
    }

    public final void setIconColorActive(int i) {
        this.d = i;
    }

    public final void setIconSize(int i) {
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView == null) {
            um1.w("icon");
            throw null;
        }
        appCompatImageView.getLayoutParams().width = i;
        AppCompatImageView appCompatImageView2 = this.a;
        if (appCompatImageView2 != null) {
            appCompatImageView2.getLayoutParams().height = i;
        } else {
            um1.w("icon");
            throw null;
        }
    }

    public final void setTextLines(int i) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setLines(i);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final void setTextSize(float f) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(0, f);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final void setTitle(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setText(charSequence);
        } else {
            um1.w("title");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavTab(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    public final void setIcon(int i) {
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("icon");
            throw null;
        }
    }
}
