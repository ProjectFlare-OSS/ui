package com.tombayley.volumepanel.service.ui.panels;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalWindowsPhone;
import defpackage.bk1;
import defpackage.bn2;
import defpackage.ei4;
import defpackage.l92;
import defpackage.mi1;
import defpackage.nm2;
import defpackage.o44;
import defpackage.pl0;
import defpackage.qg0;
import defpackage.ra;
import defpackage.t83;
import defpackage.um1;
import defpackage.ut3;
import defpackage.v50;
import defpackage.zm2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelHorizontalWindowsPhone extends zm2 {
    public static final /* synthetic */ int m0 = 0;
    public final ut3 a0;
    public AppCompatImageView b0;
    public TextView c0;
    public AppCompatImageView d0;
    public TextView e0;
    public ViewGroup f0;
    public ViewGroup g0;
    public int h0;
    public int i0;
    public final l92 j0;
    public boolean k0;
    public final nm2 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalWindowsPhone(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.q;
        this.j0 = l92.d;
        this.k0 = true;
        this.l0 = new nm2(2, this);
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
            View viewInflate = layoutInflaterFrom.inflate(R.layout.volume_wrapper_horizontal_windows_phone, (ViewGroup) null);
            viewInflate.getClass();
            WrapperHorizontalWindowsPhone wrapperHorizontalWindowsPhone = (WrapperHorizontalWindowsPhone) viewInflate;
            wrapperHorizontalWindowsPhone.setType(o44Var);
            wrapperHorizontalWindowsPhone.setPanelActions(getPanelActions());
            if (i == 0 && getShowTools() && getShowExpandBtn()) {
                ArrowAnim expandBtn = getExpandBtn();
                expandBtn.getClass();
                expandBtn.setVisibility(0);
                ArrowAnim expandBtn2 = getExpandBtn();
                expandBtn2.getClass();
                expandBtn2.setOnClickListener(new bn2(this, 0));
            }
            getWrappers().add(wrapperHorizontalWindowsPhone);
            wrapperHorizontalWindowsPhone.setSliderListener(new bk1(this, o44Var, wrapperHorizontalWindowsPhone, 25));
            if (!this.n) {
                wrapperHorizontalWindowsPhone.o(5, 10);
            }
            getSliderArea().addView(wrapperHorizontalWindowsPhone);
            i = i2;
        }
        R();
        B(false);
        k();
        super.C();
    }

    @Override // defpackage.zm2
    public final void P() {
    }

    public final void S() {
        l92 l92Var = this.j0;
        Integer numValueOf = l92Var != null ? Integer.valueOf(((AudioManager) l92Var.c).getRingerMode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            int iZ = qg0.z(this.i0);
            AppCompatImageView appCompatImageView = this.b0;
            if (appCompatImageView == null) {
                um1.w("soundModeImageView");
                throw null;
            }
            appCompatImageView.setImageTintList(ColorStateList.valueOf(iZ));
            TextView textView = this.c0;
            if (textView == null) {
                um1.w("soundModeTextView");
                throw null;
            }
            textView.setTextColor(iZ);
            AppCompatImageView appCompatImageView2 = this.b0;
            if (appCompatImageView2 == null) {
                um1.w("soundModeImageView");
                throw null;
            }
            appCompatImageView2.setImageResource(R.drawable.windows_phone_volume_ring_silent_speaker);
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.setText(getContext().getString(R.string.windows_phone_silent_mode_on));
                return;
            } else {
                um1.w("soundModeTextView");
                throw null;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            AppCompatImageView appCompatImageView3 = this.b0;
            if (appCompatImageView3 == null) {
                um1.w("soundModeImageView");
                throw null;
            }
            appCompatImageView3.setImageTintList(ColorStateList.valueOf(this.h0));
            TextView textView3 = this.c0;
            if (textView3 == null) {
                um1.w("soundModeTextView");
                throw null;
            }
            textView3.setTextColor(this.h0);
            AppCompatImageView appCompatImageView4 = this.b0;
            if (appCompatImageView4 == null) {
                um1.w("soundModeImageView");
                throw null;
            }
            appCompatImageView4.setImageResource(R.drawable.windows_phone_volume_ring_vibrate);
            TextView textView4 = this.c0;
            if (textView4 != null) {
                textView4.setText(getContext().getString(R.string.windows_phone_vibrate_mode_on));
                return;
            } else {
                um1.w("soundModeTextView");
                throw null;
            }
        }
        AppCompatImageView appCompatImageView5 = this.b0;
        if (appCompatImageView5 == null) {
            um1.w("soundModeImageView");
            throw null;
        }
        appCompatImageView5.setImageTintList(ColorStateList.valueOf(this.h0));
        TextView textView5 = this.c0;
        if (textView5 == null) {
            um1.w("soundModeTextView");
            throw null;
        }
        textView5.setTextColor(this.h0);
        AppCompatImageView appCompatImageView6 = this.b0;
        if (appCompatImageView6 == null) {
            um1.w("soundModeImageView");
            throw null;
        }
        appCompatImageView6.setImageResource(R.drawable.windows_phone_volume_ring);
        TextView textView6 = this.c0;
        if (textView6 != null) {
            textView6.setText(getContext().getString(R.string.windows_phone_ring_mode_on));
        } else {
            um1.w("soundModeTextView");
            throw null;
        }
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        l92 l92Var = this.j0;
        if (l92Var != null) {
            nm2 nm2Var = this.l0;
            nm2Var.getClass();
            ((CopyOnWriteArrayList) l92Var.b).remove(nm2Var);
        }
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.vo2
    public final boolean h() {
        return this.k0;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public final void n(int i, int i2, o44 o44Var) {
        o44Var.getClass();
        super.n(i, i2, o44Var);
        Iterator<mi1> it = getWrappers().iterator();
        it.getClass();
        while (it.hasNext()) {
            mi1 next = it.next();
            next.getClass();
            mi1 mi1Var = next;
            if (mi1Var.getType() == o44Var) {
                ((WrapperHorizontalWindowsPhone) mi1Var).o(i, i2);
                return;
            }
        }
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.sound_mode);
        viewFindViewById.getClass();
        this.f0 = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sound_mode_text);
        viewFindViewById2.getClass();
        this.c0 = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sound_mode_image);
        viewFindViewById3.getClass();
        this.b0 = (AppCompatImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.sound_settings);
        viewFindViewById4.getClass();
        this.g0 = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.sound_settings_image);
        viewFindViewById5.getClass();
        this.d0 = (AppCompatImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.sound_settings_text);
        viewFindViewById6.getClass();
        this.e0 = (TextView) viewFindViewById6;
        ViewGroup viewGroup = this.f0;
        if (viewGroup == null) {
            um1.w("soundModeView");
            throw null;
        }
        viewGroup.setOnClickListener(new bn2(this, 1));
        ViewGroup viewGroup2 = this.g0;
        if (viewGroup2 == null) {
            um1.w("soundSettingsView");
            throw null;
        }
        viewGroup2.setOnClickListener(new bn2(this, 2));
        l92 l92Var = this.j0;
        if (l92Var != null) {
            l92Var.h(this.l0, true);
        }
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

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public final void s(boolean z, boolean z2) {
        super.s(z, z2);
        if (z && this.k0) {
            setFirstExpand(false);
            post(new ra(6));
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        this.h0 = v50Var.b;
        S();
    }

    @Override // defpackage.vo2
    public void setFirstExpand(boolean z) {
        this.k0 = z;
    }

    @Override // defpackage.zm2, defpackage.dp2, defpackage.vo2
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        this.i0 = i;
        int iZ = qg0.z(i);
        AppCompatImageView appCompatImageView = this.d0;
        if (appCompatImageView == null) {
            um1.w("soundSettingsImageView");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iZ));
        TextView textView = this.e0;
        if (textView == null) {
            um1.w("soundSettingsTextView");
            throw null;
        }
        textView.setTextColor(iZ);
        S();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalWindowsPhone(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelHorizontalWindowsPhone(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelHorizontalWindowsPhone(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
