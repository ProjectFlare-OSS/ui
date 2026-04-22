package com.google.android.gms.common;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import defpackage.dk0;
import defpackage.e53;
import defpackage.n95;
import defpackage.pk4;
import defpackage.rz4;
import defpackage.wa1;
import defpackage.xw;
import defpackage.yz2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public int a;
    public int b;
    public View c;
    public View.OnClickListener d;

    public SignInButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, yz2.a, 0, 0);
        try {
            this.a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.b = typedArrayObtainStyledAttributes.getInt(1, 2);
            typedArrayObtainStyledAttributes.recycle();
            a(this.a, this.b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a(int i, int i2) {
        this.a = i;
        this.b = i2;
        Context context = getContext();
        View view = this.c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.c = wa1.v(context, this.a, this.b);
        } catch (e53 unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i3 = this.a;
            int i4 = this.b;
            rz4 rz4Var = new rz4(context, null, R.attr.buttonStyle);
            Resources resources = context.getResources();
            rz4Var.setTypeface(Typeface.DEFAULT_BOLD);
            rz4Var.setTextSize(14.0f);
            int i5 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
            rz4Var.setMinHeight(i5);
            rz4Var.setMinWidth(i5);
            int iA = rz4.a(i4, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_icon_dark, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_icon_light, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_icon_light);
            int iA2 = rz4.a(i4, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_text_dark, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_text_light, com.tombayley.volumepanel.R.drawable.common_google_signin_btn_text_light);
            if (i3 == 0 || i3 == 1) {
                iA = iA2;
            } else if (i3 != 2) {
                xw.p(pk4.k(i3, "Unknown button size: "));
                return;
            }
            Drawable drawable = resources.getDrawable(iA);
            drawable.setTintList(resources.getColorStateList(com.tombayley.volumepanel.R.color.common_google_signin_btn_tint));
            drawable.setTintMode(PorterDuff.Mode.SRC_ATOP);
            rz4Var.setBackgroundDrawable(drawable);
            ColorStateList colorStateList = resources.getColorStateList(rz4.a(i4, com.tombayley.volumepanel.R.color.common_google_signin_btn_text_dark, com.tombayley.volumepanel.R.color.common_google_signin_btn_text_light, com.tombayley.volumepanel.R.color.common_google_signin_btn_text_light));
            n95.j(colorStateList);
            rz4Var.setTextColor(colorStateList);
            if (i3 == 0) {
                rz4Var.setText(resources.getString(com.tombayley.volumepanel.R.string.common_signin_button_text));
            } else if (i3 == 1) {
                rz4Var.setText(resources.getString(com.tombayley.volumepanel.R.string.common_signin_button_text_long));
            } else {
                if (i3 != 2) {
                    xw.p(pk4.k(i3, "Unknown button size: "));
                    return;
                }
                rz4Var.setText((CharSequence) null);
            }
            rz4Var.setTransformationMethod(null);
            if (dk0.E(rz4Var.getContext())) {
                rz4Var.setGravity(19);
            }
            this.c = rz4Var;
        }
        addView(this.c);
        this.c.setEnabled(isEnabled());
        this.c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.d;
        if (onClickListener == null || view != this.c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i) {
        a(this.a, i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.c.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        View view = this.c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.a, this.b);
    }

    public void setSize(int i) {
        a(i, this.b);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignInButton(Context context) {
        this(context, null);
    }
}
