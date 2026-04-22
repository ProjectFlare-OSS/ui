package defpackage;

import ads_mobile_sdk.c33;
import ads_mobile_sdk.h32;
import ads_mobile_sdk.p23;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n95 {
    public static Boolean a;
    public static final n9 c;
    public static final n9 d;
    public static final n9 e;
    public static final n9 f;
    public static final n9 g;
    public static final ul5 b = new ul5(28);
    public static final ii4 h = new ii4(13);
    public static final ii4 i = new ii4(0);

    static {
        int i2 = 7;
        c = new n9("STATE_REG", i2);
        d = new n9("STATE_COMPLETED", i2);
        e = new n9("STATE_CANCELLED", i2);
        f = new n9("NO_RESULT", i2);
        g = new n9("PARAM_CLAUSE_0", i2);
    }

    public static int A(Context context, TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? context.getColor(i2) : typedValue.data;
    }

    public static void B(LinkedList linkedList, Context context) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            switch (((o44) it.next()).ordinal()) {
                case 0:
                    linkedList2.add("slider_type_media");
                    break;
                case 1:
                    linkedList2.add("slider_type_ring");
                    break;
                case 2:
                    linkedList2.add("slider_type_notification");
                    break;
                case 3:
                    linkedList2.add("slider_type_alarm");
                    break;
                case 4:
                    linkedList2.add("slider_type_brightness");
                    break;
                case 5:
                    linkedList2.add("slider_type_system");
                    break;
                case 6:
                    linkedList2.add("slider_type_cast");
                    break;
                case 7:
                    linkedList2.add("slider_type_voice_call");
                    break;
                case 8:
                    linkedList2.add("slider_type_voice_call_bluetooth");
                    break;
                default:
                    ki4.a();
                    return;
            }
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putString("slider_types_enabled", l50.T(linkedList2, ",", null, null, 0, null, 62)).apply();
    }

    public static final void C(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static void D(Context context, zb1 zb1Var) {
        String string;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.dialog_gradient_type, (ViewGroup) null, false);
        int i2 = R.id.seekbar_animation_speed;
        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_animation_speed);
        if (advancedSeekBarLayout != null) {
            i2 = R.id.types_list;
            LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.types_list);
            if (linearLayout != null) {
                d42 d42Var = new d42(context);
                d42Var.y(R.string.accent_gradient_animation);
                ((wa) d42Var.c).t = (ScrollView) viewInflate;
                d42Var.t(android.R.string.ok, null);
                ab abVarD = d42Var.d();
                ArrayList arrayListG = zb1Var.g();
                ArrayList arrayListE = ei4.e(z2.a, z2.b, z2.c);
                long jD = zb1Var.d();
                LinkedList linkedList = new LinkedList();
                int size = arrayListE.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListE.get(i3);
                    i3++;
                    z2 z2Var = (z2) obj;
                    ec1 ec1Var = new ec1(arrayListG, z2Var, jD);
                    ArrayList arrayList = arrayListG;
                    ArrayList arrayList2 = arrayListE;
                    int i4 = size;
                    View viewInflate2 = layoutInflaterFrom.inflate(R.layout.dialog_gradient_type_item, (ViewGroup) null, false);
                    int i5 = R.id.gradient_preview_card;
                    if (((CardView) jg0.l(viewInflate2, R.id.gradient_preview_card)) != null) {
                        AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate2, R.id.gradient_preview_holder);
                        if (appCompatImageView != null) {
                            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate2, R.id.title);
                            if (appCompatTextView != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2;
                                LayoutInflater layoutInflater = layoutInflaterFrom;
                                constraintLayout.setOnClickListener(new bq(z2Var, zb1Var, abVarD));
                                int iOrdinal = z2Var.ordinal();
                                if (iOrdinal == 0) {
                                    string = context.getString(R.string.accent_gradient_type_none);
                                    string.getClass();
                                } else if (iOrdinal == 1) {
                                    string = context.getString(R.string.accent_gradient_type_reflect);
                                    string.getClass();
                                } else if (iOrdinal != 2) {
                                    ki4.a();
                                    return;
                                } else {
                                    string = context.getString(R.string.accent_gradient_type_pulse);
                                    string.getClass();
                                }
                                appCompatTextView.setText(string);
                                hn3 hn3Var = new hn3();
                                hn3Var.c(ec1Var);
                                linkedList.add(hn3Var);
                                appCompatImageView.setImageDrawable(hn3Var);
                                linearLayout.addView(constraintLayout);
                                size = i4;
                                arrayListG = arrayList;
                                arrayListE = arrayList2;
                                layoutInflaterFrom = layoutInflater;
                            } else {
                                i5 = R.id.title;
                            }
                        } else {
                            i5 = R.id.gradient_preview_holder;
                        }
                    }
                    ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i5)));
                    return;
                }
                advancedSeekBarLayout.setProgress((int) jD);
                advancedSeekBarLayout.setSeekBarChangeListener(new ac1(zb1Var, linkedList));
                d5 d5Var = new d5(21, linkedList);
                abVarD.setOnCancelListener(new m0(3, d5Var));
                abVarD.setOnDismissListener(new n0(4, d5Var));
                abVarD.show();
                return;
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    public static byte[] E(byte[] bArr) {
        int length = 0;
        while (length < bArr.length && bArr[length] == 0) {
            length++;
        }
        if (length == bArr.length) {
            length = bArr.length - 1;
        }
        int i2 = (bArr[length] & 128) == 128 ? 1 : 0;
        byte[] bArr2 = new byte[(bArr.length - length) + i2];
        System.arraycopy(bArr, length, bArr2, i2, bArr.length - length);
        return bArr2;
    }

    public static int F(byte[] bArr, int i2, pl plVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return G(b2, bArr, i3, plVar);
        }
        plVar.a = b2;
        return i3;
    }

    public static int G(int i2, byte[] bArr, int i3, pl plVar) {
        byte b2 = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b2 >= 0) {
            plVar.a = i5 | (b2 << 7);
            return i4;
        }
        int i6 = i5 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            plVar.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            plVar.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            plVar.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                plVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int H(byte[] bArr, int i2, pl plVar) {
        long j = bArr[i2];
        int i3 = i2 + 1;
        if (j >= 0) {
            plVar.b = j;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j2 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        plVar.b = j2;
        return i4;
    }

    public static int I(int i2, byte[] bArr) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static long J(int i2, byte[] bArr) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public static int K(byte[] bArr, int i2, pl plVar) throws dq5 {
        int iF = F(bArr, i2, plVar);
        int i3 = plVar.a;
        if (i3 < 0) {
            ki4.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 == 0) {
            plVar.c = "";
            return iF;
        }
        int i4 = zs5.a;
        int length = bArr.length;
        if ((((length - iF) - i3) | iF | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iF), Integer.valueOf(i3)));
        }
        int i5 = iF + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (iF < i5) {
            byte b2 = bArr[iF];
            if (b2 < 0) {
                break;
            }
            iF++;
            cArr[i6] = (char) b2;
            i6++;
        }
        while (iF < i5) {
            int i7 = iF + 1;
            byte b3 = bArr[iF];
            if (b3 >= 0) {
                cArr[i6] = (char) b3;
                i6++;
                iF = i7;
                while (iF < i5) {
                    byte b4 = bArr[iF];
                    if (b4 >= 0) {
                        iF++;
                        cArr[i6] = (char) b4;
                        i6++;
                    }
                }
            } else {
                if (b3 >= -32) {
                    if (b3 >= -16) {
                        if (i7 >= i5 - 2) {
                            ki4.v("Protocol message had invalid UTF-8.");
                            return 0;
                        }
                        byte b5 = bArr[i7];
                        int i8 = iF + 3;
                        byte b6 = bArr[iF + 2];
                        iF += 4;
                        byte b7 = bArr[i8];
                        if (!a74.M(b5)) {
                            if ((((b5 + 112) + (b3 << 28)) >> 30) == 0 && !a74.M(b6) && !a74.M(b7)) {
                                int i9 = ((b5 & 63) << 12) | ((b3 & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                                cArr[i6] = (char) ((i9 >>> 10) + 55232);
                                cArr[i6 + 1] = (char) ((i9 & 1023) + 56320);
                                i6 += 2;
                            }
                        }
                        ki4.v("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    if (i7 >= i5 - 1) {
                        ki4.v("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    int i10 = i6 + 1;
                    int i11 = iF + 2;
                    byte b8 = bArr[i7];
                    iF += 3;
                    byte b9 = bArr[i11];
                    if (!a74.M(b8)) {
                        if (b3 == -32) {
                            if (b8 >= -96) {
                                b3 = -32;
                            }
                        }
                        if (b3 == -19) {
                            if (b8 < -96) {
                                b3 = -19;
                            }
                        }
                        if (!a74.M(b9)) {
                            cArr[i6] = (char) (((b8 & 63) << 6) | ((b3 & 15) << 12) | (b9 & 63));
                            i6 = i10;
                        }
                    }
                    ki4.v("Protocol message had invalid UTF-8.");
                    return 0;
                }
                if (i7 >= i5) {
                    ki4.v("Protocol message had invalid UTF-8.");
                    return 0;
                }
                int i12 = i6 + 1;
                iF += 2;
                byte b10 = bArr[i7];
                if (b3 < -62 || a74.M(b10)) {
                    ki4.v("Protocol message had invalid UTF-8.");
                    return 0;
                }
                cArr[i6] = (char) ((b10 & 63) | ((b3 & 31) << 6));
                i6 = i12;
            }
        }
        plVar.c = new String(cArr, 0, i6);
        return i5;
    }

    public static int L(byte[] bArr, int i2, pl plVar) throws dq5 {
        int iF = F(bArr, i2, plVar);
        int i3 = plVar.a;
        if (i3 < 0) {
            ki4.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iF) {
            ki4.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            plVar.c = bo5.c;
            return iF;
        }
        plVar.c = bo5.e(bArr, iF, i3);
        return iF + i3;
    }

    public static int M(Object obj, pr5 pr5Var, byte[] bArr, int i2, int i3, pl plVar) throws dq5 {
        int iG = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iG = G(i4, bArr, iG, plVar);
            i4 = plVar.a;
        }
        int i5 = iG;
        if (i4 < 0 || i4 > i3 - i5) {
            ki4.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = plVar.d + 1;
        plVar.d = i6;
        if (i6 >= 100) {
            ki4.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i7 = i5 + i4;
        pr5Var.g(obj, bArr, i5, i7, plVar);
        plVar.d--;
        plVar.c = obj;
        return i7;
    }

    public static int N(Object obj, pr5 pr5Var, byte[] bArr, int i2, int i3, int i4, pl plVar) throws dq5 {
        er5 er5Var = (er5) pr5Var;
        int i5 = plVar.d + 1;
        plVar.d = i5;
        if (i5 >= 100) {
            ki4.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iT = er5Var.t(obj, bArr, i2, i3, i4, plVar);
        plVar.d--;
        plVar.c = obj;
        return iT;
    }

    public static int O(int i2, byte[] bArr, int i3, int i4, zp5 zp5Var, pl plVar) {
        op5 op5Var = (op5) zp5Var;
        int iF = F(bArr, i3, plVar);
        op5Var.d(plVar.a);
        while (iF < i4) {
            int iF2 = F(bArr, iF, plVar);
            if (i2 != plVar.a) {
                break;
            }
            iF = F(bArr, iF2, plVar);
            op5Var.d(plVar.a);
        }
        return iF;
    }

    public static int P(byte[] bArr, int i2, zp5 zp5Var, pl plVar) throws dq5 {
        op5 op5Var = (op5) zp5Var;
        int iF = F(bArr, i2, plVar);
        int i3 = plVar.a + iF;
        while (iF < i3) {
            iF = F(bArr, iF, plVar);
            op5Var.d(plVar.a);
        }
        if (iF == i3) {
            return iF;
        }
        ki4.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int Q(pr5 pr5Var, int i2, byte[] bArr, int i3, int i4, zp5 zp5Var, pl plVar) throws dq5 {
        mp5 mp5VarF = pr5Var.f();
        pr5 pr5Var2 = pr5Var;
        byte[] bArr2 = bArr;
        int i5 = i4;
        pl plVar2 = plVar;
        int iM = M(mp5VarF, pr5Var2, bArr2, i3, i5, plVar2);
        pr5Var2.e(mp5VarF);
        plVar2.c = mp5VarF;
        zp5Var.add(mp5VarF);
        while (iM < i5) {
            pl plVar3 = plVar2;
            int i6 = i5;
            int iF = F(bArr2, iM, plVar3);
            if (i2 != plVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            pr5 pr5Var3 = pr5Var2;
            mp5 mp5VarF2 = pr5Var3.f();
            iM = M(mp5VarF2, pr5Var3, bArr3, iF, i6, plVar3);
            pr5Var2 = pr5Var3;
            bArr2 = bArr3;
            i5 = i6;
            plVar2 = plVar3;
            pr5Var2.e(mp5VarF2);
            plVar2.c = mp5VarF2;
            zp5Var.add(mp5VarF2);
        }
        return iM;
    }

    public static int R(int i2, byte[] bArr, int i3, int i4, ks5 ks5Var, pl plVar) throws dq5 {
        if ((i2 >>> 3) == 0) {
            ki4.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iH = H(bArr, i3, plVar);
            ks5Var.d(i2, Long.valueOf(plVar.b));
            return iH;
        }
        if (i5 == 1) {
            ks5Var.d(i2, Long.valueOf(J(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iF = F(bArr, i3, plVar);
            int i6 = plVar.a;
            if (i6 < 0) {
                ki4.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iF) {
                ki4.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                ks5Var.d(i2, bo5.c);
            } else {
                ks5Var.d(i2, bo5.e(bArr, iF, i6));
            }
            return iF + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                ks5Var.d(i2, Integer.valueOf(I(i3, bArr)));
                return i3 + 4;
            }
            ki4.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        ks5 ks5VarA = ks5.a();
        int i8 = plVar.d + 1;
        plVar.d = i8;
        if (i8 >= 100) {
            ki4.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i9 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int iF2 = F(bArr, i3, plVar);
            int i10 = plVar.a;
            if (i10 == i7) {
                i9 = i10;
                i3 = iF2;
                break;
            }
            i3 = R(i10, bArr, iF2, i4, ks5VarA, plVar);
            i9 = i10;
        }
        plVar.d--;
        if (i3 > i4 || i9 != i7) {
            ki4.v("Failed to parse the message.");
            return 0;
        }
        ks5Var.d(i2, ks5VarA);
        return i3;
    }

    public static int S(int i2, byte[] bArr, int i3, int i4, pl plVar) throws dq5 {
        if ((i2 >>> 3) == 0) {
            ki4.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return H(bArr, i3, plVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return F(bArr, i3, plVar) + plVar.a;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            ki4.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = F(bArr, i3, plVar);
            i7 = plVar.a;
            if (i7 == i6) {
                break;
            }
            i3 = S(i7, bArr, i3, i4, plVar);
        }
        if (i3 <= i4 && i7 == i6) {
            return i3;
        }
        ki4.v("Failed to parse the message.");
        return 0;
    }

    public static h32 a(Exception exc, Exception exc2) {
        exc.getClass();
        p23 p23VarA = c33.a();
        p23VarA.a(exc2);
        return p23VarA.e();
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        return str.contains("generic") || str.contains("emulator") || Build.HARDWARE.contains("ranchu");
    }

    public static final void c(int i2) {
        new Integer(i2);
    }

    public static void d(String str, boolean z) {
        if (z) {
            return;
        }
        xw.l(str);
    }

    public static void e(boolean z) {
        if (z) {
            return;
        }
        m23.h();
    }

    public static void f(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            pk4.u(sb, "Must be called on ", name2, " thread, but got ", name);
            ms1.n(sb, ".");
        }
    }

    public static void g(String str) {
        if (TextUtils.isEmpty(str)) {
            xw.l("Given String is empty or null");
        }
    }

    public static void h(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            xw.l(str2);
        }
    }

    public static void i(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        xw.p(str);
    }

    public static void j(Object obj) {
        if (obj != null) {
            return;
        }
        ki4.q("null reference");
    }

    public static void k(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ki4.q(str);
    }

    public static void l(String str, boolean z) {
        if (z) {
            return;
        }
        xw.p(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static LinkedList m(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            switch (str.hashCode()) {
                case -2012743912:
                    if (str.equals("slider_type_brightness")) {
                        linkedList.add(o44.e);
                    }
                    break;
                case -1030177294:
                    if (str.equals("slider_type_notification")) {
                        linkedList.add(o44.c);
                    }
                    break;
                case -664511807:
                    if (str.equals("slider_type_voice_call_bluetooth")) {
                        linkedList.add(o44.i);
                    }
                    break;
                case 29609770:
                    if (str.equals("slider_type_alarm")) {
                        linkedList.add(o44.d);
                    }
                    break;
                case 40486077:
                    if (str.equals("slider_type_media")) {
                        linkedList.add(o44.a);
                    }
                    break;
                case 118688786:
                    if (str.equals("slider_type_voice_call")) {
                        linkedList.add(o44.h);
                    }
                    break;
                case 693741382:
                    if (str.equals("slider_type_cast")) {
                        linkedList.add(o44.g);
                    }
                    break;
                case 694195767:
                    if (str.equals("slider_type_ring")) {
                        linkedList.add(o44.b);
                    }
                    break;
                case 1445771382:
                    if (str.equals("slider_type_system")) {
                        linkedList.add(o44.f);
                    }
                    break;
            }
        }
        return linkedList;
    }

    public static m64 n(byte[] bArr, int i2, int i3) {
        return new m64(0, ByteBuffer.wrap(bArr, i2, i3).slice());
    }

    public static final p83 o(Context context, Class cls, String str) {
        context.getClass();
        if (bs3.U(str)) {
            xw.l("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!str.equals(":memory:")) {
            return new p83(context, cls, str);
        }
        xw.l("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static boolean p(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String q(iy iyVar) {
        StringBuilder sb = new StringBuilder(iyVar.size());
        for (int i2 = 0; i2 < iyVar.size(); i2++) {
            byte b2 = iyVar.b(i2);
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

    public static int r(int i2, Context context, String str) {
        TypedValue typedValueZ = k85.z(context, i2);
        if (typedValueZ != null) {
            return A(context, typedValueZ);
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i2)));
    }

    public static final int s(Cursor cursor, String str) {
        String strJ0;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    columnNames.getClass();
                    String strConcat = ".".concat(str);
                    String strO = s82.o('`', ".", str);
                    int length = columnNames.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < length) {
                        String str2 = columnNames[i3];
                        int i4 = i2 + 1;
                        if (str2.length() >= str.length() + 2 && (is3.F(str2, strConcat, false) || (str2.charAt(0) == '`' && is3.F(str2, strO, false)))) {
                            columnIndex = i2;
                            break;
                        }
                        i3++;
                        i2 = i4;
                    }
                    columnIndex = -1;
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            columnNames2.getClass();
            strJ0 = bm.j0(columnNames2, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strJ0 = "unknown";
        }
        tk3.m("column '", str, "' does not exist. Available columns: ", strJ0);
        return 0;
    }

    public static ECParameterSpec t(tu0 tu0Var) throws NoSuchAlgorithmException {
        int iOrdinal = tu0Var.ordinal();
        if (iOrdinal == 0) {
            return wu0.a;
        }
        if (iOrdinal == 1) {
            return wu0.b;
        }
        if (iOrdinal == 2) {
            return wu0.c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:" + tu0Var);
    }

    public static LinkedList u(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("slider_types_enabled", null);
        return m(string != null ? bs3.d0(string, 6, new String[]{","}) : ei4.s("slider_type_media", "slider_type_ring", "slider_type_alarm", "slider_type_voice_call"));
    }

    public static Object v(List list) {
        Object next;
        if (!(list instanceof List)) {
            Iterator it = list.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            return list2.get(list2.size() - 1);
        }
        tk3.h();
        return null;
    }

    public static int w(int i2, float f2) {
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(f2, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static int x(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        if (i2 == 512) {
            return 9;
        }
        xw.l(pk4.k(i2, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static boolean y(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (bArr.length < 8 || bArr[0] != 48) {
            return false;
        }
        int i6 = bArr[1] & 255;
        if (i6 == 129) {
            i6 = bArr[2] & 255;
            if (i6 < 128) {
                return false;
            }
            i2 = 2;
        } else {
            if (i6 == 128 || i6 > 129) {
                return false;
            }
            i2 = 1;
        }
        if (i6 != (bArr.length - 1) - i2 || bArr[i2 + 1] != 2 || (i5 = (i4 = i2 + 3 + (i3 = bArr[i2 + 2] & 255)) + 1) >= bArr.length || i3 == 0) {
            return false;
        }
        int i7 = i2 + 3;
        byte b2 = bArr[i7];
        if ((b2 & 255) >= 128) {
            return false;
        }
        if ((i3 > 1 && b2 == 0 && (bArr[i2 + 4] & 255) < 128) || bArr[i7 + i3] != 2) {
            return false;
        }
        int i8 = bArr[i5] & 255;
        if (i4 + 2 + i8 != bArr.length || i8 == 0) {
            return false;
        }
        byte b3 = bArr[i2 + 5 + i3];
        if ((b3 & 255) >= 128) {
            return false;
        }
        return i8 <= 1 || b3 != 0 || (bArr[(i2 + 6) + i3] & 255) >= 128;
    }

    public static int z(int i2, float f2, int i3) {
        return x60.d(x60.f(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }
}
