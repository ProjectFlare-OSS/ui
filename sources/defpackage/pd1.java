package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pd1 {
    public final /* synthetic */ rd1 a;

    public pd1(rd1 rd1Var) {
        this.a = rd1Var;
    }

    public final void a(String str, boolean z) {
        str.getClass();
        rd1 rd1Var = this.a;
        WindowManager windowManager = rd1Var.b;
        nd1 nd1Var = rd1Var.j;
        if (rd1Var.c) {
            View view = rd1Var.d;
            if (z) {
                if (view != null) {
                    view.removeOnLayoutChangeListener(nd1Var);
                }
                vk5.A(rd1Var.d, windowManager);
                return;
            }
            if (view != null) {
                try {
                    if (vk5.v(view)) {
                        return;
                    }
                    View view2 = rd1Var.d;
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(rd1Var.f, rd1Var.g, 2032, 66088, -3);
                    layoutParams.x = 0;
                    layoutParams.y = rd1Var.e;
                    layoutParams.gravity = rd1Var.h == od1.a ? 51 : 53;
                    vk5.d(view2, layoutParams, windowManager);
                    View view3 = rd1Var.d;
                    if (view3 != null && Build.VERSION.SDK_INT >= 29) {
                        view3.addOnLayoutChangeListener(nd1Var);
                    }
                } catch (WindowManager.BadTokenException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                } catch (IllegalArgumentException e2) {
                    Log.e("VolumeStyles", "", e2);
                    FirebaseCrashlytics.getInstance().recordException(e2);
                } catch (IllegalStateException e3) {
                    Log.e("VolumeStyles", "", e3);
                    FirebaseCrashlytics.getInstance().recordException(e3);
                }
            }
        }
    }
}
