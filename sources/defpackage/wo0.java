package defpackage;

import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wo0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ o14 b;

    public /* synthetic */ wo0(o14 o14Var, int i) {
        this.a = i;
        this.b = o14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        o14 o14Var = this.b;
        switch (i) {
            case 0:
                LinearLayout linearLayout = (LinearLayout) o14Var.c;
                if (linearLayout == null) {
                    um1.w("listView");
                    throw null;
                }
                linearLayout.getLayoutParams().width = -1;
                LinearLayout linearLayout2 = (LinearLayout) o14Var.c;
                if (linearLayout2 != null) {
                    linearLayout2.getLayoutParams().height = -2;
                    return;
                } else {
                    um1.w("listView");
                    throw null;
                }
            default:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) o14Var.b;
                q04.e(styleCreatorActivity, styleCreatorActivity.getString(R.string.setting_unlocked_temporarily)).show();
                o14Var.M();
                return;
        }
    }
}
