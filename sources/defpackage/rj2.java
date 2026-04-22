package defpackage;

import ads_mobile_sdk.cu;
import ads_mobile_sdk.gu;
import ads_mobile_sdk.rf0;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.MyNotificationService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rj2 {
    public static final w41 a = new w41(12);
    public static final StackTraceElement[] b = new StackTraceElement[0];
    public static final ii4 c;
    public static final wv4 d;

    static {
        int i = 3;
        c = new ii4(i);
        d = new wv4(i);
    }

    public static final long A(int i, f23 f23Var, f23 f23Var2) {
        float f;
        float f2;
        float f3 = f23Var2.b;
        float f4 = f23Var2.d;
        float f5 = f23Var2.a;
        float f6 = f23Var2.c;
        if (i == 3) {
            f = f23Var.a - f6;
        } else if (i == 4) {
            f = f5 - f23Var.c;
        } else if (i == 5) {
            f = f23Var.b - f4;
        } else {
            if (i != 6) {
                xw.p("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = f3 - f23Var.d;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        long j = (long) f;
        if (i == 3 || i == 4) {
            float f7 = f23Var.b;
            f2 = (((f23Var.d - f7) / 2.0f) + f7) - (((f4 - f3) / 2.0f) + f3);
        } else {
            if (i != 5 && i != 6) {
                xw.p("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = f23Var.a;
            f2 = (((f23Var.c - f8) / 2.0f) + f8) - (((f6 - f5) / 2.0f) + f5);
        }
        long j2 = (long) f2;
        return (j2 * j2) + (13 * j * j);
    }

    public static boolean B(Context context) {
        if (Build.VERSION.SDK_INT >= 27) {
            Object systemService = context.getApplicationContext().getSystemService("notification");
            systemService.getClass();
            return ((NotificationManager) systemService).isNotificationListenerAccessGranted(new ComponentName(context, (Class<?>) MyNotificationService.class));
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            string.getClass();
            for (String str : (String[]) bs3.d0(string, 6, new String[]{":"}).toArray(new String[0])) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals("com.tombayley.volumepanel", componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.t51 C(android.content.res.XmlResourceParser r26, android.content.res.Resources r27) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj2.C(android.content.res.XmlResourceParser, android.content.res.Resources):t51");
    }

    public static List D(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static void E(Activity activity, int i) {
        activity.getClass();
        q04.c(activity, R.string.enable_permission, 1).show();
        Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        Bundle bundle = new Bundle();
        String strFlattenToString = new ComponentName("com.tombayley.volumepanel", MyNotificationService.class.getName()).flattenToString();
        strFlattenToString.getClass();
        bundle.putString(":settings:fragment_args_key", strFlattenToString);
        intent.putExtra(":settings:fragment_args_key", strFlattenToString);
        intent.putExtra(":settings:show_fragment_args", bundle);
        activity.startActivityForResult(intent, i);
    }

    public static void F(Activity activity, Integer num) {
        Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        Bundle bundle = new Bundle();
        bundle.putString(":settings:fragment_args_key", "com.tombayley.volumepanel");
        intent.putExtra(":settings:fragment_args_key", "com.tombayley.volumepanel");
        intent.putExtra(":settings:show_fragment_args", bundle);
        try {
            if (num == null) {
                activity.startActivity(intent);
            } else {
                activity.startActivityForResult(intent, num.intValue());
            }
        } catch (ActivityNotFoundException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            q04.c(activity, R.string.permission_error_grant_manually, 1).show();
        }
    }

    public static final boolean G(int i, rq0 rq0Var, v41 v41Var, f23 f23Var) {
        v41 v41VarM;
        wc2 wc2Var = new wc2(new v41[16]);
        if (!v41Var.b.o) {
            mk1.b("visitChildren called on an unattached node");
        }
        wc2 wc2Var2 = new wc2(new w92[16]);
        w92 w92Var = v41Var.b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var2, w92Var);
        } else {
            wc2Var2.b(w92Var2);
        }
        while (true) {
            int i2 = wc2Var2.c;
            if (i2 == 0) {
                break;
            }
            w92 w92VarG = (w92) wc2Var2.l(i2 - 1);
            if ((w92VarG.e & UserMetadata.MAX_ATTRIBUTE_SIZE) == 0) {
                jg0.e(wc2Var2, w92VarG);
            } else {
                while (true) {
                    if (w92VarG == null) {
                        break;
                    }
                    if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        wc2 wc2Var3 = null;
                        while (w92VarG != null) {
                            if (w92VarG instanceof v41) {
                                v41 v41Var2 = (v41) w92VarG;
                                if (v41Var2.o) {
                                    wc2Var.b(v41Var2);
                                }
                            } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                int i3 = 0;
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                    if ((w92Var3.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            w92VarG = w92Var3;
                                        } else {
                                            if (wc2Var3 == null) {
                                                wc2Var3 = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var3.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var3.b(w92Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var3);
                        }
                    } else {
                        w92VarG = w92VarG.g;
                    }
                }
            }
        }
        while (wc2Var.c != 0 && (v41VarM = m(wc2Var, f23Var, i)) != null) {
            if (v41VarM.b0().a) {
                return ((Boolean) rq0Var.invoke(v41VarM)).booleanValue();
            }
            if (q(i, rq0Var, v41VarM, f23Var)) {
                return true;
            }
            wc2Var.k(v41VarM);
        }
        return false;
    }

    public static Set H(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String I(String str) {
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static void J(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final Boolean K(int i, rq0 rq0Var, v41 v41Var, f23 f23Var) {
        int iOrdinal = v41Var.d0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                v41 v41VarU = nl1.u(v41Var);
                if (v41VarU == null) {
                    xw.p("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = v41VarU.d0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolK = K(i, rq0Var, v41VarU, f23Var);
                        if (!um1.d(boolK, Boolean.FALSE)) {
                            return boolK;
                        }
                        if (f23Var == null) {
                            if (v41VarU.d0() != t41.b) {
                                xw.p("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            v41 v41VarR = nl1.r(v41VarU);
                            if (v41VarR == null) {
                                xw.p("ActiveParent must have a focusedChild");
                                return null;
                            }
                            f23Var = nl1.t(v41VarR);
                        }
                        return Boolean.valueOf(q(i, rq0Var, v41Var, f23Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            ki4.a();
                            return null;
                        }
                        xw.p("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (f23Var == null) {
                    f23Var = nl1.t(v41VarU);
                }
                return Boolean.valueOf(q(i, rq0Var, v41Var, f23Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return v41Var.b0().a ? (Boolean) rq0Var.invoke(v41Var) : f23Var == null ? Boolean.valueOf(n(v41Var, i, rq0Var)) : Boolean.valueOf(G(i, rq0Var, v41Var, f23Var));
                }
                ki4.a();
                return null;
            }
        }
        return Boolean.valueOf(n(v41Var, i, rq0Var));
    }

    public static int L(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static ju3 a() {
        return new ju3(null);
    }

    public static rf0 b(cu cuVar, cl4 cl4Var, cu cuVar2, gu guVar) {
        cuVar.getClass();
        cl4Var.e(cuVar2);
        return guVar.b();
    }

    public static String c(int i, String str) {
        return pk4.k(i, str);
    }

    public static void d(View view, int i, boolean z, int i2) {
        boolean z2 = (i2 & 2) == 0;
        boolean z3 = (i2 & 4) == 0;
        boolean z4 = (i2 & 8) == 0;
        boolean z5 = (i2 & 16) == 0;
        if ((i2 & 32) != 0) {
            z = true;
        }
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(z2 ? (z ? 0 : marginLayoutParams.leftMargin) + i : marginLayoutParams.leftMargin, z3 ? (z ? 0 : marginLayoutParams.topMargin) + i : marginLayoutParams.topMargin, z4 ? (z ? 0 : marginLayoutParams.rightMargin) + i : marginLayoutParams.rightMargin, z5 ? (z ? 0 : marginLayoutParams.bottomMargin) + i : marginLayoutParams.bottomMargin);
        view.setLayoutParams(marginLayoutParams);
    }

    public static void e(View view, int i, int i2) {
        boolean z = (i2 & 4) == 0;
        boolean z2 = (i2 & 16) == 0;
        view.getClass();
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipToPadding(false);
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = z ? i : view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        if (!z2) {
            i = view.getPaddingBottom();
        }
        view.setPadding(paddingLeft, paddingTop, paddingRight, i);
    }

    public static final void f(ta4 ta4Var, oc3 oc3Var, tv1 tv1Var) {
        AutoCloseable autoCloseable;
        oc3Var.getClass();
        tv1Var.getClass();
        ua4 ua4Var = ta4Var.a;
        if (ua4Var != null) {
            synchronized (ua4Var.a) {
                autoCloseable = (AutoCloseable) ua4Var.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        ic3 ic3Var = (ic3) autoCloseable;
        if (ic3Var == null || ic3Var.c) {
            return;
        }
        ic3Var.h(oc3Var, tv1Var);
        sv1 sv1Var = ((dw1) tv1Var).d;
        if (sv1Var == sv1.b || sv1Var.compareTo(sv1.d) >= 0) {
            oc3Var.d();
        } else {
            tv1Var.a(new km0(3, tv1Var, oc3Var));
        }
    }

    public static final boolean g(f23 f23Var, f23 f23Var2, f23 f23Var3, int i) {
        float f;
        float f2;
        boolean zH = h(i, f23Var3, f23Var);
        float f3 = f23Var3.b;
        float f4 = f23Var3.d;
        float f5 = f23Var3.a;
        float f6 = f23Var3.c;
        float f7 = f23Var.d;
        float f8 = f23Var.b;
        float f9 = f23Var.c;
        float f10 = f23Var.a;
        if (!zH && h(i, f23Var2, f23Var)) {
            if (i == 3) {
                if (f10 < f6) {
                    return true;
                }
            } else if (i == 4) {
                if (f9 > f5) {
                    return true;
                }
            } else if (i == 5) {
                if (f8 < f4) {
                    return true;
                }
            } else if (i != 6) {
                xw.p("This function should only be used for 2-D focus search");
            } else if (f7 > f3) {
                return true;
            }
            if (i == 3 || i == 4) {
                return true;
            }
            if (i == 3) {
                f = f10 - f23Var2.c;
            } else if (i == 4) {
                f = f23Var2.a - f9;
            } else if (i == 5) {
                f = f8 - f23Var2.d;
            } else {
                if (i != 6) {
                    xw.p("This function should only be used for 2-D focus search");
                    return false;
                }
                f = f23Var2.b - f7;
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (i == 3) {
                f2 = f10 - f5;
            } else if (i == 4) {
                f2 = f6 - f9;
            } else if (i == 5) {
                f2 = f8 - f3;
            } else {
                if (i != 6) {
                    xw.p("This function should only be used for 2-D focus search");
                    return false;
                }
                f2 = f4 - f7;
            }
            if (f2 < 1.0f) {
                f2 = 1.0f;
            }
            if (f < f2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean h(int i, f23 f23Var, f23 f23Var2) {
        if (i == 3 || i == 4) {
            if (f23Var.d > f23Var2.b && f23Var.b < f23Var2.d) {
                return true;
            }
        } else {
            if (i != 5 && i != 6) {
                xw.p("This function should only be used for 2-D focus search");
                return false;
            }
            if (f23Var.c > f23Var2.a && f23Var.a < f23Var2.c) {
                return true;
            }
        }
        return false;
    }

    public static yh3 i(yh3 yh3Var) {
        f32 f32Var = yh3Var.a;
        f32Var.b();
        return f32Var.i > 0 ? yh3Var : yh3.b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String j(String str) {
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(rb3 rb3Var, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (rb3Var != 0) {
            if (th != null) {
                try {
                    nm4.l(rb3Var);
                    return;
                } catch (Throwable th2) {
                    sg0.f(th, th2);
                    return;
                }
            }
            if (rb3Var instanceof AutoCloseable) {
                rb3Var.close();
                return;
            }
            if (!(rb3Var instanceof ExecutorService)) {
                if (rb3Var instanceof TypedArray) {
                    ((TypedArray) rb3Var).recycle();
                    return;
                }
                if (rb3Var instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) rb3Var).release();
                    return;
                } else if (rb3Var instanceof MediaDrm) {
                    ((MediaDrm) rb3Var).release();
                    return;
                } else {
                    m23.h();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) rb3Var;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final void l(v41 v41Var, wc2 wc2Var) {
        if (!v41Var.b.o) {
            mk1.b("visitChildren called on an unattached node");
        }
        wc2 wc2Var2 = new wc2(new w92[16]);
        w92 w92Var = v41Var.b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var2, w92Var);
        } else {
            wc2Var2.b(w92Var2);
        }
        while (true) {
            int i = wc2Var2.c;
            if (i == 0) {
                return;
            }
            w92 w92VarG = (w92) wc2Var2.l(i - 1);
            if ((w92VarG.e & UserMetadata.MAX_ATTRIBUTE_SIZE) == 0) {
                jg0.e(wc2Var2, w92VarG);
            } else {
                while (true) {
                    if (w92VarG == null) {
                        break;
                    }
                    if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        wc2 wc2Var3 = null;
                        while (w92VarG != null) {
                            if (w92VarG instanceof v41) {
                                v41 v41Var2 = (v41) w92VarG;
                                if (v41Var2.o && !jg0.x(v41Var2).N) {
                                    if (v41Var2.b0().a) {
                                        wc2Var.b(v41Var2);
                                    } else {
                                        l(v41Var2, wc2Var);
                                    }
                                }
                            } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                int i2 = 0;
                                for (w92 w92Var3 = null; w92Var3 != null; w92Var3 = w92Var3.g) {
                                    if ((w92Var3.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            w92VarG = w92Var3;
                                        } else {
                                            if (wc2Var3 == null) {
                                                wc2Var3 = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var3.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var3.b(w92Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var3);
                        }
                    } else {
                        w92VarG = w92VarG.g;
                    }
                }
            }
        }
    }

    public static final v41 m(wc2 wc2Var, f23 f23Var, int i) {
        f23 f23VarC;
        v41 v41Var = null;
        if (i == 3) {
            f23VarC = f23Var.c((f23Var.c - f23Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            f23VarC = f23Var.c(-((f23Var.c - f23Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            f23VarC = f23Var.c(0.0f, (f23Var.d - f23Var.b) + 1.0f);
        } else {
            if (i != 6) {
                xw.p("This function should only be used for 2-D focus search");
                return null;
            }
            f23VarC = f23Var.c(0.0f, -((f23Var.d - f23Var.b) + 1.0f));
        }
        Object[] objArr = wc2Var.a;
        int i2 = wc2Var.c;
        for (int i3 = 0; i3 < i2; i3++) {
            v41 v41Var2 = (v41) objArr[i3];
            if (nl1.B(v41Var2)) {
                f23 f23VarT = nl1.t(v41Var2);
                if (y(f23VarT, f23VarC, f23Var, i)) {
                    v41Var = v41Var2;
                    f23VarC = f23VarT;
                }
            }
        }
        return v41Var;
    }

    public static final boolean n(v41 v41Var, int i, q81 q81Var) {
        f23 f23Var;
        wc2 wc2Var = new wc2(new v41[16]);
        l(v41Var, wc2Var);
        int i2 = wc2Var.c;
        if (i2 <= 1) {
            v41 v41Var2 = (v41) (i2 == 0 ? null : wc2Var.a[0]);
            if (v41Var2 != null) {
                return ((Boolean) q81Var.invoke(v41Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                f23 f23VarT = nl1.t(v41Var);
                float f = f23VarT.a;
                float f2 = f23VarT.b;
                f23Var = new f23(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    xw.p("This function should only be used for 2-D focus search");
                    return false;
                }
                f23 f23VarT2 = nl1.t(v41Var);
                float f3 = f23VarT2.c;
                float f4 = f23VarT2.d;
                f23Var = new f23(f3, f4, f3, f4);
            }
            v41 v41VarM = m(wc2Var, f23Var, i);
            if (v41VarM != null) {
                return ((Boolean) q81Var.invoke(v41VarM)).booleanValue();
            }
        }
        return false;
    }

    public static final int o(int i, List list) {
        int i2;
        ((gp2) l50.U(list)).getClass();
        ((gp2) l50.U(list)).getClass();
        if (i > 0) {
            nk1.a("Index " + i + " should be less or equal than last line's end 0");
        }
        int size = list.size() - 1;
        int i3 = 0;
        while (true) {
            if (i3 > size) {
                i2 = -(i3 + 1);
                break;
            }
            i2 = (i3 + size) >>> 1;
            ((gp2) list.get(i2)).getClass();
            byte b2 = i < 0 ? (byte) 1 : i >= 0 ? (byte) -1 : (byte) 0;
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i3 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        StringBuilder sbR = pk4.r(i2, "Found paragraph index ", " should be in range [0, ");
        sbR.append(list.size());
        sbR.append(").\nDebug info: index=");
        sbR.append(i);
        sbR.append(", paragraphs=[");
        sbR.append(ky1.a(list, null, new qw(5), 31));
        sbR.append(']');
        nk1.a(sbR.toString());
        return i2;
    }

    public static final int p(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ((gp2) list.get(i3)).getClass();
            byte b2 = i < 0 ? (byte) 1 : i >= 0 ? (byte) -1 : (byte) 0;
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final boolean q(int i, rq0 rq0Var, v41 v41Var, f23 f23Var) {
        if (G(i, rq0Var, v41Var, f23Var)) {
            return true;
        }
        ((xa0) jg0.y(v41Var).getFocusOwner()).l();
        as4.E(v41Var);
        return false;
    }

    public static final za4 r(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            za4 za4Var = tag instanceof za4 ? (za4) tag : null;
            if (za4Var != null) {
                return za4Var;
            }
            Object objX = nl1.x(view);
            view = objX instanceof View ? (View) objX : null;
        }
        return null;
    }

    public static void t(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
    }

    public static final long u(wa1 wa1Var) {
        DragEvent dragEvent = (DragEvent) wa1Var.b;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    public static long v(Context context) {
        return s82.m(context, 0).getInt(context.getString(R.string.key_volume_key_initial_delay), context.getResources().getInteger(R.integer.default_volume_key_initial_delay));
    }

    public static long w(Context context) {
        return s82.m(context, 0).getInt(context.getString(R.string.key_volume_key_repeat_delay), context.getResources().getInteger(R.integer.default_volume_key_repeat_delay));
    }

    public static final boolean x(Context context) {
        Object systemService = context.getApplicationContext().getSystemService("accessibility");
        systemService.getClass();
        Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().getResolveInfo().serviceInfo;
            if (um1.d(serviceInfo.packageName, context.getPackageName()) && um1.d(serviceInfo.name, MyAccessibilityService.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean y(f23 f23Var, f23 f23Var2, f23 f23Var3, int i) {
        if (!z(i, f23Var, f23Var3)) {
            return false;
        }
        if (z(i, f23Var2, f23Var3) && !g(f23Var3, f23Var, f23Var2, i)) {
            return !g(f23Var3, f23Var2, f23Var, i) && A(i, f23Var3, f23Var) < A(i, f23Var3, f23Var2);
        }
        return true;
    }

    public static final boolean z(int i, f23 f23Var, f23 f23Var2) {
        float f = f23Var.b;
        float f2 = f23Var.d;
        float f3 = f23Var.a;
        float f4 = f23Var.c;
        if (i == 3) {
            float f5 = f23Var2.c;
            float f6 = f23Var2.a;
            if ((f5 > f4 || f6 >= f4) && f6 > f3) {
                return true;
            }
        } else if (i == 4) {
            float f7 = f23Var2.a;
            float f8 = f23Var2.c;
            if ((f7 < f3 || f8 <= f3) && f8 < f4) {
                return true;
            }
        } else if (i == 5) {
            float f9 = f23Var2.d;
            float f10 = f23Var2.b;
            if ((f9 > f2 || f10 >= f2) && f10 > f) {
                return true;
            }
        } else {
            if (i != 6) {
                xw.p("This function should only be used for 2-D focus search");
                return false;
            }
            float f11 = f23Var2.b;
            float f12 = f23Var2.d;
            if ((f11 < f || f12 <= f) && f12 < f2) {
                return true;
            }
        }
        return false;
    }

    public abstract void s(hj3 hj3Var, float f, float f2);
}
