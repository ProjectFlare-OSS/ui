package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f44 extends z34 {
    public static final Class f;
    public static final Constructor g;
    public static final Method h;
    public static final Method i;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        g = constructor;
        f = cls;
        h = method2;
        i = method;
    }

    public static boolean T(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) h.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface U(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) i.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.z34
    public final Typeface l(Context context, u51 u51Var, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        FileInputStream fileInputStream;
        try {
            objNewInstance = g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (v51 v51Var : u51Var.a) {
                int i3 = v51Var.f;
                File fileZ = q74.z(context);
                if (fileZ != null) {
                    try {
                        if (q74.g(fileZ, resources, i3)) {
                            try {
                                fileInputStream = new FileInputStream(fileZ);
                            } catch (IOException unused2) {
                                map = null;
                            }
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                                if (map != null && T(objNewInstance, map, v51Var.e, v51Var.b, v51Var.c)) {
                                }
                            } finally {
                            }
                        }
                    } finally {
                        fileZ.delete();
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return U(objNewInstance);
        }
        return null;
    }

    @Override // defpackage.z34
    public final Typeface m(Context context, f61[] f61VarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int i3 = 0;
            ul3 ul3Var = new ul3(0);
            int length = f61VarArr.length;
            while (true) {
                if (i3 < length) {
                    f61 f61Var = f61VarArr[i3];
                    Uri uri = f61Var.a;
                    ByteBuffer byteBufferG = (ByteBuffer) ul3Var.get(uri);
                    if (byteBufferG == null) {
                        byteBufferG = q74.G(context, uri);
                        ul3Var.put(uri, byteBufferG);
                    }
                    if (byteBufferG == null || !T(objNewInstance, byteBufferG, f61Var.b, f61Var.c, f61Var.d)) {
                        break;
                    }
                    i3++;
                } else {
                    Typeface typefaceU = U(objNewInstance);
                    if (typefaceU != null) {
                        return Typeface.create(typefaceU, i2);
                    }
                }
            }
        }
        return null;
    }
}
