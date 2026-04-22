package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.sliders.StyleHorizontalEmoji;
import defpackage.ea4;
import defpackage.ii1;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.rn2;
import defpackage.um1;
import defpackage.v50;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperHorizontalEmoji extends LinearLayout implements mi1 {
    public static final /* synthetic */ int e = 0;
    public o44 a;
    public rn2 b;
    public StyleHorizontalEmoji c;
    public AppCompatImageView d;

    public /* synthetic */ WrapperHorizontalEmoji(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public rn2 getPanelActions() {
        return this.b;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        StyleHorizontalEmoji styleHorizontalEmoji = this.c;
        if (styleHorizontalEmoji != null) {
            return styleHorizontalEmoji;
        }
        um1.w("slider");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.a;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        viewFindViewById.getClass();
        this.c = (StyleHorizontalEmoji) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById2;
        this.d = appCompatImageView;
        appCompatImageView.setOnClickListener(new ea4(6, this));
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        getSlider().setAccentColorData(v50Var);
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(v50Var.b));
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
    }

    public void setPanelActions(rn2 rn2Var) {
        this.b = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        StyleHorizontalEmoji styleHorizontalEmoji = this.c;
        if (styleHorizontalEmoji != null) {
            styleHorizontalEmoji.setBackgroundColor(i);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        StyleHorizontalEmoji styleHorizontalEmoji = this.c;
        if (styleHorizontalEmoji == null) {
            um1.w("slider");
            throw null;
        }
        styleHorizontalEmoji.getLayoutParams().height = i;
        StyleHorizontalEmoji styleHorizontalEmoji2 = this.c;
        if (styleHorizontalEmoji2 != null) {
            styleHorizontalEmoji2.requestLayout();
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        StyleHorizontalEmoji styleHorizontalEmoji = this.c;
        if (styleHorizontalEmoji != null) {
            styleHorizontalEmoji.setSliderListener(om3Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.a = o44Var;
        StyleHorizontalEmoji styleHorizontalEmoji = this.c;
        if (styleHorizontalEmoji != null) {
            styleHorizontalEmoji.setType(o44Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalEmoji(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalEmoji(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalEmoji(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
