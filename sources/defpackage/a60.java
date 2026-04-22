package defpackage;

import androidx.preference.Preference;
import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a60 implements xu2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ a60(int i, MainActivity mainActivity, String str) {
        this.a = i;
        this.b = mainActivity;
        this.c = str;
    }

    @Override // defpackage.xu2
    public final void d(Preference preference) {
        int i = this.a;
        String str = this.c;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                mainActivity.y(str);
                break;
            case 1:
                mainActivity.y(str);
                break;
            case 2:
                mainActivity.y(str);
                break;
            case 3:
                mainActivity.y(str);
                break;
            case 4:
                mainActivity.y(str);
                break;
            case 5:
                mainActivity.y(str);
                break;
            case 6:
                mainActivity.y(str);
                break;
            default:
                mainActivity.y(str);
                break;
        }
    }
}
