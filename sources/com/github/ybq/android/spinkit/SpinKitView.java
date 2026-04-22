package com.github.ybq.android.spinkit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tombayley.volumepanel.R;
import defpackage.aq3;
import defpackage.f20;
import defpackage.g20;
import defpackage.gz2;
import defpackage.h30;
import defpackage.nm4;
import defpackage.wz2;
import defpackage.xw;
import defpackage.yg0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SpinKitView extends ProgressBar {
    public int a;
    public aq3 b;

    public SpinKitView(Context context, AttributeSet attributeSet, int i, int i2) {
        aq3 yg0Var;
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wz2.a, i, i2);
        int i3 = nm4.u(15)[typedArrayObtainStyledAttributes.getInt(1, 0)];
        this.a = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        switch (nm4.q(i3)) {
            case 0:
                yg0Var = new yg0(2);
                break;
            case 1:
                yg0Var = new g20(2);
                break;
            case 2:
                yg0Var = new g20(8);
                break;
            case 3:
                yg0Var = new g20(7);
                break;
            case 4:
                yg0Var = new f20(4);
                break;
            case 5:
                yg0Var = new g20(0);
                break;
            case 6:
                yg0Var = new g20(6);
                break;
            case 7:
                yg0Var = new h30(0);
                break;
            case 8:
                yg0Var = new g20(1);
                break;
            case 9:
                yg0Var = new h30(1);
                break;
            case 10:
                yg0Var = new g20(3);
                break;
            case 11:
                yg0Var = new f20(5, false);
                break;
            case 12:
                yg0Var = new g20(4);
                break;
            case 13:
                yg0Var = new gz2();
                break;
            case 14:
                yg0Var = new g20(5);
                break;
            default:
                yg0Var = null;
                break;
        }
        yg0Var.e(this.a);
        setIndeterminateDrawable(yg0Var);
        setIndeterminate(true);
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        aq3 aq3Var;
        super.onScreenStateChanged(i);
        if (i != 0 || (aq3Var = this.b) == null) {
            return;
        }
        aq3Var.stop();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.b != null && getVisibility() == 0) {
            this.b.start();
        }
    }

    public void setColor(int i) {
        this.a = i;
        aq3 aq3Var = this.b;
        if (aq3Var != null) {
            aq3Var.e(i);
        }
        invalidate();
    }

    public void setIndeterminateDrawable(aq3 aq3Var) {
        super.setIndeterminateDrawable((Drawable) aq3Var);
        this.b = aq3Var;
        if (aq3Var.c() == 0) {
            this.b.e(this.a);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.b.start();
        }
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof aq3) {
            ((aq3) drawable).stop();
        }
    }

    @Override // android.widget.ProgressBar
    public aq3 getIndeterminateDrawable() {
        return this.b;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof aq3) {
            setIndeterminateDrawable((aq3) drawable);
        } else {
            xw.l("this d must be instanceof Sprite");
        }
    }

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SpinKitViewStyle);
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.SpinKitView);
    }

    public SpinKitView(Context context) {
        this(context, null);
    }
}
