package com.tombayley.volumepanel.service.ui.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid17;
import defpackage.bp2;
import defpackage.dp2;
import defpackage.ei4;
import defpackage.f62;
import defpackage.o44;
import defpackage.pl0;
import defpackage.ut3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelAndroid17 extends bp2 {
    public static final /* synthetic */ int e0 = 0;
    public final ut3 c0;
    public final int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelAndroid17(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.c0 = ut3.B;
        this.d0 = R.layout.volume_wrapper_android_17;
    }

    @Override // defpackage.bp2, defpackage.dp2, defpackage.vo2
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_android_17, (ViewGroup) null);
            viewInflate.getClass();
            WrapperAndroid17 wrapperAndroid17 = (WrapperAndroid17) viewInflate;
            wrapperAndroid17.setType((o44) obj);
            wrapperAndroid17.setPanelActions(getPanelActions());
            dp2.L(this, i, wrapperAndroid17);
            getWrappers().add(wrapperAndroid17);
            getSliderArea().addView(wrapperAndroid17);
            I(i, wrapperAndroid17);
            i = i2;
        }
        k();
        super.C();
        post(new f62(4, this));
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.c0;
    }

    @Override // defpackage.bp2
    public int getWrapperLayout() {
        return this.d0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid17(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid17(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelAndroid17(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
