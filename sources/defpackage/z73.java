package defpackage;

import ads_mobile_sdk.p82;
import ads_mobile_sdk.rq2;
import ads_mobile_sdk.t13;
import ads_mobile_sdk.xn1;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z73 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z73(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                co0 co0Var = (co0) obj2;
                co0Var.b = false;
                co0Var.h = null;
                ((b7) obj).invoke();
                return;
            case 1:
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
                bc1 bc1Var = ((g83) obj2).a;
                if (bc1Var != null) {
                    bc1Var.b(appCompatImageView.getWidth() / 2.0f);
                    return;
                }
                return;
            case 2:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) obj;
                Runnable runnable = (Runnable) ((rl5) obj2).c;
                if (runnable == null) {
                    um1.w("onRewardRunnable");
                    throw null;
                }
                runnable.run();
                hw hwVar = styleCreatorActivity.H;
                if (hwVar != null) {
                    hwVar.i0();
                }
                hw hwVar2 = styleCreatorActivity.H;
                if (hwVar2 != null) {
                    hwVar2.h0();
                }
                cw cwVar = styleCreatorActivity.I;
                if (cwVar != null) {
                    cwVar.h0();
                    return;
                }
                return;
            case 3:
                di diVar = (di) obj;
                try {
                    ((Runnable) obj2).run();
                    return;
                } finally {
                    diVar.a();
                }
            case 4:
                ((UserMetadata) obj2).lambda$updateRolloutsState$1((List) obj);
                return;
            case 5:
                ((ad4) obj2).onSuccess((ld4) obj);
                return;
            case 6:
                ((rq2) obj2).b((p82) obj);
                return;
            case 7:
                t13.a((Integer) obj2, (Runnable) obj);
                return;
            default:
                xn1.a((xn1) obj2, (String) obj);
                return;
        }
    }
}
