package defpackage;

import android.content.SharedPreferences;
import com.google.firebase.components.ComponentRegistrar;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xm5 implements sw5, jb, y41, sy3, z, lr, ey, gy, xe0, so3, ww0, wy0 {
    public static final xm5 b = new xm5(0);
    public static final xm5 c = new xm5(1);
    public static final xm5 d = new xm5(2);
    public static final xm5 e = new xm5(3);
    public static final xm5 f = new xm5(4);
    public static final xm5 g = new xm5(5);
    public static final xm5 h = new xm5(6);
    public static final xm5 i = new xm5(7);
    public static final xm5 j = new xm5(8);
    public static final xm5 k = new xm5(9);
    public final /* synthetic */ int a;

    public /* synthetic */ xm5(int i2) {
        this.a = i2;
    }

    public static final String k(StyleCreatorActivity styleCreatorActivity) {
        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(styleCreatorActivity.getString(R.string.key_custom_style_accent_color_type), styleCreatorActivity.getString(R.string.default_custom_style_accent_color_type));
        string.getClass();
        return string;
    }

    public static final String l(StyleCreatorActivity styleCreatorActivity) {
        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(styleCreatorActivity.getString(R.string.key_custom_style_slider_type), styleCreatorActivity.getString(R.string.default_custom_style_slider_type));
        string.getClass();
        return string;
    }

    public static ly m(String str) {
        if (str.length() % 2 != 0) {
            xw.o("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (sg0.c(str.charAt(i3 + 1)) + (sg0.c(str.charAt(i3)) << 4));
        }
        return new ly(bArr);
    }

    public static ly n(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(e20.a);
        bytes.getClass();
        ly lyVar = new ly(bytes);
        lyVar.c = str;
        return lyVar;
    }

    @Override // defpackage.ey
    public byte[] a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 16:
                return Arrays.copyOfRange(bArr, i2, i3 + i2);
            default:
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i2, bArr2, 0, i3);
                return bArr2;
        }
    }

    @Override // defpackage.sw5
    /* JADX INFO: renamed from: b */
    public cx5 mo24b(Class cls) {
        if (!lv5.class.isAssignableFrom(cls)) {
            xw.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (cx5) lv5.h(cls.asSubclass(lv5.class)).f(3);
        } catch (Exception e2) {
            ki4.m("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // defpackage.sw5
    /* JADX INFO: renamed from: c */
    public boolean mo1c(Class cls) {
        return lv5.class.isAssignableFrom(cls);
    }

    @Override // defpackage.lr
    public boolean d(float f2) {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.ww0
    public Object e(String str, Provider provider) {
        switch (this.a) {
            case 25:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 26:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // defpackage.lr
    public ds1 f() {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.lr
    public boolean g(float f2) {
        return false;
    }

    @Override // defpackage.zy2
    public Object get() {
        return e04.a;
    }

    @Override // defpackage.z
    public void h(LinkedList linkedList) {
    }

    @Override // defpackage.lr
    public float i() {
        return 1.0f;
    }

    @Override // defpackage.lr
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.lr
    public float j() {
        return 0.0f;
    }

    public List o(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (c80 c80Var : componentRegistrar.getComponents()) {
            String str = c80Var.a;
            if (str != null) {
                c80Var = new c80(str, c80Var.b, c80Var.c, c80Var.d, c80Var.e, new h7(4, str, c80Var), c80Var.g);
            }
            arrayList.add(c80Var);
        }
        return arrayList;
    }
}
