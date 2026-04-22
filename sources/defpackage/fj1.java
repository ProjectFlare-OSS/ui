package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.service.ScreenshotService;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fj1 implements ImageReader.OnImageAvailableListener {
    public l92 a;
    public final int[] b;
    public final int c;
    public final int d;
    public final ImageReader e;
    public Bitmap f;

    public fj1(WindowManager windowManager, Handler handler, l92 l92Var, int[] iArr, Context context) {
        windowManager.getClass();
        this.a = l92Var;
        this.b = iArr;
        windowManager.getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        int i = (int) (r3.widthPixels * 0.2f);
        this.c = i;
        int i2 = (int) (r3.heightPixels * 0.2f);
        this.d = i2;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, 1, 1);
        imageReaderNewInstance.getClass();
        this.e = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(this, handler);
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        imageReader.getClass();
        try {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (this.a == null) {
                if (imageAcquireNextImage != null) {
                    imageAcquireNextImage.close();
                }
                imageReader.close();
                Exception exc = new Exception("callback null");
                Log.e("VolumeStyles", "", exc);
                FirebaseCrashlytics.getInstance().recordException(exc);
                return;
            }
            if (imageAcquireNextImage != null) {
                Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                if (planes[0].getBuffer() == null) {
                    imageReader.close();
                    imageAcquireNextImage.close();
                    l92 l92Var = this.a;
                    l92Var.getClass();
                    ((q7) l92Var.c).m();
                    return;
                }
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                int rowStride = planes[0].getRowStride();
                int i = this.c;
                int i2 = ((rowStride - (pixelStride * i)) / pixelStride) + i;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                int i3 = this.d;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, config);
                this.f = bitmapCreateBitmap;
                bitmapCreateBitmap.getClass();
                bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
                Bitmap bitmap = this.f;
                bitmap.getClass();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, i, i3);
                bitmapCreateBitmap2.getClass();
                Bitmap bitmap2 = this.f;
                bitmap2.getClass();
                bitmap2.recycle();
                if (yi1.i(this.b, 0)) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateBitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e) {
                        Log.e("VolumeStyles", "", e);
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                    if (byteArray.length < 10000) {
                        imageReader.close();
                        imageAcquireNextImage.close();
                        l92 l92Var2 = this.a;
                        l92Var2.getClass();
                        ((q7) l92Var2.c).m();
                        return;
                    }
                    l92 l92Var3 = this.a;
                    l92Var3.getClass();
                    ((q7) l92Var3.c).m();
                } else {
                    l92 l92Var4 = this.a;
                    l92Var4.getClass();
                    ScreenshotService screenshotService = (ScreenshotService) ((s42) l92Var4.b).b;
                    screenshotService.a = bitmapCreateBitmap2;
                    screenshotService.sendBroadcast(new Intent("screenshot_service_ready"));
                    ((q7) l92Var4.c).m();
                }
                this.a = null;
                imageReader.close();
                imageAcquireNextImage.close();
            }
        } catch (UnsupportedOperationException e2) {
            imageReader.close();
            l92 l92Var5 = this.a;
            l92Var5.getClass();
            ((q7) l92Var5.c).m();
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
        }
    }
}
