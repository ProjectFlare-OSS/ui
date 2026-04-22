package defpackage;

import android.graphics.Typeface;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ StyleCreatorActivity b;

    public /* synthetic */ ns3(StyleCreatorActivity styleCreatorActivity, int i) {
        this.a = i;
        this.b = styleCreatorActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        StyleCreatorActivity styleCreatorActivity = this.b;
        switch (i) {
            case 0:
                hw hwVar = styleCreatorActivity.H;
                if (hwVar != null) {
                    hwVar.i0();
                }
                Toast.makeText(styleCreatorActivity, styleCreatorActivity.getString(R.string.ad_failed_to_show), 1).show();
                return;
            case 1:
                v5 v5Var = styleCreatorActivity.E;
                if (v5Var == null) {
                    um1.w("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) v5Var.l;
                int[] iArr = wn3.C;
                wn3.f(coordinatorLayout, coordinatorLayout.getResources().getText(R.string.sign_out_success_message), -1).g();
                return;
            case 2:
                int i2 = StyleCreatorActivity.P;
                styleCreatorActivity.v(vk5.j(styleCreatorActivity));
                return;
            case 3:
                int i3 = StyleCreatorActivity.P;
                styleCreatorActivity.A().b.a(styleCreatorActivity, "premium");
                return;
            case 4:
                hw hwVar2 = styleCreatorActivity.H;
                if (hwVar2 != null) {
                    hwVar2.i0();
                }
                Toast.makeText(styleCreatorActivity, styleCreatorActivity.getString(R.string.ad_failed_to_show), 1).show();
                return;
            default:
                StyleCreatorActivity styleCreatorActivity2 = this.b;
                if (!styleCreatorActivity2.M.b) {
                    String string = styleCreatorActivity2.getString(R.string.ad_cancelled);
                    Typeface typeface = q04.a;
                    q04.a(styleCreatorActivity2, string, rx.y(styleCreatorActivity2, R.drawable.ic_info_outline_white_24dp), styleCreatorActivity2.getColor(R.color.infoColor), styleCreatorActivity2.getColor(R.color.defaultTextColor), 0).show();
                }
                hw hwVar3 = styleCreatorActivity2.H;
                if (hwVar3 != null) {
                    hwVar3.i0();
                    return;
                }
                return;
        }
    }
}
