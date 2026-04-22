package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.github.ybq.android.spinkit.SpinKitView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.hanks.htextview.evaporate.EvaporateTextView;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.FrameLayoutRounded;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v5 {
    public final MaterialButton a;
    public final MaterialButton b;
    public final MaterialButton c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final View f;
    public final View g;
    public final View h;
    public final Object i;
    public final View j;
    public final TextView k;
    public final View l;
    public final View m;

    public v5(LinearLayout linearLayout, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, LinearLayout linearLayout2, MaterialButton materialButton, MaterialButton materialButton2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, SpinKitView spinKitView, MaterialButton materialButton3, EvaporateTextView evaporateTextView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.d = linearLayout;
        this.e = frameLayout;
        this.f = lottieAnimationView;
        this.g = linearLayout2;
        this.a = materialButton;
        this.b = materialButton2;
        this.h = textInputEditText;
        this.i = textInputLayout;
        this.j = spinKitView;
        this.c = materialButton3;
        this.k = evaporateTextView;
        this.l = appCompatTextView;
        this.m = appCompatTextView2;
    }

    public static v5 a(View view) {
        int i = R.id.animation_holder;
        FrameLayout frameLayout = (FrameLayout) jg0.l(view, R.id.animation_holder);
        if (frameLayout != null) {
            i = R.id.animation_view;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) jg0.l(view, R.id.animation_view);
            if (lottieAnimationView != null) {
                i = R.id.btn_area;
                LinearLayout linearLayout = (LinearLayout) jg0.l(view, R.id.btn_area);
                if (linearLayout != null) {
                    i = R.id.cancel_btn;
                    MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.cancel_btn);
                    if (materialButton != null) {
                        i = R.id.done_btn;
                        MaterialButton materialButton2 = (MaterialButton) jg0.l(view, R.id.done_btn);
                        if (materialButton2 != null) {
                            i = R.id.input;
                            TextInputEditText textInputEditText = (TextInputEditText) jg0.l(view, R.id.input);
                            if (textInputEditText != null) {
                                i = R.id.input_layout;
                                TextInputLayout textInputLayout = (TextInputLayout) jg0.l(view, R.id.input_layout);
                                if (textInputLayout != null) {
                                    i = R.id.loading_view;
                                    SpinKitView spinKitView = (SpinKitView) jg0.l(view, R.id.loading_view);
                                    if (spinKitView != null) {
                                        i = R.id.submit_btn;
                                        MaterialButton materialButton3 = (MaterialButton) jg0.l(view, R.id.submit_btn);
                                        if (materialButton3 != null) {
                                            i = R.id.title;
                                            EvaporateTextView evaporateTextView = (EvaporateTextView) jg0.l(view, R.id.title);
                                            if (evaporateTextView != null) {
                                                i = R.id.title_style_not_unique;
                                                AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.title_style_not_unique);
                                                if (appCompatTextView != null) {
                                                    i = R.id.title_style_not_unique_reqs;
                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(view, R.id.title_style_not_unique_reqs);
                                                    if (appCompatTextView2 != null) {
                                                        return new v5((LinearLayout) view, frameLayout, lottieAnimationView, linearLayout, materialButton, materialButton2, textInputEditText, textInputLayout, spinKitView, materialButton3, evaporateTextView, appCompatTextView, appCompatTextView2);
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

    public v5(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, BottomNav bottomNav, gj2 gj2Var, MaterialButton materialButton, CoordinatorLayout coordinatorLayout, FrameLayoutRounded frameLayoutRounded, MaterialButton materialButton2, MaterialButton materialButton3, MaterialButton materialButton4, MaterialButton materialButton5) {
        this.d = constraintLayout;
        this.f = appBarLayout;
        this.g = appCompatImageView;
        this.e = constraintLayout2;
        this.h = bottomNav;
        this.i = gj2Var;
        this.a = materialButton;
        this.l = coordinatorLayout;
        this.m = frameLayoutRounded;
        this.b = materialButton2;
        this.c = materialButton3;
        this.j = materialButton4;
        this.k = materialButton5;
    }
}
