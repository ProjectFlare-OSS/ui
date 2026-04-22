package defpackage;

import ads_mobile_sdk.q73;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ so1(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ((s84) obj).onStatus(i2);
                break;
            case 1:
                int[] iArr = MaterialButton.N;
                ((MaterialButton) obj).setIconSize(i2);
                break;
            case 2:
                x42 x42Var = (x42) obj;
                ViewGroup.LayoutParams layoutParams = x42Var.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i2;
                }
                ViewGroup.LayoutParams layoutParams2 = x42Var.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                }
                x42Var.requestLayout();
                break;
            case 3:
                MultiColorListPreference multiColorListPreference = (MultiColorListPreference) obj;
                multiColorListPreference.P.remove(i2);
                SharedPreferences sharedPreferencesN = multiColorListPreference.n();
                sharedPreferencesN.getClass();
                String str = multiColorListPreference.k;
                str.getClass();
                ArrayList arrayList = multiColorListPreference.P;
                arrayList.getClass();
                sharedPreferencesN.edit().putString(str, l50.T(arrayList, ",", null, null, 0, null, 62)).apply();
                multiColorListPreference.P();
                break;
            case 4:
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
                int i3 = PanelOxygenOs.f0;
                appCompatImageView.setImageResource(i2);
                appCompatImageView.animate().setDuration(150L).scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                break;
            case 5:
                ((vo2) obj).setLayoutParams(new FrameLayout.LayoutParams(i2, -2));
                break;
            case 6:
                ((ei4) obj).v(i2);
                break;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.p;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    sideSheetBehavior.z(view, i2, false);
                }
                break;
            default:
                ((q73) obj).a(i2);
                break;
        }
    }
}
