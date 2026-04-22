package ads_mobile_sdk;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.webkit.URLUtil;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import defpackage.mk5;
import defpackage.s82;
import defpackage.sp3;
import defpackage.vl4;
import defpackage.y44;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wj1 {
    public static final defpackage.e43 i = new defpackage.e43("[^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$");
    public final je0 a;
    public final vh1 b;
    public final defpackage.kf0 c;
    public final defpackage.kf0 d;
    public final vl4 e;
    public final x f;
    public final kk2 g;
    public final e33 h;

    public wj1(je0 je0Var, vh1 vh1Var, defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, vl4 vl4Var, x xVar, kk2 kk2Var, e33 e33Var) {
        je0Var.getClass();
        vh1Var.getClass();
        kf0Var.getClass();
        kf0Var2.getClass();
        vl4Var.getClass();
        xVar.getClass();
        kk2Var.getClass();
        e33Var.getClass();
        this.a = je0Var;
        this.b = vh1Var;
        this.c = kf0Var;
        this.d = kf0Var2;
        this.e = vl4Var;
        this.f = xVar;
        this.g = kk2Var;
        this.h = e33Var;
    }

    public static y44 a(wj1 wj1Var, Map map, bs0 bs0Var) {
        String string;
        String string2;
        String string3;
        String string4;
        boolean zC = wj1Var.a.c();
        y44 y44Var = y44.a;
        if (!zC) {
            wj1Var.a("This feature is not available on the device.", bs0Var, true);
            return y44Var;
        }
        Activity activityB = wj1Var.f.b();
        if (activityB == null) {
            wj1Var.a("Activity context is required to show store picture event alert.", bs0Var, true);
            return y44Var;
        }
        String str = (String) map.get("iurl");
        if (str == null || str.length() == 0) {
            wj1Var.a("Image url cannot be empty.", bs0Var, true);
            return y44Var;
        }
        if (!URLUtil.isValidUrl(str)) {
            wj1Var.a(s82.q("Invalid image url: ", str, "."), bs0Var, true);
            return y44Var;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (lastPathSegment == null) {
            wj1Var.a("No image file name in ".concat(str), bs0Var, true);
            return y44Var;
        }
        defpackage.e43 e43Var = i;
        e43Var.getClass();
        Matcher matcher = e43Var.a.matcher(lastPathSegment);
        matcher.getClass();
        defpackage.xg0 xg0Var = !matcher.matches() ? null : new defpackage.xg0(matcher, lastPathSegment);
        if (xg0Var == null || ((defpackage.g0) xg0Var.G()).a() != 3) {
            wj1Var.a("Invalid image file name: ".concat(lastPathSegment), bs0Var, true);
            return y44Var;
        }
        String str2 = (String) ((defpackage.c42) xg0Var.G()).get(2);
        Resources resources = activityB.getResources();
        if (resources == null || (string = resources.getString(R.string.mraid_allow_store_picture)) == null) {
            string = "Allow Ad to store image in Picture gallery?";
        }
        String str3 = string;
        if (resources == null || (string2 = resources.getString(R.string.mraid_save_image)) == null) {
            string2 = "Save image";
        }
        if (resources == null || (string3 = resources.getString(R.string.mraid_alert_accept)) == null) {
            string3 = "Accept";
        }
        if (resources == null || (string4 = resources.getString(R.string.mraid_alert_decline)) == null) {
            string4 = "Decline";
        }
        mk5.T(wj1Var.c, null, new tj1(activityB, string2, str3, string3, string4, wj1Var, str, lastPathSegment, str2, bs0Var, null), 3);
        return y44Var;
    }

    public final void a(String str, bs0 bs0Var, boolean z) {
        sp3 sp3Var = fp0.a;
        fp0.c("Store picture error: " + str, null);
        if (z) {
            r33.a(str, null, 6);
        }
        mk5.T(this.c, null, new sj1(this, bs0Var, str, null), 3);
    }

    public final y44 a(bs0 bs0Var, Map map) {
        return a(this, map, bs0Var);
    }

    public final void a(ByteArrayInputStream byteArrayInputStream, String str, String str2, Context context, bs0 bs0Var) throws IOException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/" + str2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            contentValues.put("is_pending", (Integer) 1);
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            a("Unable to store picture", bs0Var, true);
            return;
        }
        FileOutputStream fileOutputStreamA = dm2.a(context, uriInsert, cm2.d);
        int i3 = defpackage.yx.a;
        byteArrayInputStream.getClass();
        fileOutputStreamA.getClass();
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        while (true) {
            int i4 = byteArrayInputStream.read(bArr);
            if (i4 == -1) {
                break;
            } else {
                fileOutputStreamA.write(bArr, 0, i4);
            }
        }
        if (i2 >= 30) {
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        sp3 sp3Var = fp0.a;
        fp0.a(new rj1(str, uriInsert));
    }
}
