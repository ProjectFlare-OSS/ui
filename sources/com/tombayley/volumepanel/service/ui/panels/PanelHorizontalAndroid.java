package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalAndroid;
import defpackage.bk1;
import defpackage.ei4;
import defpackage.o44;
import defpackage.pl0;
import defpackage.t83;
import defpackage.ut3;
import defpackage.vv;
import defpackage.zm2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelHorizontalAndroid extends zm2 {
    public static final /* synthetic */ int b0 = 0;
    public final ut3 a0;

    public /* synthetic */ PanelHorizontalAndroid(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void C() {
        getSliderArea().removeAllViews();
        getWrappers().clear();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = 0;
        for (Object obj : getTypes()) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            o44 o44Var = (o44) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_horizontal_android, (ViewGroup) null);
            viewInflate.getClass();
            WrapperHorizontalAndroid wrapperHorizontalAndroid = (WrapperHorizontalAndroid) viewInflate;
            wrapperHorizontalAndroid.setType(o44Var);
            wrapperHorizontalAndroid.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                ArrowAnim expandBtn = getExpandBtn();
                expandBtn.getClass();
                expandBtn.setVisibility(0);
                ArrowAnim expandBtn2 = getExpandBtn();
                expandBtn2.getClass();
                expandBtn2.setOnClickListener(new vv(12, this));
            }
            getWrappers().add(wrapperHorizontalAndroid);
            wrapperHorizontalAndroid.setSliderListener(new bk1(this, o44Var, wrapperHorizontalAndroid, 20));
            getSliderArea().addView(wrapperHorizontalAndroid);
            i = i2;
        }
        R();
        B(false);
        k();
        super.C();
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutTransition layoutTransition = getLayoutTransition();
        layoutTransition.getClass();
        t83.C(layoutTransition);
        LayoutTransition layoutTransition2 = getPanelCard().getLayoutTransition();
        layoutTransition2.getClass();
        t83.C(layoutTransition2);
        ViewGroup panelCardContent = getPanelCardContent();
        panelCardContent.getClass();
        LayoutTransition layoutTransition3 = panelCardContent.getLayoutTransition();
        layoutTransition3.getClass();
        t83.C(layoutTransition3);
        LayoutTransition layoutTransition4 = getSliderArea().getLayoutTransition();
        layoutTransition4.getClass();
        t83.C(layoutTransition4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalAndroid(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalAndroid(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalAndroid(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
