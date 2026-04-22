package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ gj0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                data.getClass();
                mainActivity.startActivityForResult(data, -1);
                break;
            case 1:
                rj2.E(mainActivity, 3);
                break;
            case 2:
                String string = mainActivity.getString(R.string.app_name);
                string.getClass();
                q74.J(mainActivity, "https://dontkillmyapp.com?app=".concat(is3.I(string, " ", "%20")));
                break;
            case 3:
                gj0 gj0Var = new gj0(mainActivity, 4);
                f52 f52Var = new f52(mainActivity);
                f52Var.e(mainActivity.getString(R.string.control_cast_volume));
                f52Var.b(mainActivity.getString(R.string.control_cast_volume_desc));
                f52Var.d = true;
                f52Var.d(mainActivity.getString(R.string.enable), R.drawable.ic_check, new j00(0, gj0Var));
                f52Var.c(mainActivity.getString(android.R.string.cancel), R.drawable.ic_close, new xw(8));
                f52Var.a().v();
                break;
            default:
                rj2.E(mainActivity, 3);
                break;
        }
    }
}
