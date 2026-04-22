package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.viewpager2.widget.ViewPager2;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class u22 implements cv {
    public final MainActivity a;

    public /* synthetic */ u22(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // defpackage.cv
    public void a(dv dvVar, boolean z) {
        int i;
        int i2 = dvVar.a;
        if (i2 == R.id.nav_styles) {
            i = 0;
        } else if (i2 == R.id.nav_style_settings) {
            i = 1;
        } else if (i2 == R.id.nav_customize) {
            i = 2;
        } else if (i2 == R.id.nav_advanced) {
            i = 3;
        } else {
            if (i2 != R.id.nav_about_app) {
                ki4.g("Unexpected nav bar item");
                return;
            }
            i = 4;
        }
        j5 j5Var = this.a.E;
        if (j5Var != null) {
            ((ViewPager2) j5Var.l).c(i, false);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public void b() {
        int i;
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = this.a;
        Resources.Theme theme = mainActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            rx.y(mainActivity, typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        mainActivity.setTheme(i);
    }
}
