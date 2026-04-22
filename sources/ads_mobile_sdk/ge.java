package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import defpackage.bs3;
import defpackage.ev4;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ge {
    public final Context a;
    public final String b;
    public final ApplicationInfo c;
    public final AtomicReference d;

    public ge(Context context, String str) {
        context.getClass();
        str.getClass();
        this.a = context;
        this.b = str;
        this.c = context.getApplicationInfo();
        this.d = new AtomicReference();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ev4 a() {
        String strEncodeToString;
        defpackage.fq1 fq1Var = new defpackage.fq1();
        Drawable applicationIcon = null;
        try {
            fq1Var.w("name", this.a.getPackageManager().getApplicationLabel(this.a.getPackageManager().getApplicationInfo(this.c.packageName, 0)).toString());
            fq1Var.w("packageName", this.c.packageName);
            fq1Var.w("adMobAppId", this.b);
            CharSequence charSequence = (CharSequence) this.d.get();
            if (charSequence == null || bs3.U(charSequence)) {
                AtomicReference atomicReference = this.d;
                try {
                    ApplicationInfo applicationInfo = this.a.getPackageManager().getApplicationInfo(this.a.getApplicationInfo().packageName, 0);
                    applicationInfo.getClass();
                    applicationIcon = this.a.getPackageManager().getApplicationIcon(applicationInfo);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (applicationIcon == null) {
                    strEncodeToString = "";
                } else {
                    applicationIcon.setBounds(0, 0, 256, 256);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                }
                atomicReference.set(strEncodeToString);
            }
            CharSequence charSequence2 = (CharSequence) this.d.get();
            if (charSequence2 != null && !bs3.U(charSequence2)) {
                fq1Var.w("icon", (String) this.d.get());
                fq1Var.u(256, "iconWidthPx");
                fq1Var.u(256, "iconHeightPx");
            }
            return new op0(fq1Var);
        } catch (PackageManager.NameNotFoundException e) {
            return new jp0(e, null == true ? 1 : 0, null == true ? 1 : 0, 6);
        }
    }
}
