package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelParanoid;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.dk0;
import defpackage.ii1;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pk4;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.tc4;
import defpackage.tm3;
import defpackage.um1;
import defpackage.v50;
import defpackage.yc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperParanoid extends SliderMaster implements mi1 {
    public static final /* synthetic */ int k0 = 0;
    public o44 d0;
    public rn2 e0;
    public AppCompatImageView f0;
    public AppCompatTextView g0;
    public ViewGroup h0;
    public final boolean i0;
    public int j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperParanoid(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
        this.i0 = context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // defpackage.mi1
    public final void a(int i, boolean z) {
        super.a(i, z);
        n();
    }

    public rn2 getPanelActions() {
        return this.e0;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return this;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.d0;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    public final void m(int i, int i2) {
        String strK;
        int i3 = (int) ((i / i2) * 100.0f);
        AppCompatTextView appCompatTextView = this.g0;
        if (appCompatTextView == null) {
            um1.w("valuePctTextView");
            throw null;
        }
        if (this.i0) {
            strK = pk4.k(i3, "%");
        } else {
            strK = i3 + "%";
        }
        appCompatTextView.setText(strK);
    }

    public final void n() {
        ViewGroup viewGroup = this.h0;
        if (viewGroup == null) {
            um1.w("sliderContentView");
            throw null;
        }
        float y = viewGroup.getY();
        float height = getHeight() - ((getProgress() / 100.0f) * getHeight());
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView == null) {
            um1.w("toggleBtn");
            throw null;
        }
        float y2 = appCompatImageView.getY() + y;
        if (this.f0 == null) {
            um1.w("toggleBtn");
            throw null;
        }
        float height2 = y2 + (r5.getHeight() / 2);
        AppCompatTextView appCompatTextView = this.g0;
        if (appCompatTextView == null) {
            um1.w("valuePctTextView");
            throw null;
        }
        float y3 = appCompatTextView.getY() + y;
        if (this.g0 == null) {
            um1.w("valuePctTextView");
            throw null;
        }
        float height3 = y3 + (r0.getHeight() / 2);
        int i = this.j0;
        int i2 = PanelParanoid.c0;
        int iZ = dk0.z(i);
        int i3 = height < height2 ? iZ : i;
        if (height < height3) {
            i = iZ;
        }
        AppCompatImageView appCompatImageView2 = this.f0;
        if (appCompatImageView2 == null) {
            um1.w("toggleBtn");
            throw null;
        }
        appCompatImageView2.setImageTintList(ColorStateList.valueOf(i3));
        AppCompatTextView appCompatTextView2 = this.g0;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextColor(i);
        } else {
            um1.w("valuePctTextView");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        f();
        setProgressChangedListener(new tc4(5, this));
        View viewFindViewById = findViewById(R.id.toggle_mute_btn);
        viewFindViewById.getClass();
        this.f0 = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.value_pct_text);
        viewFindViewById2.getClass();
        this.g0 = (AppCompatTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.slider_content);
        viewFindViewById3.getClass();
        this.h0 = (ViewGroup) viewFindViewById3;
        post(new yc4(9, this));
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.j0 = v50Var.b;
        super.setAccentColorData(v50Var);
        n();
    }

    public final void setExternalSliderListener(om3 om3Var) {
        om3Var.getClass();
        setSliderListener(om3Var);
    }

    public void setPanelActions(rn2 rn2Var) {
        this.e0 = rn2Var;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        setProgressBackgroundColor(i);
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.d0 = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperParanoid(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperParanoid(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperParanoid(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
