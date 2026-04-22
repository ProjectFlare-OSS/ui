package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.tombayley.volumepanel.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zd4 extends ce4 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final bz0 f = new bz0(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(de4 de4Var, View view) {
        x40 x40VarJ = j(view);
        if (x40VarJ != null) {
            x40VarJ.d(de4Var);
            if (x40VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(de4Var, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, de4 de4Var, ue4 ue4Var, boolean z) {
        x40 x40VarJ = j(view);
        if (x40VarJ != null) {
            x40VarJ.b = ue4Var;
            if (!z) {
                x40VarJ.e(de4Var);
                z = x40VarJ.a == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), de4Var, ue4Var, z);
            }
        }
    }

    public static void h(View view, ue4 ue4Var, List list) {
        x40 x40VarJ = j(view);
        if (x40VarJ != null) {
            ue4Var = x40VarJ.f(ue4Var, list);
            if (x40VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), ue4Var, list);
            }
        }
    }

    public static void i(View view, de4 de4Var, ps3 ps3Var) {
        x40 x40VarJ = j(view);
        if (x40VarJ != null) {
            x40VarJ.g(de4Var, ps3Var);
            if (x40VarJ.a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), de4Var, ps3Var);
            }
        }
    }

    public static x40 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof yd4) {
            return ((yd4) tag).a;
        }
        return null;
    }
}
