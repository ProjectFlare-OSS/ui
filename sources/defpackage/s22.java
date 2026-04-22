package defpackage;

import android.content.Intent;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActionPickerActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s22 implements wk3, po2 {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ s22(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // defpackage.wk3
    public void a(oh0 oh0Var) {
        oh0Var.getClass();
        this.a.y(oh0Var.a);
    }

    @Override // defpackage.po2
    public void b(oh0 oh0Var, boolean z) {
        oh0Var.getClass();
        int i = oh0Var.b;
        MainActivity mainActivity = this.a;
        if (i != -1) {
            ma maVar = new ma(22, mainActivity, oh0Var);
            f52 f52Var = new f52(mainActivity);
            f52Var.e(mainActivity.getString(R.string.delete_shortcut));
            f52Var.b(mainActivity.getString(R.string.delete_shortcut_desc));
            f52Var.d = true;
            f52Var.d(mainActivity.getString(android.R.string.ok), R.drawable.ic_check, new g7(11, maVar));
            f52Var.c(mainActivity.getString(android.R.string.cancel), R.drawable.ic_close, new jd0(4));
            f52Var.a().v();
            return;
        }
        int i2 = tq.B;
        Intent intent = new Intent(mainActivity, (Class<?>) ActionPickerActivity.class);
        vo2 vo2Var = mainActivity.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        Intent intentPutExtra = intent.putExtra("extra_style", vo2Var.getStyle());
        intentPutExtra.getClass();
        z34.P(mainActivity, intentPutExtra, 2, 2);
    }
}
