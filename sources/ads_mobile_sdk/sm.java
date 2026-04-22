package ads_mobile_sdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import defpackage.ev4;
import defpackage.tu4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm {
    public final vl4 a;
    public final cm0 b;
    public final tu4 c;

    public sm(vl4 vl4Var, cm0 cm0Var, tu4 tu4Var) {
        vl4Var.getClass();
        cm0Var.getClass();
        tu4Var.getClass();
        this.a = vl4Var;
        this.b = cm0Var;
        this.c = tu4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.sm r6, java.lang.String r7, double r8, boolean r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.sm.a(ads_mobile_sdk.sm, java.lang.String, double, boolean, ee0):java.lang.Object");
    }

    public final ev4 a(byte[] bArr, double d, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (160.0d * d);
        if (!z) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        options.inJustDecodeBounds = false;
        int i = options.outWidth * options.outHeight;
        if (i > 0) {
            cm0 cm0Var = this.b;
            cm0Var.getClass();
            options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i - 1) / ((Number) cm0Var.a("gads:nativeads:image:sample:pixels", 1048576, vl.f)).intValue())) / 2);
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bitmapDecodeByteArray == null) {
            return new mp0("Cannot decode image", h61.INTERNAL_ERROR);
        }
        return new op0(bitmapDecodeByteArray);
    }
}
