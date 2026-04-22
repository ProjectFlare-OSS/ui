package defpackage;

import ads_mobile_sdk.bp0;
import ads_mobile_sdk.c33;
import ads_mobile_sdk.e33;
import ads_mobile_sdk.iq0;
import ads_mobile_sdk.is;
import ads_mobile_sdk.kk2;
import ads_mobile_sdk.o82;
import ads_mobile_sdk.oh0;
import ads_mobile_sdk.on1;
import ads_mobile_sdk.p23;
import ads_mobile_sdk.sn1;
import ads_mobile_sdk.tp0;
import ads_mobile_sdk.vo0;
import ads_mobile_sdk.xq0;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as4 implements jw0 {
    public static final rp1 a = new rp1(2);
    public static final ii4 b;
    public static final wv4 c;
    public static Field d;
    public static boolean e;
    public static Class f;
    public static boolean g;
    public static Field h;
    public static boolean i;
    public static Field j;
    public static boolean k;

    static {
        int i2 = 8;
        b = new ii4(i2);
        c = new wv4(i2);
    }

    public static float A(Context context) {
        return s82.m(context, 0).getInt(context.getString(R.string.key_wave_speed), context.getResources().getInteger(R.integer.wave_speed_default)) / 10.0f;
    }

    public static final void B(ye0 ye0Var, Throwable th) {
        if (th instanceof jp0) {
            th = ((jp0) th).a;
        }
        try {
            cf0 cf0Var = (cf0) ye0Var.get(tx.q);
            if (cf0Var != null) {
                cf0Var.handleException(ye0Var, th);
            } else {
                ei4.o(ye0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                sg0.f(runtimeException, th);
                th = runtimeException;
            }
            ei4.o(ye0Var, th);
        }
    }

    public static boolean C(o44 o44Var, Context context) {
        o44Var.getClass();
        int iOrdinal = o44Var.ordinal();
        if (iOrdinal == 4) {
            if (Settings.System.canWrite(context)) {
                return true;
            }
            int i2 = TransparentActivity.A;
            nl1.O(context);
            return false;
        }
        if (iOrdinal != 6 || rj2.B(context)) {
            return true;
        }
        int i3 = TransparentActivity.A;
        Intent intentPutExtra = new Intent(context, (Class<?>) TransparentActivity.class).putExtra("extra_type", 3);
        intentPutExtra.getClass();
        intentPutExtra.addFlags(268435456);
        try {
            context.startActivity(intentPutExtra);
            return false;
        } catch (ActivityNotFoundException e2) {
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
            q04.b(context, R.string.error_message, 0).show();
            return false;
        } catch (SecurityException e3) {
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
            q04.b(context, R.string.error_message, 0).show();
            return false;
        }
    }

    public static final long D(ot2 ot2Var, boolean z) {
        long jB = hh2.b(ot2Var.c, ot2Var.g);
        if (z || !ot2Var.a()) {
            return jB;
        }
        return 0L;
    }

    public static final void E(v41 v41Var) {
        w92 w92Var;
        eo eoVar;
        if (!v41Var.b.o) {
            mk1.b("visitAncestors called on an unattached node");
        }
        w92 w92Var2 = v41Var.b.f;
        du1 du1VarX = jg0.x(v41Var);
        loop0: while (true) {
            w92Var = null;
            if (du1VarX == null) {
                break;
            }
            if ((((w92) du1VarX.F.g).e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                while (w92Var2 != null) {
                    if ((w92Var2.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        w92 w92VarG = w92Var2;
                        wc2 wc2Var = null;
                        while (w92VarG != null) {
                            if (w92VarG instanceof v41) {
                                w92Var = w92VarG;
                                break loop0;
                            }
                            if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                int i2 = 0;
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                    if ((w92Var3.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            w92VarG = w92Var3;
                                        } else {
                                            if (wc2Var == null) {
                                                wc2Var = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var.b(w92Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var);
                        }
                    }
                    w92Var2 = w92Var2.f;
                }
            }
            du1VarX = du1VarX.q();
            w92Var2 = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
        }
        v41 v41Var2 = (v41) w92Var;
        if (v41Var2 == null) {
            v41Var.c0();
        } else {
            v41Var2.c0();
            v41Var.c0();
        }
    }

    public static final long F(double d2, gs0 gs0Var) {
        double dT = wx4.t(d2, gs0Var, gs0.NANOSECONDS);
        if (Double.isNaN(dT)) {
            xw.l("Duration value cannot be NaN.");
            return 0L;
        }
        long jB = n52.B(dT);
        return (-4611686018426999999L > jB || jB >= 4611686018427000000L) ? o(n52.B(wx4.t(d2, gs0Var, gs0.MILLISECONDS))) : p(jB);
    }

    public static final long G(int i2, gs0 gs0Var) {
        if (gs0Var.compareTo(gs0.SECONDS) > 0) {
            return H(i2, gs0Var);
        }
        return p(TimeUnit.NANOSECONDS.convert(i2, gs0Var.a));
    }

    public static final long H(long j2, gs0 gs0Var) {
        TimeUnit timeUnit = gs0Var.a;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        return ((-jConvert) > j2 || j2 > jConvert) ? n(ll0.p(TimeUnit.MILLISECONDS.convert(j2, timeUnit))) : p(timeUnit2.convert(j2, timeUnit));
    }

    public static String I(rb5 rb5Var) {
        StringBuilder sb = new StringBuilder(rb5Var.e());
        for (int i2 = 0; i2 < rb5Var.e(); i2++) {
            byte b2 = rb5Var.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static int b(int i2, int i3) {
        return pk4.e(i2, i3, 31);
    }

    public static oh0 c() {
        ClassLoader classLoader = as4.class.getClassLoader();
        if (oh0.class.equals(oh0.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new as4[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e3) {
                    Logger.getLogger(is.class.getName()).log(Level.SEVERE, "Unable to load oh0", (Throwable) e3);
                }
            }
            if (arrayList.size() == 1) {
                return (oh0) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (oh0) oh0.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static on1 d(kk2 kk2Var, e33 e33Var, sn1 sn1Var, FrameLayout frameLayout, Map map, ImageView.ScaleType scaleType) {
        kk2Var.getClass();
        e33Var.getClass();
        sn1Var.getClass();
        map.getClass();
        scaleType.getClass();
        iq0 iq0Var = iq0.CUI_NAME_NATIVE_AD_SIGNAL;
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                on1 on1Var = new on1(sn1Var.a(frameLayout, scaleType, map), sn1Var.c(frameLayout), sn1Var.b(frameLayout), sn1Var.a(frameLayout), sn1Var.a());
                t83.g(o82VarA, null);
                return on1Var;
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (th instanceof tp0) {
                        throw th;
                    }
                    throw new bp0(th);
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                on1 on1Var2 = new on1(sn1Var.a(frameLayout, scaleType, map), sn1Var.c(frameLayout), sn1Var.b(frameLayout), sn1Var.a(frameLayout), sn1Var.a());
                t83.g(p23VarA, null);
                return on1Var2;
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    p23VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (th2 instanceof tp0) {
                        throw th2;
                    }
                    throw new bp0(th2);
                } finally {
                }
            }
        }
    }

    public static final void e(fx3 fx3Var, kx3 kx3Var, String str) {
        lx3.i.fine(kx3Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + fx3Var.a);
    }

    public static final boolean f(ot2 ot2Var) {
        return !ot2Var.h && ot2Var.d;
    }

    public static final boolean g(ot2 ot2Var) {
        return ot2Var.h && !ot2Var.d;
    }

    public static final void h(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            ki4.o(pk4.j(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void i(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ki4.o(pk4.j(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void j(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            ms1.j(i4, s82.v(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            xw.l(pk4.j(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static ArrayList k(ut3 ut3Var, boolean z) {
        ut3Var.getClass();
        ut3 ut3Var2 = xt3.a;
        sh1 sh1VarL = xt3.l(ut3Var);
        ArrayList arrayListE = ei4.e(new q4(false, 19, R.string.action_open_volume_styles, R.drawable.ic_app_icon, 0), new q4(false, 18, R.string.action_open_sound_settings, sh1VarL.u(), 0), new q4(false, 3, R.string.action_settings, sh1VarL.n(), 0), new q4(false, 21, R.string.media_output, R.drawable.ic_media_output, 0), new q4(false, 22, R.string.live_captions, R.drawable.ic_odi_captions, 29), new q4(false, 1, R.string.action_screenshot, R.drawable.ic_screenshot, 28), new q4(false, 2, R.string.action_split_screen, R.drawable.ic_split_screen, 24), new q4(false, 6, R.string.action_turn_off_screen, R.drawable.ic_power, 28), new q4(true, 7, R.string.action_torch, R.drawable.ic_torch, 0), new q4(true, 8, R.string.action_toggle_rotation, R.drawable.ic_rotate_auto, 0), new q4(false, 9, R.string.action_change_sound_mode, sh1VarL.f(100), 0), new q4(false, 10, R.string.action_toggle_dnd, R.drawable.ic_dnd, 0), new q4(false, 11, R.string.action_toggle_auto_brightness, sh1VarL.s(), 0), new q4(false, 12, R.string.action_mute_media_volume, sh1VarL.v(100), 0), new q4(false, 14, R.string.action_mute_notification_volume, sh1VarL.r(100), 0), new q4(false, 15, R.string.action_mute_alarm_volume, sh1VarL.t(100), 0), new q4(false, 16, R.string.action_mute_system_volume, sh1VarL.k(100), 0), new q4(false, 17, R.string.action_mute_voice_vall_volume, sh1VarL.e(), 0));
        if (z) {
            arrayListE.add(4, new q4(true, 4, R.string.action_open_app, R.drawable.ic_apps, 0));
            arrayListE.add(new q4(false, 20, R.string.action_open_activity, R.drawable.ic_activity, 0));
        }
        return arrayListE;
    }

    public static final jg l(w61 w61Var, u30 u30Var, o81 o81Var, o81 o81Var2) {
        w61Var.getClass();
        if (o81Var2 == null) {
            o81Var2 = new q(4, w61Var);
        }
        return new jg(u30Var, o81Var, o81Var2);
    }

    public static final x92 m(x92 x92Var, q81 q81Var) {
        return x92Var.c(new vq0(q81Var));
    }

    public static final long n(long j2) {
        long j3 = (j2 << 1) + 1;
        int i2 = es0.d;
        int i3 = fs0.a;
        return j3;
    }

    public static final long o(long j2) {
        return (-4611686018426L > j2 || j2 >= 4611686018427L) ? n(ll0.p(j2)) : p(j2 * 1000000);
    }

    public static final long p(long j2) {
        long j3 = j2 << 1;
        int i2 = es0.d;
        int i3 = fs0.a;
        return j3;
    }

    public static final boolean q(long j2, long j3) {
        return j2 == j3;
    }

    public static final String r(long j2) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j2 <= -999500000 ? pk4.o(new StringBuilder(), (j2 - 500000000) / 1000000000, " s ") : j2 <= -999500 ? pk4.o(new StringBuilder(), (j2 - 500000) / 1000000, " ms") : j2 <= 0 ? pk4.o(new StringBuilder(), (j2 - 500) / 1000, " µs") : j2 < 999500 ? pk4.o(new StringBuilder(), (j2 + 500) / 1000, " µs") : j2 < 999500000 ? pk4.o(new StringBuilder(), (j2 + 500000) / 1000000, " ms") : pk4.o(new StringBuilder(), (j2 + 500000000) / 1000000000, " s ")}, 1));
    }

    public static int s(Context context, TypedArray typedArray, int i2, int i3) {
        int resourceId;
        try {
            return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) ? typedArray.getColor(i2, context.getColor(i3)) : context.getColor(resourceId);
        } catch (Exception unused) {
            return context.getColor(i3);
        }
    }

    public static Drawable t(oh0 oh0Var, Context context) {
        oh0Var.getClass();
        String str = oh0Var.d;
        int i2 = oh0Var.b;
        if (i2 == 4) {
            try {
                return context.getPackageManager().getApplicationIcon(str);
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        if (i2 != 20) {
            return null;
        }
        try {
            return context.getPackageManager().getApplicationIcon(str);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static int u(oh0 oh0Var, Context context, ut3 ut3Var) {
        oh0Var.getClass();
        ut3Var.getClass();
        ut3 ut3Var2 = xt3.a;
        sh1 sh1VarL = xt3.l(ut3Var);
        int i2 = 0;
        switch (oh0Var.b) {
            case -1:
                return R.drawable.ic_add;
            case 0:
            case 4:
            case 13:
            case 20:
            default:
                return 0;
            case 1:
                return R.drawable.ic_screenshot;
            case 2:
                return R.drawable.ic_split_screen;
            case 3:
                return sh1VarL.n();
            case 5:
                return R.drawable.ic_shortcut;
            case 6:
                return R.drawable.ic_power;
            case 7:
                oe oeVar = oe.h;
                return um1.d(oeVar != null ? Boolean.valueOf(oeVar.a) : null, Boolean.TRUE) ? R.drawable.ic_torch : R.drawable.ic_torch_off;
            case 8:
                oe oeVar2 = oe.g;
                d93 d93VarF = oeVar2 != null ? oeVar2.f() : null;
                int i3 = d93VarF == null ? -1 : xk3.a[d93VarF.ordinal()];
                return i3 != 1 ? i3 != 2 ? R.drawable.ic_rotate_auto : R.drawable.ic_rotate_landscape : R.drawable.ic_rotate_portrait;
            case 9:
                l92 l92Var = l92.d;
                Integer numValueOf = l92Var != null ? Integer.valueOf(((AudioManager) l92Var.c).getRingerMode()) : null;
                return (numValueOf != null && numValueOf.intValue() == 0) ? sh1VarL.m() : (numValueOf != null && numValueOf.intValue() == 1) ? sh1VarL.g() : sh1VarL.f(100);
            case 10:
                xg0 xg0Var = xg0.d;
                Integer numValueOf2 = xg0Var != null ? Integer.valueOf(((NotificationManager) xg0Var.c).getCurrentInterruptionFilter()) : null;
                return (numValueOf2 != null && numValueOf2.intValue() == 1) ? R.drawable.ic_dnd_off : R.drawable.ic_dnd;
            case 11:
                ww wwVar = ww.g;
                Integer numValueOf3 = wwVar != null ? Integer.valueOf(wwVar.a()) : null;
                return (numValueOf3 != null && numValueOf3.intValue() == 1) ? sh1VarL.s() : sh1VarL.h(100);
            case 12:
                fc4 fc4Var = fc4.m;
                Integer numValueOf4 = fc4Var != null ? Integer.valueOf(fc4Var.d(3, true)) : null;
                return (numValueOf4 != null && numValueOf4.intValue() == 0) ? sh1VarL.v(0) : sh1VarL.v(100);
            case 14:
                fc4 fc4Var2 = fc4.m;
                Integer numValueOf5 = fc4Var2 != null ? Integer.valueOf(fc4Var2.d(5, true)) : null;
                return (numValueOf5 != null && numValueOf5.intValue() == 0) ? sh1VarL.r(0) : sh1VarL.r(100);
            case 15:
                fc4 fc4Var3 = fc4.m;
                Integer numValueOf6 = fc4Var3 != null ? Integer.valueOf(fc4Var3.d(4, true)) : null;
                return (numValueOf6 != null && numValueOf6.intValue() == 0) ? sh1VarL.t(0) : sh1VarL.t(100);
            case 16:
                fc4 fc4Var4 = fc4.m;
                Integer numValueOf7 = fc4Var4 != null ? Integer.valueOf(fc4Var4.d(1, true)) : null;
                return (numValueOf7 != null && numValueOf7.intValue() == 0) ? sh1VarL.k(0) : sh1VarL.k(100);
            case 17:
                fc4 fc4Var5 = fc4.m;
                Integer numValueOf8 = fc4Var5 != null ? Integer.valueOf(fc4Var5.d(0, true)) : null;
                return (numValueOf8 != null && numValueOf8.intValue() == 0) ? sh1VarL.e() : sh1VarL.e();
            case 18:
                return sh1VarL.u();
            case 19:
                return R.drawable.ic_app_icon;
            case 21:
                return R.drawable.ic_media_output;
            case 22:
                try {
                    i2 = Settings.Secure.getInt(context.getContentResolver(), "odi_captions_enabled");
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return i2 == 1 ? R.drawable.ic_odi_captions : R.drawable.ic_odi_captions_disabled;
        }
    }

    public static boolean v() {
        try {
            if (ed.G0 == null) {
                ed.G0 = Class.forName("android.os.SystemProperties");
            }
            if (ed.H0 == null) {
                Class cls = ed.G0;
                ed.H0 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = ed.H0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return um1.d(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String w(o44 o44Var, Context context) {
        switch (o44Var.ordinal()) {
            case 0:
                String string = context.getString(R.string.slider_type_media);
                string.getClass();
                return string;
            case 1:
                String string2 = context.getString(R.string.slider_type_ring);
                string2.getClass();
                return string2;
            case 2:
                String string3 = context.getString(R.string.slider_type_notification);
                string3.getClass();
                return string3;
            case 3:
                String string4 = context.getString(R.string.slider_type_alarm);
                string4.getClass();
                return string4;
            case 4:
                String string5 = context.getString(R.string.slider_type_brightness);
                string5.getClass();
                return string5;
            case 5:
                String string6 = context.getString(R.string.slider_type_system_volume);
                string6.getClass();
                return string6;
            case 6:
                String string7 = context.getString(R.string.slider_type_cast_volume);
                string7.getClass();
                return string7;
            case 7:
                String string8 = context.getString(R.string.slider_type_voice_call);
                string8.getClass();
                return string8;
            case 8:
                String string9 = context.getString(R.string.slider_type_voice_call_bluetooth);
                string9.getClass();
                return string9;
            default:
                ki4.a();
                return null;
        }
    }

    public static String x(o44 o44Var, Context context) {
        o44Var.getClass();
        switch (o44Var.ordinal()) {
            case 0:
                String string = context.getString(R.string.slider_type_short_media);
                string.getClass();
                return string;
            case 1:
                String string2 = context.getString(R.string.slider_type_short_ring);
                string2.getClass();
                return string2;
            case 2:
                String string3 = context.getString(R.string.slider_type_short_notification);
                string3.getClass();
                return string3;
            case 3:
                String string4 = context.getString(R.string.slider_type_short_alarm);
                string4.getClass();
                return string4;
            case 4:
                String string5 = context.getString(R.string.slider_type_brightness);
                string5.getClass();
                return string5;
            case 5:
                String string6 = context.getString(R.string.slider_type_short_system_volume);
                string6.getClass();
                return string6;
            case 6:
                String string7 = context.getString(R.string.slider_type_short_cast_volume);
                string7.getClass();
                return string7;
            case 7:
                String string8 = context.getString(R.string.slider_type_short_voice_call);
                string8.getClass();
                return string8;
            case 8:
                String string9 = context.getString(R.string.slider_type_short_voice_call_bluetooth);
                string9.getClass();
                return string9;
            default:
                ki4.a();
                return null;
        }
    }

    public static int y(o44 o44Var) {
        o44Var.getClass();
        int iOrdinal = o44Var.ordinal();
        if (iOrdinal == 0) {
            return 3;
        }
        if (iOrdinal == 1) {
            return 2;
        }
        if (iOrdinal == 2) {
            return 5;
        }
        if (iOrdinal == 3) {
            return 4;
        }
        if (iOrdinal == 5) {
            return 1;
        }
        if (iOrdinal == 7) {
            return 0;
        }
        if (iOrdinal == 8) {
            return 6;
        }
        FirebaseCrashlytics.getInstance().recordException(nm4.h("This should never happen", "VolumeStyles", ""));
        return 3;
    }

    public static o44 z(Integer num) {
        if (num != null && num.intValue() == 3) {
            return o44.a;
        }
        if (num != null && num.intValue() == 2) {
            return o44.b;
        }
        if (num != null && num.intValue() == 5) {
            return o44.c;
        }
        if (num != null && num.intValue() == 4) {
            return o44.d;
        }
        if (num != null && num.intValue() == 1) {
            return o44.f;
        }
        if (num != null && num.intValue() == 0) {
            return o44.h;
        }
        if (num != null && num.intValue() == 6) {
            return o44.i;
        }
        return null;
    }
}
