package ads_mobile_sdk;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import defpackage.bs3;
import defpackage.ei4;
import defpackage.id2;
import defpackage.is3;
import defpackage.n52;
import defpackage.oe3;
import defpackage.s82;
import defpackage.tu4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn1 {
    public final Context a;
    public final cm0 b;
    public final tu4 c;

    public sn1(Context context, cm0 cm0Var, tu4 tu4Var) {
        context.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        this.a = context;
        this.b = cm0Var;
        this.c = tu4Var;
    }

    public final defpackage.fq1 a(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        ViewGroup.LayoutParams layoutParams;
        char c = 0;
        map.getClass();
        scaleType.getClass();
        if (frameLayout == null) {
            return new defpackage.fq1();
        }
        defpackage.fq1 fq1Var = new defpackage.fq1();
        int i = 2;
        int[] iArr = new int[2];
        frameLayout.getLocationOnScreen(iArr);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) ((WeakReference) entry.getValue()).get();
            if (view != null) {
                int[] iArr2 = new int[i];
                view.getLocationOnScreen(iArr2);
                defpackage.fq1 fq1Var2 = new defpackage.fq1();
                defpackage.fq1 fq1Var3 = new defpackage.fq1();
                fq1Var3.u(Integer.valueOf(defpackage.qg0.i(this.a, view.getMeasuredWidth())), "width");
                fq1Var3.u(Integer.valueOf(defpackage.qg0.i(this.a, view.getMeasuredHeight())), "height");
                fq1Var3.u(Integer.valueOf(defpackage.qg0.i(this.a, iArr2[c] - iArr[c])), "x");
                char c2 = c;
                fq1Var3.u(Integer.valueOf(defpackage.qg0.i(this.a, iArr2[1] - iArr[1])), "y");
                fq1Var3.w("relative_to", "ad_view");
                Iterator it2 = it;
                fq1Var2.t("frame", fq1Var3);
                defpackage.fq1 fq1Var4 = new defpackage.fq1();
                Rect rect = new Rect();
                if (view.getLocalVisibleRect(rect)) {
                    fq1Var4 = a(this.a, rect);
                } else {
                    fq1Var4.u(0, "width");
                    fq1Var4.u(0, "height");
                    fq1Var4.u(Integer.valueOf(defpackage.qg0.i(this.a, iArr2[c2] - iArr[c2])), "x");
                    fq1Var4.u(Integer.valueOf(defpackage.qg0.i(this.a, iArr2[1] - iArr[1])), "y");
                    fq1Var4.w("relative_to", "ad_view");
                }
                fq1Var2.t("visible_bounds", fq1Var4);
                if (defpackage.um1.d(str, "3010")) {
                    fq1Var2.w("mediaview_graphics_matrix", view.getMatrix().toShortString());
                    if (this.b.R() && (layoutParams = view.getLayoutParams()) != null) {
                        fq1Var2.u(Integer.valueOf(a(layoutParams.width).ordinal()), "view_width_layout_type");
                        fq1Var2.u(Integer.valueOf(a(layoutParams.height).ordinal()), "view_height_layout_type");
                    }
                    cm0 cm0Var = this.b;
                    cm0Var.getClass();
                    if (((Boolean) cm0Var.a("gads:nas_collect_view_path:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Integer.valueOf(view.getId()));
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            arrayList.add(Integer.valueOf(((View) parent).getId()));
                        }
                        fq1Var2.w("view_path", defpackage.l50.T(arrayList, "/", null, null, 0, null, 62));
                    }
                    fq1Var2.u(Integer.valueOf(scaleType.ordinal()), "mediaview_scale_type");
                }
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    fq1Var2.u(Integer.valueOf(textView.getCurrentTextColor()), "text_color");
                    fq1Var2.u(Float.valueOf(textView.getTextSize()), "font_size");
                    fq1Var2.w("text", textView.getText().toString());
                }
                fq1Var2.v("is_clickable", Boolean.valueOf(view.isClickable()));
                if (this.b.Q()) {
                    fq1Var2.u(Float.valueOf(view.getAlpha()), "alpha");
                }
                fq1Var.t(str, fq1Var2);
                it = it2;
                c = c2;
                i = 2;
            }
        }
        return fq1Var;
    }

    public final defpackage.fq1 b(FrameLayout frameLayout) {
        qn1 qn1Var;
        if (frameLayout == null) {
            return new defpackage.fq1();
        }
        ViewParent parent = frameLayout.getParent();
        loop0: while (true) {
            if (parent == null) {
                qn1Var = qn1.SCROLL_VIEW_TYPE_NONE;
                break;
            }
            if (parent instanceof ScrollView) {
                qn1Var = qn1.SCROLL_VIEW_TYPE_SCROLL_VIEW;
                break;
            }
            if (parent instanceof AbsListView) {
                qn1Var = qn1.SCROLL_VIEW_TYPE_ABS_LIST_VIEW;
                break;
            }
            if (parent instanceof HorizontalScrollView) {
                qn1Var = qn1.SCROLL_VIEW_TYPE_HORIZONTAL_SCROLL_VIEW;
                break;
            }
            if (parent instanceof oe3) {
                qn1Var = qn1.SCROLL_VIEW_TYPE_SCROLLING_VIEW;
                break;
            }
            cm0 cm0Var = this.b;
            cm0Var.getClass();
            if (((Boolean) cm0Var.a("gads:native:enable_scroll_view_type_by_keyword", Boolean.FALSE, vl.b)).booleanValue()) {
                cm0 cm0Var2 = this.b;
                cm0Var2.getClass();
                for (String str : (List) cm0Var2.a("gads:native:scrollable_container_keywords", ei4.s("recycler", "viewflipper"), vl.g)) {
                    String lowerCase = parent.getClass().getName().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (bs3.N(lowerCase, str, false)) {
                        qn1Var = qn1.SCROLL_VIEW_TYPE_BY_KEYWORD;
                        break loop0;
                    }
                }
            }
            parent = parent.getParent();
        }
        defpackage.fq1 fq1Var = new defpackage.fq1();
        cm0 cm0Var3 = this.b;
        cm0Var3.getClass();
        Boolean bool = Boolean.TRUE;
        fl flVar = vl.b;
        if (((Boolean) cm0Var3.a("gads:native:enable_contained_in_scroll_view_signal", bool, flVar)).booleanValue()) {
            fq1Var.v("contained_in_scroll_view", Boolean.valueOf(qn1Var != qn1.SCROLL_VIEW_TYPE_NONE));
        }
        cm0 cm0Var4 = this.b;
        cm0Var4.getClass();
        if (((Boolean) cm0Var4.a("gads:native:enable_scroll_view_type_signal", bool, flVar)).booleanValue()) {
            fq1Var.u(Integer.valueOf(qn1Var.a), "scroll_view_type");
        }
        return fq1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.fq1 c(android.widget.FrameLayout r18) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sn1.c(android.widget.FrameLayout):fq1");
    }

    public final id2 b(String str) {
        id2 id2Var = id2.a;
        if (str == null) {
            return id2Var;
        }
        Integer numL = is3.L(str);
        if (numL == null) {
            ((w23) this.c).a("Failed to parse media aspect ratio.", new NumberFormatException(s82.q("Media aspect ratio (", str, ") is not a number.")));
            return id2Var;
        }
        int iIntValue = numL.intValue();
        if (iIntValue == 1) {
            return id2.b;
        }
        if (iIntValue == 2) {
            return id2.c;
        }
        if (iIntValue != 3) {
            return iIntValue != 4 ? id2Var : id2.e;
        }
        return id2.d;
    }

    public static rn1 a(int i) {
        if (i == -2) {
            return rn1.WRAP_CONTENT;
        }
        if (i != -1) {
            return rn1.STATIC_SIZE;
        }
        return rn1.MATCH_PARENT;
    }

    public final defpackage.fq1 a(String str, Point point, Point point2) {
        point.getClass();
        point2.getClass();
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.u(Integer.valueOf(defpackage.qg0.i(this.a, point2.x)), "x");
        fq1Var.u(Integer.valueOf(defpackage.qg0.i(this.a, point2.y)), "y");
        fq1Var.u(Integer.valueOf(defpackage.qg0.i(this.a, point.x)), "start_x");
        fq1Var.u(Integer.valueOf(defpackage.qg0.i(this.a, point.y)), "start_y");
        defpackage.fq1 fq1Var2 = new defpackage.fq1();
        fq1Var2.t("click_point", fq1Var);
        fq1Var2.w("asset_id", str);
        return fq1Var2;
    }

    public final defpackage.fq1 a(FrameLayout frameLayout) {
        Window window;
        if (frameLayout != null) {
            defpackage.fq1 fq1Var = new defpackage.fq1();
            View rootView = frameLayout.getRootView();
            Context context = rootView != null ? rootView.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            WindowManager.LayoutParams attributes = (activity == null || (window = activity.getWindow()) == null) ? null : window.getAttributes();
            fq1Var.v("can_show_on_lock_screen", Boolean.valueOf((attributes == null || (attributes.flags & 524288) == 0) ? false : true));
            KeyguardManager keyguardManager = (KeyguardManager) this.a.getSystemService(KeyguardManager.class);
            fq1Var.v("is_keyguard_locked", keyguardManager != null ? Boolean.valueOf(keyguardManager.isKeyguardLocked()) : null);
            return fq1Var;
        }
        return new defpackage.fq1();
    }

    public final defpackage.a6 a(String str) {
        defpackage.a6 a6Var = defpackage.a6.TOP_RIGHT;
        if (str == null) {
            return a6Var;
        }
        Integer numL = is3.L(str);
        if (numL == null) {
            ((w23) this.c).a("Failed to parse ad choices position.", new NumberFormatException(s82.q("Ad choices position (", str, ") is not a number.")));
            return a6Var;
        }
        int iIntValue = numL.intValue();
        if (iIntValue == 0) {
            return defpackage.a6.TOP_LEFT;
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? a6Var : defpackage.a6.BOTTOM_LEFT;
        }
        return defpackage.a6.BOTTOM_RIGHT;
    }

    public final defpackage.fq1 a() {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        Context context = this.a;
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        float f = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        fq1Var.u(Integer.valueOf(n52.A(f / displayMetrics2.density)), "width");
        Context context2 = this.a;
        context2.getClass();
        DisplayMetrics displayMetrics3 = context2.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        float f2 = displayMetrics3.heightPixels;
        DisplayMetrics displayMetrics4 = context2.getResources().getDisplayMetrics();
        displayMetrics4.getClass();
        fq1Var.u(Integer.valueOf(n52.A(f2 / displayMetrics4.density)), "height");
        return fq1Var;
    }

    public static defpackage.fq1 a(Context context, Rect rect) {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        int i = rect.right - rect.left;
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        fq1Var.u(Integer.valueOf(n52.A(i / displayMetrics.density)), "width");
        float f = rect.bottom - rect.top;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        fq1Var.u(Integer.valueOf(n52.A(f / displayMetrics2.density)), "height");
        float f2 = rect.left;
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        fq1Var.u(Integer.valueOf(n52.A(f2 / displayMetrics3.density)), "x");
        float f3 = rect.top;
        DisplayMetrics displayMetrics4 = context.getResources().getDisplayMetrics();
        displayMetrics4.getClass();
        fq1Var.u(Integer.valueOf(n52.A(f3 / displayMetrics4.density)), "y");
        fq1Var.w("relative_to", "self");
        return fq1Var;
    }
}
