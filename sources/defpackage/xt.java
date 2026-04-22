package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xt {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;

    public xt(Context context, WindowManager windowManager) {
        windowManager.getClass();
        this.c = windowManager;
        View view = new View(context);
        view.setOnTouchListener(new bl(3, this));
        this.d = view;
    }

    public void a(int i) {
        View view = (View) this.d;
        WindowManager windowManager = (WindowManager) this.c;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i, 2032, 520, -3);
        try {
            if (this.b) {
                vk5.E(view, layoutParams, windowManager);
                return;
            }
            try {
                vk5.d(view, layoutParams, windowManager);
            } catch (IllegalStateException e) {
                Log.e("VolumeStyles", "", e);
                FirebaseCrashlytics.getInstance().recordException(e);
                vk5.E(view, layoutParams, windowManager);
            }
            this.b = true;
        } catch (WindowManager.BadTokenException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
        }
    }

    public String b() {
        if (!this.b) {
            this.b = true;
            ug5 ug5Var = (ug5) this.a;
            this.d = ug5Var.t().getString((String) this.c, null);
        }
        return (String) this.d;
    }

    public void c(String str) {
        SharedPreferences.Editor editorEdit = ((ug5) this.a).t().edit();
        editorEdit.putString((String) this.c, str);
        editorEdit.apply();
        this.d = str;
    }

    public xt(ug5 ug5Var, String str) {
        this.a = ug5Var;
        n95.g(str);
        this.c = str;
    }

    public xt(Context context, String str, qn1 qn1Var, boolean z) {
        context.getClass();
        qn1Var.getClass();
        this.c = context;
        this.d = str;
        this.a = qn1Var;
        this.b = z;
    }
}
