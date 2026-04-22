package defpackage;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.tombayley.volumepanel.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yc0 {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(ib.T0, 6);
        sparseIntArray.append(ib.U0, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(ib.g1, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(ib.h1, 14);
        sparseIntArray.append(ib.V0, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(ib.W0, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(ib.W0, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(ib.g1, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(ib.h1, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(ib.V0, 83);
        sparseIntArray2.append(ib.K0, 84);
        sparseIntArray2.append(ib.U0, 85);
        sparseIntArray2.append(ib.T0, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] d(pq pqVar, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = pqVar.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = qz2.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && pqVar.isInEditMode() && (pqVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) pqVar.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.m;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.m.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public static tc0 e(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        tc0 tc0Var = new tc0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? m03.c : m03.a);
        String[] strArr = wx4.a;
        wc0 wc0Var = tc0Var.b;
        xc0 xc0Var = tc0Var.e;
        vc0 vc0Var = tc0Var.c;
        uc0 uc0Var = tc0Var.d;
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            sc0 sc0Var = new sc0();
            sc0Var.a = new int[10];
            sc0Var.b = new int[10];
            sc0Var.c = 0;
            sc0Var.d = new int[10];
            sc0Var.e = new float[10];
            sc0Var.f = 0;
            sc0Var.g = new int[5];
            sc0Var.h = new String[5];
            sc0Var.i = 0;
            sc0Var.j = new int[4];
            sc0Var.k = new boolean[4];
            sc0Var.l = 0;
            vc0Var.getClass();
            uc0Var.getClass();
            xc0Var.getClass();
            int i3 = 0;
            while (i3 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = indexCount;
                switch (f.get(index)) {
                    case 2:
                        i2 = i3;
                        sc0Var.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.I));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case ib.I0 /* 88 */:
                    case ib.J0 /* 89 */:
                    case ib.L0 /* 90 */:
                    case ib.M0 /* 91 */:
                    case ib.N0 /* 92 */:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = i3;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = i3;
                        sc0Var.c(5, typedArrayObtainStyledAttributes.getString(index));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case 6:
                        i2 = i3;
                        sc0Var.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uc0Var.C));
                        break;
                    case 7:
                        i2 = i3;
                        sc0Var.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uc0Var.D));
                        break;
                    case 8:
                        i2 = i3;
                        sc0Var.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.J));
                        break;
                    case 11:
                        i2 = i3;
                        sc0Var.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.P));
                        break;
                    case 12:
                        i2 = i3;
                        sc0Var.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.Q));
                        break;
                    case 13:
                        i2 = i3;
                        sc0Var.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.M));
                        break;
                    case 14:
                        i2 = i3;
                        sc0Var.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.O));
                        break;
                    case 15:
                        i2 = i3;
                        sc0Var.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.R));
                        break;
                    case 16:
                        i2 = i3;
                        sc0Var.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.N));
                        break;
                    case 17:
                        i2 = i3;
                        sc0Var.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uc0Var.d));
                        break;
                    case 18:
                        i2 = i3;
                        sc0Var.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uc0Var.e));
                        break;
                    case 19:
                        i2 = i3;
                        sc0Var.a(19, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.f));
                        break;
                    case 20:
                        i2 = i3;
                        sc0Var.a(20, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.w));
                        break;
                    case 21:
                        i2 = i3;
                        sc0Var.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, uc0Var.c));
                        break;
                    case 22:
                        i2 = i3;
                        sc0Var.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, wc0Var.a)]);
                        break;
                    case 23:
                        i2 = i3;
                        sc0Var.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, uc0Var.b));
                        break;
                    case 24:
                        i2 = i3;
                        sc0Var.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.F));
                        break;
                    case 27:
                        i2 = i3;
                        sc0Var.b(27, typedArrayObtainStyledAttributes.getInt(index, uc0Var.E));
                        break;
                    case 28:
                        i2 = i3;
                        sc0Var.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.G));
                        break;
                    case 31:
                        i2 = i3;
                        sc0Var.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.K));
                        break;
                    case 34:
                        i2 = i3;
                        sc0Var.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.H));
                        break;
                    case 37:
                        i2 = i3;
                        sc0Var.a(37, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.x));
                        break;
                    case 38:
                        i2 = i3;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, tc0Var.a);
                        tc0Var.a = resourceId;
                        sc0Var.b(38, resourceId);
                        break;
                    case 39:
                        i2 = i3;
                        sc0Var.a(39, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.U));
                        break;
                    case 40:
                        i2 = i3;
                        sc0Var.a(40, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.T));
                        break;
                    case 41:
                        i2 = i3;
                        sc0Var.b(41, typedArrayObtainStyledAttributes.getInt(index, uc0Var.V));
                        break;
                    case 42:
                        i2 = i3;
                        sc0Var.b(42, typedArrayObtainStyledAttributes.getInt(index, uc0Var.W));
                        break;
                    case 43:
                        i2 = i3;
                        sc0Var.a(43, typedArrayObtainStyledAttributes.getFloat(index, wc0Var.c));
                        break;
                    case 44:
                        i2 = i3;
                        sc0Var.d(44, true);
                        sc0Var.a(44, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.m));
                        break;
                    case 45:
                        i2 = i3;
                        sc0Var.a(45, typedArrayObtainStyledAttributes.getFloat(index, xc0Var.b));
                        break;
                    case 46:
                        i2 = i3;
                        sc0Var.a(46, typedArrayObtainStyledAttributes.getFloat(index, xc0Var.c));
                        break;
                    case 47:
                        i2 = i3;
                        sc0Var.a(47, typedArrayObtainStyledAttributes.getFloat(index, xc0Var.d));
                        break;
                    case 48:
                        i2 = i3;
                        sc0Var.a(48, typedArrayObtainStyledAttributes.getFloat(index, xc0Var.e));
                        break;
                    case 49:
                        i2 = i3;
                        sc0Var.a(49, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.f));
                        break;
                    case 50:
                        i2 = i3;
                        sc0Var.a(50, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.g));
                        break;
                    case 51:
                        i2 = i3;
                        sc0Var.a(51, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.i));
                        break;
                    case 52:
                        i2 = i3;
                        sc0Var.a(52, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.j));
                        break;
                    case 53:
                        i2 = i3;
                        sc0Var.a(53, typedArrayObtainStyledAttributes.getDimension(index, xc0Var.k));
                        break;
                    case 54:
                        i2 = i3;
                        sc0Var.b(54, typedArrayObtainStyledAttributes.getInt(index, uc0Var.X));
                        break;
                    case 55:
                        i2 = i3;
                        sc0Var.b(55, typedArrayObtainStyledAttributes.getInt(index, uc0Var.Y));
                        break;
                    case 56:
                        i2 = i3;
                        sc0Var.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.Z));
                        break;
                    case 57:
                        i2 = i3;
                        sc0Var.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.a0));
                        break;
                    case 58:
                        i2 = i3;
                        sc0Var.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.b0));
                        break;
                    case 59:
                        i2 = i3;
                        sc0Var.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.c0));
                        break;
                    case 60:
                        i2 = i3;
                        sc0Var.a(60, typedArrayObtainStyledAttributes.getFloat(index, xc0Var.a));
                        break;
                    case 62:
                        i2 = i3;
                        sc0Var.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.A));
                        break;
                    case 63:
                        i2 = i3;
                        sc0Var.a(63, typedArrayObtainStyledAttributes.getFloat(index, uc0Var.B));
                        break;
                    case 64:
                        i2 = i3;
                        sc0Var.b(64, g(typedArrayObtainStyledAttributes, index, vc0Var.a));
                        break;
                    case 65:
                        i2 = i3;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            sc0Var.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            sc0Var.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case 66:
                        i2 = i3;
                        sc0Var.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = i3;
                        sc0Var.a(67, typedArrayObtainStyledAttributes.getFloat(index, vc0Var.e));
                        break;
                    case 68:
                        i2 = i3;
                        sc0Var.a(68, typedArrayObtainStyledAttributes.getFloat(index, wc0Var.d));
                        break;
                    case 69:
                        i2 = i3;
                        sc0Var.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i2 = i3;
                        sc0Var.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i2 = i3;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = i3;
                        sc0Var.b(72, typedArrayObtainStyledAttributes.getInt(index, uc0Var.f0));
                        break;
                    case 73:
                        i2 = i3;
                        sc0Var.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.g0));
                        break;
                    case 74:
                        i2 = i3;
                        sc0Var.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = i3;
                        sc0Var.d(75, typedArrayObtainStyledAttributes.getBoolean(index, uc0Var.n0));
                        break;
                    case 76:
                        i2 = i3;
                        sc0Var.b(76, typedArrayObtainStyledAttributes.getInt(index, vc0Var.c));
                        break;
                    case 77:
                        i2 = i3;
                        sc0Var.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = i3;
                        sc0Var.b(78, typedArrayObtainStyledAttributes.getInt(index, wc0Var.b));
                        break;
                    case 79:
                        i2 = i3;
                        sc0Var.a(79, typedArrayObtainStyledAttributes.getFloat(index, vc0Var.d));
                        break;
                    case ib.y0 /* 80 */:
                        i2 = i3;
                        sc0Var.d(80, typedArrayObtainStyledAttributes.getBoolean(index, uc0Var.l0));
                        break;
                    case ib.z0 /* 81 */:
                        i2 = i3;
                        sc0Var.d(81, typedArrayObtainStyledAttributes.getBoolean(index, uc0Var.m0));
                        break;
                    case ib.B0 /* 82 */:
                        i2 = i3;
                        sc0Var.b(82, typedArrayObtainStyledAttributes.getInteger(index, vc0Var.b));
                        break;
                    case ib.C0 /* 83 */:
                        i2 = i3;
                        sc0Var.b(83, g(typedArrayObtainStyledAttributes, index, xc0Var.h));
                        break;
                    case ib.D0 /* 84 */:
                        i2 = i3;
                        sc0Var.b(84, typedArrayObtainStyledAttributes.getInteger(index, vc0Var.g));
                        break;
                    case ib.E0 /* 85 */:
                        i2 = i3;
                        sc0Var.a(85, typedArrayObtainStyledAttributes.getFloat(index, vc0Var.f));
                        break;
                    case ib.F0 /* 86 */:
                        i2 = i3;
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            vc0Var.i = resourceId2;
                            sc0Var.b(89, resourceId2);
                            if (vc0Var.i != -1) {
                                sc0Var.b(88, -2);
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            vc0Var.h = string;
                            sc0Var.c(90, string);
                            if (vc0Var.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                vc0Var.i = resourceId3;
                                sc0Var.b(89, resourceId3);
                                sc0Var.b(88, -2);
                            } else {
                                sc0Var.b(88, -1);
                            }
                        } else {
                            sc0Var.b(88, typedArrayObtainStyledAttributes.getInteger(index, vc0Var.i));
                        }
                        break;
                    case ib.G0 /* 87 */:
                        i2 = i3;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case ib.O0 /* 93 */:
                        i2 = i3;
                        sc0Var.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.L));
                        break;
                    case ib.P0 /* 94 */:
                        i2 = i3;
                        sc0Var.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uc0Var.S));
                        break;
                    case ib.p0 /* 95 */:
                        i2 = i3;
                        h(sc0Var, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case ib.A0 /* 96 */:
                        i2 = i3;
                        h(sc0Var, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case ib.H0 /* 97 */:
                        i2 = i3;
                        sc0Var.b(97, typedArrayObtainStyledAttributes.getInt(index, uc0Var.o0));
                        break;
                    case ib.Q0 /* 98 */:
                        i2 = i3;
                        int i6 = ka2.q;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            tc0Var.a = typedArrayObtainStyledAttributes.getResourceId(index, tc0Var.a);
                        }
                        break;
                    case ib.R0 /* 99 */:
                        i2 = i3;
                        sc0Var.d(99, typedArrayObtainStyledAttributes.getBoolean(index, uc0Var.g));
                        break;
                }
                i3 = i2 + 1;
                indexCount = i4;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        vc0Var.getClass();
                        uc0Var.getClass();
                        xc0Var.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        uc0Var.p = g(typedArrayObtainStyledAttributes, index2, uc0Var.p);
                        continue;
                        i7++;
                        break;
                    case 2:
                        i = indexCount2;
                        uc0Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.I);
                        continue;
                        i7++;
                        break;
                    case 3:
                        i = indexCount2;
                        uc0Var.o = g(typedArrayObtainStyledAttributes, index2, uc0Var.o);
                        continue;
                        i7++;
                        break;
                    case 4:
                        i = indexCount2;
                        uc0Var.n = g(typedArrayObtainStyledAttributes, index2, uc0Var.n);
                        continue;
                        i7++;
                        break;
                    case 5:
                        i = indexCount2;
                        uc0Var.y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i7++;
                        break;
                    case 6:
                        i = indexCount2;
                        uc0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, uc0Var.C);
                        continue;
                        i7++;
                        break;
                    case 7:
                        i = indexCount2;
                        uc0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, uc0Var.D);
                        continue;
                        i7++;
                        break;
                    case 8:
                        i = indexCount2;
                        uc0Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.J);
                        continue;
                        i7++;
                        break;
                    case 9:
                        i = indexCount2;
                        uc0Var.v = g(typedArrayObtainStyledAttributes, index2, uc0Var.v);
                        continue;
                        i7++;
                        break;
                    case 10:
                        i = indexCount2;
                        uc0Var.u = g(typedArrayObtainStyledAttributes, index2, uc0Var.u);
                        continue;
                        i7++;
                        break;
                    case 11:
                        i = indexCount2;
                        uc0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.P);
                        continue;
                        i7++;
                        break;
                    case 12:
                        i = indexCount2;
                        uc0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.Q);
                        continue;
                        i7++;
                        break;
                    case 13:
                        i = indexCount2;
                        uc0Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.M);
                        continue;
                        i7++;
                        break;
                    case 14:
                        i = indexCount2;
                        uc0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.O);
                        continue;
                        i7++;
                        break;
                    case 15:
                        i = indexCount2;
                        uc0Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.R);
                        continue;
                        i7++;
                        break;
                    case 16:
                        i = indexCount2;
                        uc0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.N);
                        continue;
                        i7++;
                        break;
                    case 17:
                        i = indexCount2;
                        uc0Var.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, uc0Var.d);
                        continue;
                        i7++;
                        break;
                    case 18:
                        i = indexCount2;
                        uc0Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, uc0Var.e);
                        continue;
                        i7++;
                        break;
                    case 19:
                        i = indexCount2;
                        uc0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.f);
                        continue;
                        i7++;
                        break;
                    case 20:
                        i = indexCount2;
                        uc0Var.w = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.w);
                        continue;
                        i7++;
                        break;
                    case 21:
                        i = indexCount2;
                        uc0Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, uc0Var.c);
                        continue;
                        i7++;
                        break;
                    case 22:
                        i = indexCount2;
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, wc0Var.a);
                        wc0Var.a = i8;
                        wc0Var.a = iArr[i8];
                        continue;
                        i7++;
                        break;
                    case 23:
                        i = indexCount2;
                        uc0Var.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, uc0Var.b);
                        continue;
                        i7++;
                        break;
                    case 24:
                        i = indexCount2;
                        uc0Var.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.F);
                        continue;
                        i7++;
                        break;
                    case 25:
                        i = indexCount2;
                        uc0Var.h = g(typedArrayObtainStyledAttributes, index2, uc0Var.h);
                        continue;
                        i7++;
                        break;
                    case 26:
                        i = indexCount2;
                        uc0Var.i = g(typedArrayObtainStyledAttributes, index2, uc0Var.i);
                        continue;
                        i7++;
                        break;
                    case 27:
                        i = indexCount2;
                        uc0Var.E = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.E);
                        continue;
                        i7++;
                        break;
                    case 28:
                        i = indexCount2;
                        uc0Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.G);
                        continue;
                        i7++;
                        break;
                    case 29:
                        i = indexCount2;
                        uc0Var.j = g(typedArrayObtainStyledAttributes, index2, uc0Var.j);
                        continue;
                        i7++;
                        break;
                    case 30:
                        i = indexCount2;
                        uc0Var.k = g(typedArrayObtainStyledAttributes, index2, uc0Var.k);
                        continue;
                        i7++;
                        break;
                    case 31:
                        i = indexCount2;
                        uc0Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.K);
                        continue;
                        i7++;
                        break;
                    case 32:
                        i = indexCount2;
                        uc0Var.s = g(typedArrayObtainStyledAttributes, index2, uc0Var.s);
                        continue;
                        i7++;
                        break;
                    case 33:
                        i = indexCount2;
                        uc0Var.t = g(typedArrayObtainStyledAttributes, index2, uc0Var.t);
                        continue;
                        i7++;
                        break;
                    case 34:
                        i = indexCount2;
                        uc0Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.H);
                        continue;
                        i7++;
                        break;
                    case 35:
                        i = indexCount2;
                        uc0Var.m = g(typedArrayObtainStyledAttributes, index2, uc0Var.m);
                        continue;
                        i7++;
                        break;
                    case 36:
                        i = indexCount2;
                        uc0Var.l = g(typedArrayObtainStyledAttributes, index2, uc0Var.l);
                        continue;
                        i7++;
                        break;
                    case 37:
                        i = indexCount2;
                        uc0Var.x = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.x);
                        continue;
                        i7++;
                        break;
                    case 38:
                        i = indexCount2;
                        tc0Var.a = typedArrayObtainStyledAttributes.getResourceId(index2, tc0Var.a);
                        continue;
                        i7++;
                        break;
                    case 39:
                        i = indexCount2;
                        uc0Var.U = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.U);
                        continue;
                        i7++;
                        break;
                    case 40:
                        i = indexCount2;
                        uc0Var.T = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.T);
                        continue;
                        i7++;
                        break;
                    case 41:
                        i = indexCount2;
                        uc0Var.V = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.V);
                        continue;
                        i7++;
                        break;
                    case 42:
                        i = indexCount2;
                        uc0Var.W = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.W);
                        continue;
                        i7++;
                        break;
                    case 43:
                        i = indexCount2;
                        wc0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, wc0Var.c);
                        continue;
                        i7++;
                        break;
                    case 44:
                        i = indexCount2;
                        xc0Var.l = true;
                        xc0Var.m = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.m);
                        continue;
                        i7++;
                        break;
                    case 45:
                        i = indexCount2;
                        xc0Var.b = typedArrayObtainStyledAttributes.getFloat(index2, xc0Var.b);
                        continue;
                        i7++;
                        break;
                    case 46:
                        i = indexCount2;
                        xc0Var.c = typedArrayObtainStyledAttributes.getFloat(index2, xc0Var.c);
                        continue;
                        i7++;
                        break;
                    case 47:
                        i = indexCount2;
                        xc0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, xc0Var.d);
                        continue;
                        i7++;
                        break;
                    case 48:
                        i = indexCount2;
                        xc0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, xc0Var.e);
                        continue;
                        i7++;
                        break;
                    case 49:
                        i = indexCount2;
                        xc0Var.f = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.f);
                        continue;
                        i7++;
                        break;
                    case 50:
                        i = indexCount2;
                        xc0Var.g = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.g);
                        continue;
                        i7++;
                        break;
                    case 51:
                        i = indexCount2;
                        xc0Var.i = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.i);
                        continue;
                        i7++;
                        break;
                    case 52:
                        i = indexCount2;
                        xc0Var.j = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.j);
                        continue;
                        i7++;
                        break;
                    case 53:
                        i = indexCount2;
                        xc0Var.k = typedArrayObtainStyledAttributes.getDimension(index2, xc0Var.k);
                        continue;
                        i7++;
                        break;
                    case 54:
                        i = indexCount2;
                        uc0Var.X = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.X);
                        continue;
                        i7++;
                        break;
                    case 55:
                        i = indexCount2;
                        uc0Var.Y = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.Y);
                        continue;
                        i7++;
                        break;
                    case 56:
                        i = indexCount2;
                        uc0Var.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.Z);
                        continue;
                        i7++;
                        break;
                    case 57:
                        i = indexCount2;
                        uc0Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.a0);
                        continue;
                        i7++;
                        break;
                    case 58:
                        i = indexCount2;
                        uc0Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.b0);
                        continue;
                        i7++;
                        break;
                    case 59:
                        i = indexCount2;
                        uc0Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.c0);
                        continue;
                        i7++;
                        break;
                    case 60:
                        i = indexCount2;
                        xc0Var.a = typedArrayObtainStyledAttributes.getFloat(index2, xc0Var.a);
                        continue;
                        i7++;
                        break;
                    case 61:
                        i = indexCount2;
                        uc0Var.z = g(typedArrayObtainStyledAttributes, index2, uc0Var.z);
                        continue;
                        i7++;
                        break;
                    case 62:
                        i = indexCount2;
                        uc0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.A);
                        continue;
                        i7++;
                        break;
                    case 63:
                        i = indexCount2;
                        uc0Var.B = typedArrayObtainStyledAttributes.getFloat(index2, uc0Var.B);
                        continue;
                        i7++;
                        break;
                    case 64:
                        i = indexCount2;
                        vc0Var.a = g(typedArrayObtainStyledAttributes, index2, vc0Var.a);
                        continue;
                        i7++;
                        break;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            vc0Var.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            vc0Var.getClass();
                            i7++;
                        }
                        break;
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        vc0Var.getClass();
                        continue;
                        i7++;
                        break;
                    case 67:
                        i = indexCount2;
                        vc0Var.e = typedArrayObtainStyledAttributes.getFloat(index2, vc0Var.e);
                        break;
                    case 68:
                        i = indexCount2;
                        wc0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, wc0Var.d);
                        break;
                    case 69:
                        i = indexCount2;
                        uc0Var.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        uc0Var.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        uc0Var.f0 = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.f0);
                        break;
                    case 73:
                        i = indexCount2;
                        uc0Var.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.g0);
                        break;
                    case 74:
                        i = indexCount2;
                        uc0Var.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        uc0Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, uc0Var.n0);
                        break;
                    case 76:
                        i = indexCount2;
                        vc0Var.c = typedArrayObtainStyledAttributes.getInt(index2, vc0Var.c);
                        break;
                    case 77:
                        i = indexCount2;
                        uc0Var.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        wc0Var.b = typedArrayObtainStyledAttributes.getInt(index2, wc0Var.b);
                        break;
                    case 79:
                        i = indexCount2;
                        vc0Var.d = typedArrayObtainStyledAttributes.getFloat(index2, vc0Var.d);
                        break;
                    case ib.y0 /* 80 */:
                        i = indexCount2;
                        uc0Var.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, uc0Var.l0);
                        break;
                    case ib.z0 /* 81 */:
                        i = indexCount2;
                        uc0Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, uc0Var.m0);
                        break;
                    case ib.B0 /* 82 */:
                        i = indexCount2;
                        vc0Var.b = typedArrayObtainStyledAttributes.getInteger(index2, vc0Var.b);
                        break;
                    case ib.C0 /* 83 */:
                        i = indexCount2;
                        xc0Var.h = g(typedArrayObtainStyledAttributes, index2, xc0Var.h);
                        break;
                    case ib.D0 /* 84 */:
                        i = indexCount2;
                        vc0Var.g = typedArrayObtainStyledAttributes.getInteger(index2, vc0Var.g);
                        break;
                    case ib.E0 /* 85 */:
                        i = indexCount2;
                        vc0Var.f = typedArrayObtainStyledAttributes.getFloat(index2, vc0Var.f);
                        break;
                    case ib.F0 /* 86 */:
                        i = indexCount2;
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            vc0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i9 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            vc0Var.h = string2;
                            if (string2.indexOf("/") > 0) {
                                vc0Var.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, vc0Var.i);
                        }
                        break;
                    case ib.G0 /* 87 */:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case ib.I0 /* 88 */:
                    case ib.J0 /* 89 */:
                    case ib.L0 /* 90 */:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case ib.M0 /* 91 */:
                        i = indexCount2;
                        uc0Var.q = g(typedArrayObtainStyledAttributes, index2, uc0Var.q);
                        break;
                    case ib.N0 /* 92 */:
                        i = indexCount2;
                        uc0Var.r = g(typedArrayObtainStyledAttributes, index2, uc0Var.r);
                        break;
                    case ib.O0 /* 93 */:
                        i = indexCount2;
                        uc0Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.L);
                        break;
                    case ib.P0 /* 94 */:
                        i = indexCount2;
                        uc0Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, uc0Var.S);
                        break;
                    case ib.p0 /* 95 */:
                        i = indexCount2;
                        h(uc0Var, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i7++;
                        break;
                    case ib.A0 /* 96 */:
                        i = indexCount2;
                        h(uc0Var, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case ib.H0 /* 97 */:
                        i = indexCount2;
                        uc0Var.o0 = typedArrayObtainStyledAttributes.getInt(index2, uc0Var.o0);
                        break;
                }
                i7++;
            }
            if (uc0Var.j0 != null) {
                uc0Var.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return tc0Var;
    }

    public static int g(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc0.h(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void i(nc0 nc0Var, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                i = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        nc0Var.G = str;
    }

    public static String k(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap map;
        String resourceEntryName;
        yc0 yc0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = yc0Var.c;
        HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (yc0Var.b && id == -1) {
                    ki4.g("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (map2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        tc0 tc0Var = (tc0) map2.get(Integer.valueOf(id));
                        if (tc0Var != null) {
                            wc0 wc0Var = tc0Var.b;
                            uc0 uc0Var = tc0Var.d;
                            xc0 xc0Var = tc0Var.e;
                            if (childAt instanceof pq) {
                                uc0Var.h0 = 1;
                                pq pqVar = (pq) childAt;
                                pqVar.setId(id);
                                pqVar.setType(uc0Var.f0);
                                pqVar.setMargin(uc0Var.g0);
                                pqVar.setAllowsGoneWidget(uc0Var.n0);
                                int[] iArr = uc0Var.i0;
                                if (iArr != null) {
                                    pqVar.setReferencedIds(iArr);
                                } else {
                                    String str = uc0Var.j0;
                                    if (str != null) {
                                        int[] iArrD = d(pqVar, str);
                                        uc0Var.i0 = iArrD;
                                        pqVar.setReferencedIds(iArrD);
                                    }
                                }
                            }
                            nc0 nc0Var = (nc0) childAt.getLayoutParams();
                            nc0Var.a();
                            tc0Var.a(nc0Var);
                            HashMap map3 = tc0Var.f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                jc0 jc0Var = (jc0) map3.get(str2);
                                HashSet hashSet3 = hashSet2;
                                String strP = !jc0Var.a ? s82.p("set", str2) : str2;
                                int i3 = i2;
                                try {
                                    int iQ = nm4.q(jc0Var.b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (iQ) {
                                        case 0:
                                            map = map3;
                                            cls.getMethod(strP, cls3).invoke(childAt, Integer.valueOf(jc0Var.c));
                                            break;
                                        case 1:
                                            map = map3;
                                            cls.getMethod(strP, cls2).invoke(childAt, Float.valueOf(jc0Var.d));
                                            break;
                                        case 2:
                                            map = map3;
                                            cls.getMethod(strP, cls3).invoke(childAt, Integer.valueOf(jc0Var.g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(strP, Drawable.class);
                                            map = map3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(jc0Var.g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder sbS = pk4.s(" Custom Attribute \"", str2, "\" not found on ");
                                                sbS.append(cls.getName());
                                                Log.e("TransitionLayout", sbS.toString(), e);
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strP, e);
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder sbS2 = pk4.s(" Custom Attribute \"", str2, "\" not found on ");
                                                sbS2.append(cls.getName());
                                                Log.e("TransitionLayout", sbS2.toString(), e);
                                            }
                                            break;
                                        case 4:
                                            cls.getMethod(strP, CharSequence.class).invoke(childAt, jc0Var.e);
                                            map = map3;
                                            break;
                                        case 5:
                                            cls.getMethod(strP, Boolean.TYPE).invoke(childAt, Boolean.valueOf(jc0Var.f));
                                            map = map3;
                                            break;
                                        case 6:
                                            cls.getMethod(strP, cls2).invoke(childAt, Float.valueOf(jc0Var.d));
                                            map = map3;
                                            break;
                                        case 7:
                                            cls.getMethod(strP, cls3).invoke(childAt, Integer.valueOf(jc0Var.c));
                                            map = map3;
                                            break;
                                        default:
                                            map = map3;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    map = map3;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    map = map3;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    map = map3;
                                }
                                hashSet2 = hashSet3;
                                i2 = i3;
                                map3 = map;
                            }
                            hashSet = hashSet2;
                            i = i2;
                            childAt.setLayoutParams(nc0Var);
                            if (wc0Var.b == 0) {
                                childAt.setVisibility(wc0Var.a);
                            }
                            childAt.setAlpha(wc0Var.c);
                            childAt.setRotation(xc0Var.a);
                            childAt.setRotationX(xc0Var.b);
                            childAt.setRotationY(xc0Var.c);
                            childAt.setScaleX(xc0Var.d);
                            childAt.setScaleY(xc0Var.e);
                            if (xc0Var.h != -1) {
                                if (((View) childAt.getParent()).findViewById(xc0Var.h) != null) {
                                    float bottom = (r0.getBottom() + r0.getTop()) / 2.0f;
                                    float right = (r0.getRight() + r0.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(xc0Var.f)) {
                                    childAt.setPivotX(xc0Var.f);
                                }
                                if (!Float.isNaN(xc0Var.g)) {
                                    childAt.setPivotY(xc0Var.g);
                                }
                            }
                            childAt.setTranslationX(xc0Var.i);
                            childAt.setTranslationY(xc0Var.j);
                            childAt.setTranslationZ(xc0Var.k);
                            if (xc0Var.l) {
                                childAt.setElevation(xc0Var.m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i2 = i + 1;
                yc0Var = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            yc0Var = this;
            hashSet2 = hashSet;
        }
        for (Integer num : hashSet2) {
            tc0 tc0Var2 = (tc0) map2.get(num);
            if (tc0Var2 != null) {
                uc0 uc0Var2 = tc0Var2.d;
                if (uc0Var2.h0 == 1) {
                    Context context = constraintLayout.getContext();
                    pq pqVar2 = new pq(context);
                    pqVar2.a = new int[32];
                    pqVar2.g = new HashMap();
                    pqVar2.c = context;
                    qq qqVar = new qq();
                    qqVar.p0 = new ad0[4];
                    qqVar.q0 = 0;
                    qqVar.r0 = 0;
                    qqVar.s0 = true;
                    qqVar.t0 = 0;
                    qqVar.u0 = false;
                    pqVar2.j = qqVar;
                    pqVar2.d = qqVar;
                    pqVar2.e();
                    pqVar2.setVisibility(8);
                    pqVar2.setId(num.intValue());
                    int[] iArr2 = uc0Var2.i0;
                    if (iArr2 != null) {
                        pqVar2.setReferencedIds(iArr2);
                    } else {
                        String str3 = uc0Var2.j0;
                        if (str3 != null) {
                            int[] iArrD2 = d(pqVar2, str3);
                            uc0Var2.i0 = iArrD2;
                            pqVar2.setReferencedIds(iArrD2);
                        }
                    }
                    pqVar2.setType(uc0Var2.f0);
                    pqVar2.setMargin(uc0Var2.g0);
                    nc0 nc0VarI = ConstraintLayout.i();
                    pqVar2.e();
                    tc0Var2.a(nc0VarI);
                    constraintLayout.addView(pqVar2, nc0VarI);
                }
                if (uc0Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    nc0 nc0VarI2 = ConstraintLayout.i();
                    tc0Var2.a(nc0VarI2);
                    constraintLayout.addView(guideline, nc0VarI2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            constraintLayout.getChildAt(i4);
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap map;
        int i2;
        yc0 yc0Var = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = yc0Var.c;
        map2.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            nc0 nc0Var = (nc0) childAt.getLayoutParams();
            int id = childAt.getId();
            if (yc0Var.b && id == -1) {
                ki4.g("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new tc0());
            }
            tc0 tc0Var = (tc0) map2.get(Integer.valueOf(id));
            if (tc0Var == null) {
                i = childCount;
                map = map2;
                i2 = i3;
            } else {
                wc0 wc0Var = tc0Var.b;
                uc0 uc0Var = tc0Var.d;
                xc0 xc0Var = tc0Var.e;
                i = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i2 = i3;
                HashMap map4 = yc0Var.a;
                for (String str : map4.keySet()) {
                    jc0 jc0Var = (jc0) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new jc0(jc0Var, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new jc0(jc0Var, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbS = pk4.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS.append(cls.getName());
                        Log.e("TransitionLayout", sbS.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbS2 = pk4.s(" Custom Attribute \"", str, "\" not found on ");
                        sbS2.append(cls.getName());
                        Log.e("TransitionLayout", sbS2.toString(), e4);
                    }
                    map4 = map5;
                }
                tc0Var.f = map3;
                tc0Var.a = id;
                uc0Var.h = nc0Var.e;
                uc0Var.i = nc0Var.f;
                uc0Var.j = nc0Var.g;
                uc0Var.k = nc0Var.h;
                uc0Var.l = nc0Var.i;
                uc0Var.m = nc0Var.j;
                uc0Var.n = nc0Var.k;
                uc0Var.o = nc0Var.l;
                uc0Var.p = nc0Var.m;
                uc0Var.q = nc0Var.n;
                uc0Var.r = nc0Var.o;
                uc0Var.s = nc0Var.s;
                uc0Var.t = nc0Var.t;
                uc0Var.u = nc0Var.u;
                uc0Var.v = nc0Var.v;
                uc0Var.w = nc0Var.E;
                uc0Var.x = nc0Var.F;
                uc0Var.y = nc0Var.G;
                uc0Var.z = nc0Var.p;
                uc0Var.A = nc0Var.q;
                uc0Var.B = nc0Var.r;
                uc0Var.C = nc0Var.T;
                uc0Var.D = nc0Var.U;
                uc0Var.E = nc0Var.V;
                uc0Var.f = nc0Var.c;
                uc0Var.d = nc0Var.a;
                uc0Var.e = nc0Var.b;
                uc0Var.b = ((ViewGroup.MarginLayoutParams) nc0Var).width;
                uc0Var.c = ((ViewGroup.MarginLayoutParams) nc0Var).height;
                uc0Var.F = ((ViewGroup.MarginLayoutParams) nc0Var).leftMargin;
                uc0Var.G = ((ViewGroup.MarginLayoutParams) nc0Var).rightMargin;
                uc0Var.H = ((ViewGroup.MarginLayoutParams) nc0Var).topMargin;
                uc0Var.I = ((ViewGroup.MarginLayoutParams) nc0Var).bottomMargin;
                uc0Var.L = nc0Var.D;
                uc0Var.T = nc0Var.I;
                uc0Var.U = nc0Var.H;
                uc0Var.W = nc0Var.K;
                uc0Var.V = nc0Var.J;
                uc0Var.l0 = nc0Var.W;
                uc0Var.m0 = nc0Var.X;
                uc0Var.X = nc0Var.L;
                uc0Var.Y = nc0Var.M;
                uc0Var.Z = nc0Var.P;
                uc0Var.a0 = nc0Var.Q;
                uc0Var.b0 = nc0Var.N;
                uc0Var.c0 = nc0Var.O;
                uc0Var.d0 = nc0Var.R;
                uc0Var.e0 = nc0Var.S;
                uc0Var.k0 = nc0Var.Y;
                uc0Var.N = nc0Var.x;
                uc0Var.P = nc0Var.z;
                uc0Var.M = nc0Var.w;
                uc0Var.O = nc0Var.y;
                uc0Var.R = nc0Var.A;
                uc0Var.Q = nc0Var.B;
                uc0Var.S = nc0Var.C;
                uc0Var.o0 = nc0Var.Z;
                uc0Var.J = nc0Var.getMarginEnd();
                uc0Var.K = nc0Var.getMarginStart();
                wc0Var.a = childAt.getVisibility();
                wc0Var.c = childAt.getAlpha();
                xc0Var.a = childAt.getRotation();
                xc0Var.b = childAt.getRotationX();
                xc0Var.c = childAt.getRotationY();
                xc0Var.d = childAt.getScaleX();
                xc0Var.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    xc0Var.f = pivotX;
                    xc0Var.g = pivotY;
                }
                xc0Var.i = childAt.getTranslationX();
                xc0Var.j = childAt.getTranslationY();
                xc0Var.k = childAt.getTranslationZ();
                if (xc0Var.l) {
                    xc0Var.m = childAt.getElevation();
                }
                if (childAt instanceof pq) {
                    pq pqVar = (pq) childAt;
                    uc0Var.n0 = pqVar.getAllowsGoneWidget();
                    uc0Var.i0 = pqVar.getReferencedIds();
                    uc0Var.f0 = pqVar.getType();
                    uc0Var.g0 = pqVar.getMargin();
                }
            }
            i3 = i2 + 1;
            yc0Var = this;
            childCount = i;
            map2 = map;
        }
    }

    public final void c(int i, int i2) {
        Integer numValueOf = Integer.valueOf(R.id.premium_overlay_widget);
        HashMap map = this.c;
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new tc0());
        }
        tc0 tc0Var = (tc0) map.get(numValueOf);
        if (tc0Var == null) {
        }
        uc0 uc0Var = tc0Var.d;
        switch (i) {
            case 1:
                if (i2 == 1) {
                    uc0Var.h = 0;
                    uc0Var.i = -1;
                } else if (i2 != 2) {
                    jd0.e(k(i2), " undefined", "Left to ");
                } else {
                    uc0Var.i = 0;
                    uc0Var.h = -1;
                }
                uc0Var.F = 0;
                break;
            case 2:
                if (i2 == 1) {
                    uc0Var.j = 0;
                    uc0Var.k = -1;
                } else if (i2 != 2) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.k = 0;
                    uc0Var.j = -1;
                }
                uc0Var.G = 0;
                break;
            case 3:
                if (i2 == 3) {
                    uc0Var.l = 0;
                    uc0Var.m = -1;
                    uc0Var.p = -1;
                    uc0Var.q = -1;
                    uc0Var.r = -1;
                } else if (i2 != 4) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.m = 0;
                    uc0Var.l = -1;
                    uc0Var.p = -1;
                    uc0Var.q = -1;
                    uc0Var.r = -1;
                }
                uc0Var.H = 0;
                break;
            case 4:
                if (i2 == 4) {
                    uc0Var.o = 0;
                    uc0Var.n = -1;
                    uc0Var.p = -1;
                    uc0Var.q = -1;
                    uc0Var.r = -1;
                } else if (i2 != 3) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.n = 0;
                    uc0Var.o = -1;
                    uc0Var.p = -1;
                    uc0Var.q = -1;
                    uc0Var.r = -1;
                }
                uc0Var.I = 0;
                break;
            case 5:
                if (i2 == 5) {
                    uc0Var.p = 0;
                    uc0Var.o = -1;
                    uc0Var.n = -1;
                    uc0Var.l = -1;
                    uc0Var.m = -1;
                } else if (i2 == 3) {
                    uc0Var.q = 0;
                    uc0Var.o = -1;
                    uc0Var.n = -1;
                    uc0Var.l = -1;
                    uc0Var.m = -1;
                } else if (i2 != 4) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.r = 0;
                    uc0Var.o = -1;
                    uc0Var.n = -1;
                    uc0Var.l = -1;
                    uc0Var.m = -1;
                }
                break;
            case 6:
                if (i2 == 6) {
                    uc0Var.t = 0;
                    uc0Var.s = -1;
                } else if (i2 != 7) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.s = 0;
                    uc0Var.t = -1;
                }
                uc0Var.K = 0;
                break;
            case 7:
                if (i2 == 7) {
                    uc0Var.v = 0;
                    uc0Var.u = -1;
                } else if (i2 != 6) {
                    jd0.e(k(i2), " undefined", "right to ");
                } else {
                    uc0Var.u = 0;
                    uc0Var.v = -1;
                }
                uc0Var.J = 0;
                break;
            default:
                xw.j(k(i), " to ", k(i2), " unknown");
                break;
        }
    }

    public final void f(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    tc0 tc0VarE = e(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        tc0VarE.d.a = true;
                    }
                    this.c.put(Integer.valueOf(tc0VarE.a), tc0VarE);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }

    public final void j(float f2) {
        Integer numValueOf = Integer.valueOf(R.id.expand_btn);
        HashMap map = this.c;
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new tc0());
        }
        ((tc0) map.get(numValueOf)).d.x = f2;
    }
}
