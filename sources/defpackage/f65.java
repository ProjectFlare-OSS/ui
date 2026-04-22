package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f65 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xa0 b;

    public /* synthetic */ f65(xa0 xa0Var, int i) {
        this.a = i;
        this.b = xa0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        xa0 xa0Var = this.b;
        switch (i) {
            case 0:
                xa0Var.getClass();
                ((Executor) xa0Var.c).execute(new f65(xa0Var, 1));
                break;
            default:
                JSONObject jSONObject = new JSONObject();
                Application application = (Application) xa0Var.a;
                try {
                    jSONObject.put("app_name", application.getPackageManager().getApplicationLabel(application.getApplicationInfo()).toString());
                    Drawable applicationIcon = application.getPackageManager().getApplicationIcon(application.getApplicationInfo());
                    String strConcat = null;
                    if (applicationIcon != null && applicationIcon.getIntrinsicWidth() > 0 && applicationIcon.getIntrinsicHeight() > 0) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        applicationIcon.draw(canvas);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        strConcat = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2)));
                    }
                    jSONObject.put("app_icon", strConcat);
                    JSONObject jSONObject2 = new JSONObject();
                    j45 j45Var = (j45) xa0Var.h;
                    for (String str : j45Var.a().keySet()) {
                        jSONObject2.put(str, j45Var.a().get(str));
                    }
                    jSONObject.put("stored_infos_map", jSONObject2);
                    break;
                } catch (JSONException unused) {
                }
                ((o55) xa0Var.g).h.a("UMP_configureFormWithAppAssets", jSONObject.toString());
                break;
        }
    }
}
