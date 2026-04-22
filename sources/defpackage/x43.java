package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.views.FavoriteButton;
import com.tombayley.volumepanel.app.ui.stylecreator.views.PremiumTypeBadge;
import com.tombayley.volumepanel.app.ui.views.LinearNoTouchChild;
import java.util.Iterator;
import java.util.Set;
import soup.neumorphism.NeumorphCardView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x43 {
    public Object a;
    public Object b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public x43() {
        wc2 wc2Var = new wc2(new z43[16]);
        this.c = wc2Var;
        int i = gd3.a;
        this.g = new mc2();
        this.d = wc2Var;
        this.e = new wc2(new Object[16]);
        this.f = new wc2(new o81[16]);
    }

    public static x43 a(View view) {
        int i = R.id.apply_filters_btn;
        MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.apply_filters_btn);
        if (materialButton != null) {
            i = R.id.chip_group_style_settings;
            ChipGroup chipGroup = (ChipGroup) jg0.l(view, R.id.chip_group_style_settings);
            if (chipGroup != null) {
                i = R.id.filter_all_styles;
                if (((Chip) jg0.l(view, R.id.filter_all_styles)) != null) {
                    i = R.id.filter_fire;
                    Chip chip = (Chip) jg0.l(view, R.id.filter_fire);
                    if (chip != null) {
                        i = R.id.filter_gradients;
                        Chip chip2 = (Chip) jg0.l(view, R.id.filter_gradients);
                        if (chip2 != null) {
                            i = R.id.filter_horizontal;
                            Chip chip3 = (Chip) jg0.l(view, R.id.filter_horizontal);
                            if (chip3 != null) {
                                i = R.id.filter_presets;
                                Chip chip4 = (Chip) jg0.l(view, R.id.filter_presets);
                                if (chip4 != null) {
                                    i = R.id.filter_user_favorites;
                                    Chip chip5 = (Chip) jg0.l(view, R.id.filter_user_favorites);
                                    if (chip5 != null) {
                                        i = R.id.filter_user_styles;
                                        Chip chip6 = (Chip) jg0.l(view, R.id.filter_user_styles);
                                        if (chip6 != null) {
                                            i = R.id.filter_vertical;
                                            Chip chip7 = (Chip) jg0.l(view, R.id.filter_vertical);
                                            if (chip7 != null) {
                                                i = R.id.filter_wave;
                                                Chip chip8 = (Chip) jg0.l(view, R.id.filter_wave);
                                                if (chip8 != null) {
                                                    return new x43((LinearLayout) view, materialButton, chipGroup, chip, chip2, chip3, chip4, chip5, chip6, chip7, chip8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static x43 b(View view) {
        int i = R.id.apply_btn;
        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.apply_btn);
        if (appCompatTextView != null) {
            i = R.id.apply_card;
            if (((NeumorphCardView) jg0.l(view, R.id.apply_card)) != null) {
                i = R.id.author_name;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(view, R.id.author_name);
                if (appCompatTextView2 != null) {
                    i = R.id.bottom_divider;
                    if (jg0.l(view, R.id.bottom_divider) != null) {
                        i = R.id.card_view;
                        NeumorphCardView neumorphCardView = (NeumorphCardView) jg0.l(view, R.id.card_view);
                        if (neumorphCardView != null) {
                            i = R.id.favorite_button;
                            FavoriteButton favoriteButton = (FavoriteButton) jg0.l(view, R.id.favorite_button);
                            if (favoriteButton != null) {
                                i = R.id.favorite_card;
                                if (((NeumorphCardView) jg0.l(view, R.id.favorite_card)) != null) {
                                    i = R.id.panel_holder;
                                    LinearNoTouchChild linearNoTouchChild = (LinearNoTouchChild) jg0.l(view, R.id.panel_holder);
                                    if (linearNoTouchChild != null) {
                                        i = R.id.premium_type_badge;
                                        PremiumTypeBadge premiumTypeBadge = (PremiumTypeBadge) jg0.l(view, R.id.premium_type_badge);
                                        if (premiumTypeBadge != null) {
                                            i = R.id.share_btn;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(view, R.id.share_btn);
                                            if (appCompatImageView != null) {
                                                i = R.id.share_card;
                                                if (((NeumorphCardView) jg0.l(view, R.id.share_card)) != null) {
                                                    i = R.id.shimmer_view_container;
                                                    ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) jg0.l(view, R.id.shimmer_view_container);
                                                    if (shimmerFrameLayout != null) {
                                                        i = R.id.style_name;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(view, R.id.style_name);
                                                        if (appCompatTextView3 != null) {
                                                            i = R.id.time_submitted;
                                                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) jg0.l(view, R.id.time_submitted);
                                                            if (appCompatTextView4 != null) {
                                                                i = R.id.title;
                                                                if (((AppCompatTextView) jg0.l(view, R.id.title)) != null) {
                                                                    i = R.id.title_image;
                                                                    if (((AppCompatImageView) jg0.l(view, R.id.title_image)) != null) {
                                                                        i = R.id.volume_wrapper_1;
                                                                        if (jg0.l(view, R.id.volume_wrapper_1) != null) {
                                                                            i = R.id.volume_wrapper_2;
                                                                            if (jg0.l(view, R.id.volume_wrapper_2) != null) {
                                                                                i = R.id.volume_wrapper_3;
                                                                                if (jg0.l(view, R.id.volume_wrapper_3) != null) {
                                                                                    return new x43((ConstraintLayout) view, appCompatTextView, appCompatTextView2, neumorphCardView, favoriteButton, linearNoTouchChild, premiumTypeBadge, appCompatImageView, shimmerFrameLayout, appCompatTextView3, appCompatTextView4);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public void c() {
        this.a = null;
        this.b = null;
        wc2 wc2Var = (wc2) this.c;
        wc2Var.g();
        ((mc2) this.g).b();
        this.d = wc2Var;
        ((wc2) this.e).g();
        ((wc2) this.f).g();
        this.h = null;
        this.j = null;
        this.k = null;
    }

    public void d() {
        Set set = (Set) this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                y43 y43Var = (y43) it.next();
                it.remove();
                y43Var.a();
            }
        } finally {
            Trace.endSection();
        }
    }

    public void e() {
        wc2 wc2Var = (wc2) this.c;
        wc2 wc2Var2 = (wc2) this.e;
        Set set = (Set) this.a;
        if (set == null) {
            return;
        }
        this.i = null;
        int i = 0;
        if (wc2Var2.c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                mc2 mc2Var = (mc2) this.h;
                int i2 = wc2Var2.c;
                while (true) {
                    i2--;
                    if (-1 >= i2) {
                        break;
                    }
                    Object obj = wc2Var2.a[i2];
                    try {
                        if (obj instanceof z43) {
                            y43 y43Var = ((z43) obj).a;
                            set.remove(y43Var);
                            y43Var.f();
                        }
                        if (obj instanceof d90) {
                            if (mc2Var == null || !mc2Var.c(obj)) {
                                ((d90) obj).b();
                            } else {
                                ((d90) obj).a();
                            }
                        }
                    } catch (Throwable th) {
                        aa0 aa0Var = (aa0) this.b;
                        if (aa0Var != null) {
                            rd.y(th, new z90(i, aa0Var, obj));
                        }
                        throw th;
                    }
                }
            } finally {
                Trace.endSection();
            }
        }
        if (wc2Var.c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = (Set) this.a;
                if (set2 != null) {
                    Object[] objArr = wc2Var.a;
                    int i3 = wc2Var.c;
                    for (int i4 = 0; i4 < i3; i4++) {
                        z43 z43Var = (z43) objArr[i4];
                        y43 y43Var2 = z43Var.a;
                        set2.remove(y43Var2);
                        try {
                            y43Var2.g();
                        } catch (Throwable th2) {
                            aa0 aa0Var2 = (aa0) this.b;
                            if (aa0Var2 != null) {
                                rd.y(th2, new z90(i, aa0Var2, z43Var));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void f(z43 z43Var) {
        wc2 wc2Var = (wc2) this.c;
        Object obj = this.g;
        if (!((mc2) obj).c(z43Var)) {
            mc2 mc2Var = (mc2) this.i;
            if (mc2Var == null || !mc2Var.c(z43Var)) {
                ((wc2) this.e).b(z43Var);
                return;
            }
            return;
        }
        ((mc2) obj).k(z43Var);
        if (!((wc2) this.d).k(z43Var) && !wc2Var.k(z43Var)) {
            Object[] objArr = wc2Var.a;
            int i = wc2Var.c;
            for (int i2 = 0; i2 < i; i2++) {
                if (((z43) objArr[i2]).a instanceof er2) {
                    throw null;
                }
            }
        }
        Set set = (Set) this.a;
        if (set == null) {
            return;
        }
        set.add(z43Var.a);
    }

    public void g(Set set, aa0 aa0Var) {
        c();
        this.a = set;
        this.b = aa0Var;
    }

    public /* synthetic */ x43(ViewGroup viewGroup, TextView textView, View view, View view2, View view3, View view4, TextView textView2, View view5, View view6, TextView textView3, TextView textView4) {
        this.a = viewGroup;
        this.b = textView;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = view4;
        this.g = textView2;
        this.h = view5;
        this.i = view6;
        this.j = textView3;
        this.k = textView4;
    }
}
