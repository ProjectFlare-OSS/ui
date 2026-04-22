package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface di1 {
    static void b(ArrayList arrayList, ci1[] ci1VarArr) {
        Object obj;
        for (ci1 ci1Var : ci1VarArr) {
            ci1Var.getClass();
            IconPreference iconPreference = ci1Var.a;
            Context context = iconPreference.a;
            context.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
            sharedPreferences.getClass();
            int i = sharedPreferences.getInt(iconPreference.k, ci1Var.b);
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
                if (((q4) obj).a == i) {
                    break;
                }
            }
            q4 q4Var = (q4) obj;
            int i3 = q4Var != null ? q4Var.c : 0;
            if (i3 == 0) {
                iconPreference.N = null;
                AppCompatImageView appCompatImageView = iconPreference.M;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageDrawable(null);
                }
            } else {
                Drawable drawable = iconPreference.a.getDrawable(i3);
                iconPreference.N = drawable;
                AppCompatImageView appCompatImageView2 = iconPreference.M;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setImageDrawable(drawable);
                }
            }
        }
    }

    void a(MainActivity mainActivity);

    void c(int i, MainActivity mainActivity, String str);
}
