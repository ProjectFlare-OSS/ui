package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q7 implements p80, zx5 {
    public static q7 g;
    public static Intent h;
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public q7(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.c = str;
        this.d = str2;
        this.e = ll3.a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        this.b = Collections.unmodifiableSet(hashSet);
    }

    public static boolean j(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList l(Context context, int i) {
        int iC = dz3.c(context, R.attr.colorControlHighlight);
        int iB = dz3.b(context, R.attr.colorButtonNormal);
        int[] iArr = dz3.b;
        int[] iArr2 = dz3.d;
        int iD = x60.d(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, dz3.c, dz3.f}, new int[]{iB, iD, x60.d(iC, i), i});
    }

    public static LayerDrawable o(t63 t63Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = t63Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = t63Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void t(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ui.b;
        }
        drawableMutate.setColorFilter(ui.c(i, mode));
    }

    @Override // defpackage.p80
    public Object a(Class cls) {
        if (!((Set) this.a).contains(kz2.a(cls))) {
            m23.l(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object objA = ((p80) this.f).a(cls);
        if (!cls.equals(fz2.class)) {
            return objA;
        }
        return new f73();
    }

    @Override // defpackage.p80
    public Set b(kz2 kz2Var) {
        if (((Set) this.d).contains(kz2Var)) {
            return ((p80) this.f).b(kz2Var);
        }
        m23.l(kz2Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // defpackage.p80
    public az2 c(Class cls) {
        return f(kz2.a(cls));
    }

    @Override // defpackage.p80
    public az2 d(kz2 kz2Var) {
        if (((Set) this.e).contains(kz2Var)) {
            return ((p80) this.f).d(kz2Var);
        }
        m23.l(kz2Var, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // defpackage.p80
    public zm0 e(kz2 kz2Var) {
        if (((Set) this.c).contains(kz2Var)) {
            return ((p80) this.f).e(kz2Var);
        }
        m23.l(kz2Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // defpackage.p80
    public az2 f(kz2 kz2Var) {
        if (((Set) this.b).contains(kz2Var)) {
            return ((p80) this.f).f(kz2Var);
        }
        m23.l(kz2Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // defpackage.p80
    public Object h(kz2 kz2Var) {
        if (((Set) this.a).contains(kz2Var)) {
            return ((p80) this.f).h(kz2Var);
        }
        m23.l(kz2Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // defpackage.p80
    public zm0 i(Class cls) {
        return e(kz2.a(cls));
    }

    public w8 k() {
        if (((Integer) this.a) == null) {
            ki4.s("AES key size is not set");
            return null;
        }
        if (((Integer) this.b) == null) {
            ki4.s("HMAC key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            ki4.s("iv size is not set");
            return null;
        }
        Integer num = (Integer) this.d;
        if (num == null) {
            ki4.s("tag size is not set");
            return null;
        }
        if (((u8) this.e) == null) {
            ki4.s("hash type is not set");
            return null;
        }
        if (((v8) this.f) == null) {
            ki4.s("variant is not set");
            return null;
        }
        int iIntValue = num.intValue();
        u8 u8Var = (u8) this.e;
        if (u8Var == u8.c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (u8Var == u8.d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (u8Var == u8.e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (u8Var == u8.f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (u8Var != u8.g) {
                ki4.s("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new w8(((Integer) this.a).intValue(), ((Integer) this.b).intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (v8) this.f, (u8) this.e);
    }

    public void m() {
        this.b = null;
        this.c = null;
        VirtualDisplay virtualDisplay = (VirtualDisplay) this.e;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.e = null;
        }
        MediaProjection mediaProjection = (MediaProjection) this.d;
        if (mediaProjection != null) {
            try {
                mediaProjection.stop();
            } catch (SecurityException e) {
                Log.e("VolumeStyles", "", e);
                FirebaseCrashlytics.getInstance().recordException(e);
            }
            this.d = null;
        }
        VirtualDisplay virtualDisplay2 = (VirtualDisplay) this.e;
        if (virtualDisplay2 != null) {
            virtualDisplay2.release();
        }
        Handler handler = (Handler) this.f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f = null;
        g = null;
    }

    public void n() {
        ab abVar = (ab) this.a;
        if (abVar != null) {
            abVar.dismiss();
        } else {
            ki4.q("Called method on null Dialog. Create dialog using `Builder` before calling on Dialog");
        }
    }

    public ColorStateList p(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return yi1.o(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return yi1.o(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return l(context, dz3.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return l(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return l(context, dz3.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return yi1.o(context, R.color.abc_tint_spinner);
            }
            if (j((int[]) this.b, i)) {
                return dz3.d(context, R.attr.colorControlNormal);
            }
            if (j((int[]) this.e, i)) {
                return yi1.o(context, R.color.abc_tint_default);
            }
            if (j((int[]) this.f, i)) {
                return yi1.o(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return yi1.o(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = dz3.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = dz3.b;
            iArr2[0] = dz3.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = dz3.e;
            iArr2[1] = dz3.c(context, R.attr.colorControlActivated);
            iArr[2] = dz3.f;
            iArr2[2] = dz3.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = dz3.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = dz3.e;
            iArr2[1] = dz3.c(context, R.attr.colorControlActivated);
            iArr[2] = dz3.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void q(int i) {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.a = Integer.valueOf(i);
    }

    public void r(int i) {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.b = Integer.valueOf(i);
    }

    public void s(int i) {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.c = Integer.valueOf(i);
    }

    public void u(int i) {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.d = Integer.valueOf(i);
    }

    public void v() {
        ab abVar = (ab) this.a;
        if (abVar != null) {
            abVar.show();
        } else {
            ki4.q("Called method on null Dialog. Create dialog using `Builder` before calling on Dialog");
        }
    }

    @Override // defpackage.ay5
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public xa0 g() {
        Application application = (Application) ((ay5) this.a).g();
        o65 o65Var = (o65) ((yx5) this.b).g();
        Handler handler = w85.a;
        rd.K(handler);
        t85 t85Var = w85.b;
        rd.K(t85Var);
        return new xa0(application, o65Var, handler, (Executor) t85Var, (va5) ((ay5) this.c).g(), ((h45) ((ay5) this.d)).g(), (o55) ((c65) this.e).g(), (j45) ((ay5) this.f).g());
    }

    public /* synthetic */ q7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
    }

    public q7(Context context) {
        this.a = context;
        Object systemService = context.getSystemService("media_projection");
        systemService.getClass();
        this.b = (MediaProjectionManager) systemService;
        Object systemService2 = context.getSystemService("window");
        systemService2.getClass();
        this.c = (WindowManager) systemService2;
        this.f = new Handler();
    }
}
