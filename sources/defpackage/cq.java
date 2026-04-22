package defpackage;

import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cq implements View.OnClickListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ File b;
    public final /* synthetic */ ly2 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cq(ab abVar, MainActivity mainActivity, ly2 ly2Var, File file) {
        this.d = abVar;
        this.e = mainActivity;
        this.c = ly2Var;
        this.b = file;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        ly2 ly2Var = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        File file = this.b;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                ((ab) obj2).dismiss();
                mainActivity.D();
                try {
                    ly2Var.v(new FileInputStream(file));
                } catch (IOException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                    ly2Var.A();
                }
                mainActivity.z();
                break;
            default:
                file.delete();
                LinearLayout linearLayout = (LinearLayout) ((wa1) obj2).b;
                linearLayout.removeView((ConstraintLayout) ((te2) obj).b);
                if (linearLayout.getChildCount() == 0) {
                    linearLayout.addView(ly2Var.j());
                }
                break;
        }
    }

    public /* synthetic */ cq(File file, wa1 wa1Var, te2 te2Var, ly2 ly2Var) {
        this.b = file;
        this.d = wa1Var;
        this.e = te2Var;
        this.c = ly2Var;
    }
}
