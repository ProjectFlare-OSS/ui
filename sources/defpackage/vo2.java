package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.app.ui.views.GridAutoFitLayoutManager;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vo2 extends LinearLayout {
    public boolean A;
    public final Handler B;
    public final qo2 C;
    public List D;
    public List E;
    public po2 F;
    public wk3 G;
    public View.OnTouchListener H;
    public boolean I;
    public float J;
    public boolean K;
    public boolean L;
    public yd3 M;
    public int N;
    public ValueAnimator O;
    public eo2 a;
    public b44 b;
    public rn2 c;
    public PanelShortcuts d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public sn2 j;
    public int k;
    public final float l;
    public final int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public to2 r;
    public final HashMap s;
    public long t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public tw0 z;

    public vo2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = nm4.o(context, R.bool.default_show_panel_as_expanded, s82.m(context, 0), context.getString(R.string.key_show_panel_as_expanded));
        this.g = true;
        this.h = true;
        this.i = true;
        this.j = sn2.a;
        this.l = context.getResources().getDimension(R.dimen.elevation_volume_panel);
        this.m = (int) context.getResources().getDimension(R.dimen.panel_edge_margin);
        this.s = new HashMap();
        this.t = 300L;
        this.v = true;
        this.w = nm4.o(context, R.bool.default_panel_auto_dark_mode, s82.m(context, 0), context.getString(R.string.key_panel_auto_dark_mode));
        this.B = new Handler(Looper.getMainLooper());
        this.C = new qo2(this);
        this.D = new LinkedList();
        this.E = new LinkedList();
        this.I = true;
        this.K = true;
        this.L = true;
        this.M = new be3(1);
        float f = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        if (0.0f > f || f > 1.0f) {
            return;
        }
        this.t = (long) (300.0f * f);
    }

    public final void A(ArrowAnim arrowAnim) {
        if (arrowAnim == null) {
            return;
        }
        arrowAnim.post(new ma(28, this, arrowAnim));
    }

    public void B(boolean z) {
    }

    public abstract void C();

    public void D() {
    }

    public final void E(int i, ut3 ut3Var) {
        getPanelShortcuts().y0(i, ut3Var);
        ArrayList<CustomShortcutView> allCustomShortcuts = getAllCustomShortcuts();
        if (allCustomShortcuts != null) {
            int size = allCustomShortcuts.size();
            int i2 = 0;
            while (i2 < size) {
                CustomShortcutView customShortcutView = allCustomShortcuts.get(i2);
                i2++;
                customShortcutView.d(ut3Var);
            }
        }
    }

    public void F() {
        setSliderLengthScaledOld(this.q);
        this.q = this.p;
    }

    public void G() {
    }

    public void a(boolean z) {
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        int iV = xt3.v(getStyle(), context);
        if (z) {
            Context context2 = getContext();
            context2.getClass();
            boolean z2 = (context2.getResources().getConfiguration().uiMode & 48) == 32;
            boolean z3 = this.w;
            if (z3 && z2) {
                Context context3 = getContext();
                context3.getClass();
                ut3 style = getStyle();
                style.getClass();
                int iOrdinal = style.ordinal();
                iV = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 9 ? iOrdinal != 15 ? iOrdinal != 22 ? iOrdinal != 19 ? iOrdinal != 20 ? (iOrdinal == 29 || iOrdinal == 30) ? context3.getColor(R.color.color_one_ui_3_background_dark) : context3.getColor(R.color.panel_background_dark_mode) : context3.getColor(R.color.ios_alt_horz_background_color_dark_mode) : context3.getColor(R.color.ios_overlay_background_color_dark_mode) : context3.getColor(R.color.smartisan_background_dark_mode) : context3.getColor(R.color.color_os_6_background_dark_mode) : context3.getColor(R.color.fire_background_color) : context3.getColor(R.color.miui_dark_panel_background) : context3.getColor(R.color.ios_dark_panel_background);
            } else if (z3 && !z2) {
                Context context4 = getContext();
                context4.getClass();
                ut3 style2 = getStyle();
                style2.getClass();
                int iOrdinal2 = style2.ordinal();
                iV = iOrdinal2 != 14 ? (iOrdinal2 == 29 || iOrdinal2 == 30) ? context4.getColor(R.color.color_one_ui_3_background) : xt3.d(style2, context4) : context4.getColor(R.color.panel_background);
            }
        }
        setPanelBackgroundColor(iV);
        Context context5 = getContext();
        context5.getClass();
        setAccentColorData(xt3.q(context5, getStyle(), z));
    }

    public void b() {
        ut3 ut3Var = xt3.a;
        Context context = getContext();
        context.getClass();
        Integer numD = xt3.D(getStyle(), context);
        setSliderLengthDp(numD != null ? numD.intValue() : 0);
        Context context2 = getContext();
        context2.getClass();
        Integer numE = xt3.E(getStyle(), context2);
        setWrapperThicknessDp(numE != null ? numE.intValue() : 0);
        getContext().getClass();
        getStyle().getClass();
        setCornerRadiusPx(d55.o(r0, Integer.valueOf(xt3.w(r1, r0))));
        Context context3 = getContext();
        context3.getClass();
        ut3 style = getStyle();
        style.getClass();
        String strA = xt3.A(style, context3);
        setPanelPositionSide(um1.d(strA, context3.getString(R.string.key_panel_position_left)) ? sn2.a : um1.d(strA, context3.getString(R.string.key_panel_position_right)) ? sn2.b : um1.d(strA, context3.getString(R.string.key_panel_position_top)) ? sn2.c : um1.d(strA, context3.getString(R.string.key_panel_position_bottom)) ? sn2.d : sn2.e);
        Context context4 = getContext();
        context4.getClass();
        setSpacingPx(xt3.i(getStyle(), context4));
        Context context5 = getContext();
        context5.getClass();
        this.v = xt3.C(getStyle(), context5);
    }

    public void c() {
    }

    public void d() {
        this.A = true;
        tw0 tw0Var = this.z;
        if (tw0Var != null) {
            tw0Var.b = true;
        }
        this.z = null;
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.O;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.O;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.O = null;
        this.B.removeCallbacks(this.C);
        w(false);
    }

    public void e() {
    }

    public void f(FrameLayout frameLayout, tn2 tn2Var, on2 on2Var) {
        int iF;
        tw0 tw0Var = this.z;
        if (tw0Var != null) {
            tw0Var.b = true;
        }
        this.z = new tw0(new kj2(on2Var));
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.O;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.O;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.O = null;
        ro2 ro2Var = new ro2();
        ro2Var.a = 0;
        ro2Var.b = 0;
        ro2Var.c = null;
        tn2 tn2Var2 = tn2.b;
        ro2Var.c = tn2Var == tn2Var2 ? new DecelerateInterpolator(4.0f) : new AccelerateInterpolator(2.0f);
        int iOrdinal = this.j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            int iOrdinal2 = tn2Var.ordinal();
            sn2 sn2Var = sn2.b;
            if (iOrdinal2 == 0) {
                ro2Var.a = (int) getTranslationX();
                int i = -getVisiblePanelWidth();
                ro2Var.b = i;
                if (this.j == sn2Var) {
                    ro2Var.b = -i;
                }
            } else if (iOrdinal2 == 1) {
                int i2 = -getVisiblePanelWidth();
                ro2Var.a = i2;
                if (this.j == sn2Var) {
                    ro2Var.a = -i2;
                }
                ro2Var.b = 0;
            }
            setTranslationX(ro2Var.a);
            setTranslationY(0.0f);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            if (getHeight() != 0) {
                iF = getHeight();
            } else {
                Context context = getContext();
                iF = nm4.f(context, 50, context);
            }
            int iOrdinal3 = tn2Var.ordinal();
            sn2 sn2Var2 = sn2.d;
            if (iOrdinal3 == 0) {
                ro2Var.a = 0;
                int i3 = -iF;
                ro2Var.b = i3;
                if (this.j == sn2Var2) {
                    ro2Var.b = -i3;
                }
            } else if (iOrdinal3 == 1) {
                int i4 = -iF;
                ro2Var.a = i4;
                if (this.j == sn2Var2) {
                    ro2Var.a = -i4;
                }
                ro2Var.b = 0;
            }
            setTranslationX(0.0f);
            setTranslationY(ro2Var.a);
        } else if (iOrdinal != 4) {
            ki4.a();
            return;
        }
        if (tn2Var == tn2Var2) {
            setAlpha(0.0f);
        }
        frameLayout.post(new mm0(this, ro2Var, this.z, tn2Var, 6));
    }

    public void g() {
        u();
        v();
        if (this.g) {
            LinkedList linkedList = new LinkedList();
            int shortcutSize = getShortcutSize();
            ut3 ut3Var = xt3.a;
            Context context = getContext();
            context.getClass();
            int i = xt3.i(getStyle(), context);
            Context context2 = getContext();
            context2.getClass();
            ut3 style = getStyle();
            style.getClass();
            float fO = d55.o(context2, Integer.valueOf(xt3.w(style, context2)));
            PanelShortcuts panelShortcuts = getPanelShortcuts();
            cl3 cl3Var = new cl3(linkedList, shortcutSize, i, fO, getStyle(), new s42(8, this), getItemTouchListener(), getShortcutCreatedListener(), getPanelShortcutElevation());
            panelShortcuts.getClass();
            d33 d33VarB = panelShortcuts.getRecycledViewPool().b(0);
            d33VarB.b = 0;
            ArrayList arrayList = d33VarB.a;
            while (arrayList.size() > 0) {
                arrayList.remove(arrayList.size() - 1);
            }
            panelShortcuts.getContext().getClass();
            GridAutoFitLayoutManager gridAutoFitLayoutManager = new GridAutoFitLayoutManager();
            gridAutoFitLayoutManager.U = panelShortcuts.V0;
            panelShortcuts.Q0 = gridAutoFitLayoutManager;
            fl3 fl3Var = new fl3(cl3Var);
            panelShortcuts.P0 = fl3Var;
            panelShortcuts.setAdapter(fl3Var);
            GridAutoFitLayoutManager gridAutoFitLayoutManager2 = panelShortcuts.Q0;
            if (gridAutoFitLayoutManager2 == null) {
                um1.w("gridLayoutManager");
                throw null;
            }
            panelShortcuts.setLayoutManager(gridAutoFitLayoutManager2);
            fl3 fl3Var2 = panelShortcuts.P0;
            if (fl3Var2 == null) {
                um1.w("shortcutAdapter");
                throw null;
            }
            hv3 hv3Var = new hv3(fl3Var2);
            hv3Var.g = panelShortcuts.T0;
            panelShortcuts.R0 = hv3Var;
            int i2 = (int) (cl3Var.c / 2.0f);
            fp3 fp3Var = panelShortcuts.S0;
            fp3Var.a = i2;
            fp3Var.b = i2;
            fp3Var.c = i2;
            fp3Var.d = i2;
            panelShortcuts.h(fp3Var);
            if (panelShortcuts.P0 == null) {
                um1.w("shortcutAdapter");
                throw null;
            }
            hv3 hv3Var2 = panelShortcuts.R0;
            if (hv3Var2 == null) {
                um1.w("swipeDragHelper");
                throw null;
            }
            new sn1(hv3Var2).i(panelShortcuts);
            panelShortcuts.setAnimationDuration(panelShortcuts.U0);
            v23 itemAnimator = panelShortcuts.getItemAnimator();
            itemAnimator.getClass();
            itemAnimator.f = 0L;
        }
    }

    public ArrayList<CustomShortcutView> getAllCustomShortcuts() {
        return null;
    }

    public final tw0 getAnimEndListener() {
        return this.z;
    }

    public final boolean getAnimateSliderProgressSets() {
        return this.L;
    }

    public final boolean getAutoDarkMode() {
        return this.w;
    }

    public final wk3 getCustomShortcutClickListener() {
        return this.G;
    }

    public final long getDeviceAnimationDuration() {
        return this.t;
    }

    public final Handler getExpandAnimHandler() {
        return this.B;
    }

    public final Runnable getExpandAnimRunnable() {
        return this.C;
    }

    public final View.OnTouchListener getInterceptTouchListener() {
        return this.H;
    }

    public final int getItemSpacing() {
        return this.k;
    }

    public so2 getItemTouchListener() {
        return null;
    }

    public final to2 getLayoutChangedListener() {
        return this.r;
    }

    public final boolean getOnlyShowFirstShortcutWhenCollapsed() {
        return this.K;
    }

    public final List<o44> getOriginalTypes() {
        return this.E;
    }

    public final int getPanelAccentColorCached() {
        return this.x;
    }

    public final rn2 getPanelActions() {
        return this.c;
    }

    public final int getPanelBackgroundColorCached() {
        return this.y;
    }

    public final int getPanelEdgeMargin() {
        return this.m;
    }

    public final float getPanelElevation() {
        return this.l;
    }

    public final eo2 getPanelManager() {
        return this.a;
    }

    public final st3 getPanelPosType() {
        int iOrdinal = this.j.ordinal();
        return (iOrdinal == 0 || iOrdinal == 1) ? st3.b : (iOrdinal == 2 || iOrdinal == 3) ? st3.a : st3.d;
    }

    public final sn2 getPanelPosition() {
        return this.j;
    }

    public float getPanelShortcutElevation() {
        return getContext().getResources().getDimension(R.dimen.elevation_volume_panel);
    }

    public final PanelShortcuts getPanelShortcuts() {
        PanelShortcuts panelShortcuts = this.d;
        if (panelShortcuts != null) {
            return panelShortcuts;
        }
        um1.w("panelShortcuts");
        throw null;
    }

    public final ValueAnimator getPositionAnimator() {
        return this.O;
    }

    public yd3 getScreenAnimator() {
        return this.M;
    }

    public final po2 getShortcutClickListener() {
        return this.F;
    }

    public el3 getShortcutCreatedListener() {
        return null;
    }

    public int getShortcutSize() {
        return this.o;
    }

    public final boolean getShowExpandBtn() {
        return this.i;
    }

    public final boolean getShowShortcuts() {
        return this.g;
    }

    public final boolean getShowTools() {
        return this.h;
    }

    public final boolean getSliderJumpToTouch() {
        return this.v;
    }

    public final int getSliderLengthScaled() {
        return this.q;
    }

    public int getSliderLengthScaledOld() {
        return this.N;
    }

    public final b44 getSliderListener() {
        return this.b;
    }

    public abstract ut3 getStyle();

    public final List<o44> getTypes() {
        return this.D;
    }

    public final Integer getUsableScreenHeight() {
        int iS;
        Configuration configuration = getContext().getResources().getConfiguration();
        Context context = getContext();
        context.getClass();
        int iO = d55.o(context, Integer.valueOf(configuration.screenHeightDp));
        Context context2 = getContext();
        context2.getClass();
        int iU = d55.u(context2);
        if (configuration.orientation == 1) {
            Context context3 = getContext();
            context3.getClass();
            iS = d55.s(context3);
        } else {
            iS = 0;
        }
        int iMin = Math.min((iO - iU) - iS, (int) (iO * 0.85f));
        if (iMin > 400) {
            return Integer.valueOf(iMin);
        }
        return null;
    }

    public abstract int getVisiblePanelHeight();

    public abstract int getVisiblePanelWidth();

    public int getWidthForWrapperCardedPanels() {
        int size = this.D.size();
        return (this.m * 2) + ((size + 2) * this.k * 2) + (this.o * size);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.WindowManager.LayoutParams getWindowParams() {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo2.getWindowParams():android.view.WindowManager$LayoutParams");
    }

    public final float get_cornerRadius() {
        return this.J;
    }

    public final int get_sliderLength() {
        return this.p;
    }

    public final int get_wrapperThickness() {
        return this.o;
    }

    public boolean h() {
        return this.I;
    }

    public final boolean i() {
        sn2 sn2Var = this.j;
        return sn2Var == sn2.a || sn2Var == sn2.b;
    }

    public final boolean j(int i, o44 o44Var) {
        Integer num;
        o44Var.getClass();
        HashMap map = this.s;
        if (map.containsKey(o44Var) && (num = (Integer) map.get(o44Var)) != null && num.intValue() == i) {
            return false;
        }
        map.put(o44Var, Integer.valueOf(i));
        return true;
    }

    public final void k() {
        s(this.e, false);
    }

    public void l(tn2 tn2Var) {
    }

    public void m(boolean z) {
        this.u = z;
        tw0 tw0Var = this.z;
        if (tw0Var != null) {
            tw0Var.b = true;
        }
        this.z = null;
    }

    public abstract void n(int i, int i2, o44 o44Var);

    public void o() {
        eo2 eo2Var = this.a;
        if (eo2Var != null) {
            eo2Var.e(null);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        PanelShortcuts panelShortcuts;
        super.onFinishInflate();
        if (this.d != null) {
            panelShortcuts = getPanelShortcuts();
        } else {
            View viewFindViewById = findViewById(R.id.panel_shortcuts);
            viewFindViewById.getClass();
            panelShortcuts = (PanelShortcuts) viewFindViewById;
        }
        setPanelShortcuts(panelShortcuts);
        panelShortcuts.setClipChildren(false);
        panelShortcuts.setClipToPadding(false);
        panelShortcuts.r.add(new on1(1, this));
        D();
    }

    public void p(nr1 nr1Var) {
        nr1Var.getClass();
    }

    public void q(boolean z) {
        if (this.d == null || !i()) {
            return;
        }
        getPanelShortcuts().w0(z);
    }

    public void r() {
        this.n = true;
    }

    public void s(boolean z, boolean z2) {
        t(z, z2);
    }

    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.x = v50Var.b;
    }

    public final void setAnimEndListener(tw0 tw0Var) {
        this.z = tw0Var;
    }

    public final void setAnimateSliderProgressSets(boolean z) {
        this.L = z;
    }

    public final void setAnimatingExpand(boolean z) {
        this.f = z;
    }

    public final void setAutoDarkMode(boolean z) {
        this.w = z;
    }

    public void setCornerRadiusPx(float f) {
        this.J = f;
        if (this.g) {
            getPanelShortcuts().setCornerRadius(f);
        }
    }

    public final void setCustomShortcutClickListener(wk3 wk3Var) {
        this.G = wk3Var;
    }

    public final void setDeviceAnimationDuration(long j) {
        this.t = j;
    }

    public final void setEditMode(boolean z) {
        getPanelShortcuts().setEditMode(z);
    }

    public final void setExpanded(boolean z) {
        this.e = z;
    }

    public void setFirstExpand(boolean z) {
        this.I = z;
    }

    public final void setInService(boolean z) {
        this.n = z;
    }

    public final void setInterceptTouchListener(View.OnTouchListener onTouchListener) {
        this.H = onTouchListener;
        D();
    }

    public final void setItemSpacing(int i) {
        this.k = i;
    }

    public final void setLayoutChangedListener(to2 to2Var) {
        this.r = to2Var;
    }

    public final void setOnScreen(boolean z) {
        this.u = z;
    }

    public final void setOnlyShowFirstShortcutWhenCollapsed(boolean z) {
        this.K = z;
    }

    public final void setOriginalTypes(List<o44> list) {
        m00 m00Var;
        list.getClass();
        this.E = list;
        if (!list.contains(o44.g) || (m00Var = m00.i) == null) {
            return;
        }
        m00Var.p();
    }

    public void setOtherPanelsSpacing(int i) {
        if (uo2.a[this.j.ordinal()] == 4) {
            ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
            ViewGroup.LayoutParams layoutParams2 = getPanelShortcuts().getLayoutParams();
            layoutParams2.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        } else {
            ViewGroup.LayoutParams layoutParams3 = getPanelShortcuts().getLayoutParams();
            layoutParams3.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
            ViewGroup.LayoutParams layoutParams4 = getPanelShortcuts().getLayoutParams();
            layoutParams4.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = i;
        }
        getPanelShortcuts().requestLayout();
    }

    public final void setPanelAccentColorCached(int i) {
        this.x = i;
    }

    public void setPanelActions(rn2 rn2Var) {
        rn2Var.getClass();
        this.c = rn2Var;
    }

    public void setPanelBackgroundColor(int i) {
        this.y = i;
    }

    public final void setPanelBackgroundColorCached(int i) {
        this.y = i;
    }

    public final void setPanelManager(eo2 eo2Var) {
        this.a = eo2Var;
    }

    public final void setPanelPosition(sn2 sn2Var) {
        sn2Var.getClass();
        this.j = sn2Var;
    }

    public void setPanelPositionSide(sn2 sn2Var) {
        int i;
        sn2Var.getClass();
        this.j = sn2Var;
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 0) {
            getPanelShortcuts().setReverseLayout(true);
            i = 83;
        } else if (iOrdinal == 1) {
            getPanelShortcuts().setReverseLayout(true);
            i = 85;
        } else if (iOrdinal != 2) {
            i = 8388691;
            if (iOrdinal == 3) {
                getPanelShortcuts().setReverseLayout(true);
            } else {
                if (iOrdinal != 4) {
                    ki4.a();
                    return;
                }
                getPanelShortcuts().setReverseLayout(false);
            }
        } else {
            getPanelShortcuts().setReverseLayout(false);
            i = 8388659;
        }
        ViewGroup.LayoutParams layoutParams = getPanelShortcuts().getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
        getPanelShortcuts().setPosition(sn2Var);
        B(false);
        to2 to2Var = this.r;
        if (to2Var != null) {
            ((eo2) ((gj2) to2Var).a).o();
        }
    }

    public final void setPanelShortcuts(PanelShortcuts panelShortcuts) {
        panelShortcuts.getClass();
        this.d = panelShortcuts;
    }

    public final void setPositionAnimator(ValueAnimator valueAnimator) {
        this.O = valueAnimator;
    }

    public void setScreenAnimator(yd3 yd3Var) {
        yd3Var.getClass();
        this.M = yd3Var;
    }

    public final void setShortcutClickListener(po2 po2Var) {
        this.F = po2Var;
    }

    public void setShortcuts(LinkedList<zk3> linkedList) {
        linkedList.getClass();
        getPanelShortcuts().setItems(linkedList);
    }

    public final void setShowExpandBtn(boolean z) {
        this.i = z;
    }

    public final void setShowShortcuts(boolean z) {
        this.g = z;
    }

    public final void setShowTools(boolean z) {
        this.h = z;
    }

    public final void setSliderJumpToTouch(boolean z) {
        this.v = z;
    }

    public void setSliderJumpToTouchValue(boolean z) {
        this.v = z;
    }

    public void setSliderLengthDp(int i) {
        Context context = getContext();
        this.p = nm4.f(context, i, context);
        F();
    }

    public final void setSliderLengthScaled(int i) {
        this.q = i;
    }

    public void setSliderLengthScaledOld(int i) {
        this.N = i;
    }

    public final void setSliderListener(b44 b44Var) {
        this.b = b44Var;
    }

    public void setSpacingPx(int i) {
        this.k = i;
        int i2 = (int) (i / 2.0f);
        setOtherPanelsSpacing(i2);
        if (this.d != null) {
            getPanelShortcuts().setSpacing(i2);
        }
    }

    public final void setTypes(List<o44> list) {
        boolean z;
        list.getClass();
        List list2 = this.D;
        list2.getClass();
        if (list2.size() != list.size()) {
            z = false;
        } else {
            z = true;
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    ei4.A();
                    throw null;
                }
                if (!um1.d(obj, list.get(i))) {
                    z = false;
                }
                i = i2;
            }
        }
        if (z) {
            return;
        }
        this.D = list;
        this.i = list.size() > 1;
        C();
        s(this.e, false);
    }

    public void setWrapperThicknessDp(int i) {
        Context context = getContext();
        this.o = nm4.f(context, i, context);
        if (this.d != null) {
            getPanelShortcuts().setItemSize(getShortcutSize());
        }
    }

    public final void set_sliderLength(int i) {
        this.p = i;
    }

    public final void set_wrapperThickness(int i) {
        this.o = i;
    }

    public final void t(boolean z, boolean z2) {
        rn2 rn2Var;
        if (z2) {
            this.f = true;
            Handler handler = this.B;
            qo2 qo2Var = this.C;
            handler.removeCallbacks(qo2Var);
            handler.postDelayed(qo2Var, this.t);
        } else {
            this.f = false;
        }
        if (z2 && (rn2Var = this.c) != null) {
            ((eo2) ((vm2) rn2Var).b).h();
        }
        this.e = z;
        B(z2);
        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
        if (!z && z2 && myAccessibilityService != null && this.E.size() > 0) {
            myAccessibilityService.h();
        }
        if (h()) {
            setFirstExpand(false);
            eo2 eo2Var = eo2.O;
            if (eo2Var != null) {
                eo2Var.q();
            }
            post(new ra(7));
        }
        q(!z && this.K);
    }

    public void u() {
        boolean zI = i();
        int i = this.m;
        setPadding(i, zI ? getPaddingTop() : i, i, this.n ? ((int) this.l) * 2 : getPaddingBottom());
    }

    public void v() {
    }

    public void w(boolean z) {
    }

    public void x() {
    }

    public void y() {
    }

    public final void z() {
        eo2 eo2Var = this.a;
        if (eo2Var == null || eo2Var.g().b()) {
            s(!this.e, true);
        }
    }
}
