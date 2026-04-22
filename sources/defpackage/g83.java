package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.Preference;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g83 implements ei1 {
    public bc1 a;
    public AppCompatImageView b;
    public ValueAnimator c;

    @Override // defpackage.ei1
    public final void i(qt3 qt3Var) {
        ArrayList arrayListO = k85.o(qt3Var.W());
        Preference preferenceC0 = qt3Var.c0(qt3Var.v(R.string.key_rgb_colors));
        preferenceC0.getClass();
        MultiColorListPreference multiColorListPreference = (MultiColorListPreference) preferenceC0;
        multiColorListPreference.N(arrayListO, false);
        multiColorListPreference.O(this.b);
        bc1 bc1Var = this.a;
        bc1Var.getClass();
        bc1Var.a(arrayListO);
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.c;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.c;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new tb(12, this));
        valueAnimatorOfFloat.start();
        this.c = valueAnimatorOfFloat;
    }

    @Override // defpackage.ei1
    public final void j(gv2 gv2Var) {
        Context contextW = gv2Var.W();
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_rgb_border_thickness));
        if (advancedSeekBarPreference != null) {
            advancedSeekBarPreference.N(gv2Var.u().getInteger(R.integer.default_rgb_border_thickness), true);
        }
        AdvancedSeekBarPreference advancedSeekBarPreference2 = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_rgb_anim_speed));
        if (advancedSeekBarPreference2 != null) {
            advancedSeekBarPreference2.N(gv2Var.u().getInteger(R.integer.default_rgb_anim_speed), true);
        }
        Preference preferenceC0 = gv2Var.c0(gv2Var.v(R.string.key_rgb_colors));
        preferenceC0.getClass();
        ((MultiColorListPreference) preferenceC0).N(new ArrayList(l50.e0(k85.k(contextW))), true);
    }

    @Override // defpackage.ei1
    public final void o(ot3 ot3Var) {
        MainActivity mainActivity = ot3Var.a;
        PanelRGB panelRGB = (PanelRGB) ot3Var.d;
        bi1 bi1Var = ot3Var.e;
        b93 b93Var = ot3Var.f;
        String str = ot3Var.c;
        boolean zEquals = str.equals(mainActivity.getString(R.string.key_rgb_border_thickness));
        int i = 2;
        ut3 ut3Var = ut3.o;
        if (zEquals) {
            float fN = k85.n(mainActivity);
            panelRGB.setRgbBorderThickness(fN);
            if (bi1Var != null) {
                bi1Var.e(new ub(i, fN));
            }
            b93Var.w(ut3Var);
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_rgb_anim_speed))) {
            long jM = k85.m(mainActivity);
            panelRGB.setRgbAnimSpeed(jM);
            if (bi1Var != null) {
                bi1Var.e(new vb(4, jM));
            }
            b93Var.w(ut3Var);
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_rgb_colors))) {
            ArrayList<Integer> arrayListO = k85.o(mainActivity);
            panelRGB.setRgbColors(arrayListO);
            if (bi1Var != null) {
                bi1Var.e(new wb(i, arrayListO));
            }
            b93Var.w(ut3Var);
            bc1 bc1Var = this.a;
            bc1Var.getClass();
            bc1Var.a(arrayListO);
        }
    }

    @Override // defpackage.ei1
    public final void onDestroy() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.c;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.c;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.b = null;
        this.a = null;
    }

    @Override // defpackage.ei1
    public final int s() {
        return R.xml.pref_style_settings_rgb;
    }
}
