package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vj {
    public final TextView a;
    public du b;
    public du c;
    public du d;
    public du e;
    public du f;
    public du g;
    public du h;
    public final dk i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public vj(TextView textView) {
        this.a = textView;
        this.i = new dk(textView);
    }

    public static du c(Context context, ui uiVar, int i) {
        ColorStateList colorStateListG;
        synchronized (uiVar) {
            colorStateListG = uiVar.a.g(context, i);
        }
        if (colorStateListG == null) {
            return null;
        }
        du duVar = new du();
        duVar.b = true;
        duVar.c = colorStateListG;
        return duVar;
    }

    public final void a(Drawable drawable, du duVar) {
        if (drawable == null || duVar == null) {
            return;
        }
        ui.e(drawable, duVar, this.a.getDrawableState());
    }

    public final void b() {
        du duVar = this.b;
        TextView textView = this.a;
        if (duVar != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        du duVar = this.h;
        if (duVar != null) {
            return (ColorStateList) duVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        du duVar = this.h;
        if (duVar != null) {
            return (PorterDuff.Mode) duVar.d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, w03.x);
        jo2 jo2Var = new jo2(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, jo2Var);
        if (Build.VERSION.SDK_INT >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            tj.d(textView, string);
        }
        jo2Var.A();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(int i, int i2, int i3, int i4) {
        dk dkVar = this.i;
        if (dkVar.j()) {
            DisplayMetrics displayMetrics = dkVar.j.getResources().getDisplayMetrics();
            dkVar.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (dkVar.h()) {
                dkVar.a();
            }
        }
    }

    public final void i(int[] iArr, int i) {
        dk dkVar = this.i;
        if (dkVar.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = dkVar.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                dkVar.f = dk.b(iArrCopyOf);
                if (!dkVar.i()) {
                    ki4.f(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                dkVar.g = false;
            }
            if (dkVar.h()) {
                dkVar.a();
            }
        }
    }

    public final void j(int i) {
        dk dkVar = this.i;
        if (dkVar.j()) {
            if (i == 0) {
                dkVar.a = 0;
                dkVar.d = -1.0f;
                dkVar.e = -1.0f;
                dkVar.c = -1.0f;
                dkVar.f = new int[0];
                dkVar.b = false;
                return;
            }
            if (i != 1) {
                xw.l(pk4.k(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = dkVar.j.getResources().getDisplayMetrics();
            dkVar.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (dkVar.h()) {
                dkVar.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new du();
        }
        du duVar = this.h;
        duVar.c = colorStateList;
        duVar.b = colorStateList != null;
        this.b = duVar;
        this.c = duVar;
        this.d = duVar;
        this.e = duVar;
        this.f = duVar;
        this.g = duVar;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new du();
        }
        du duVar = this.h;
        duVar.d = mode;
        duVar.a = mode != null;
        this.b = duVar;
        this.c = duVar;
        this.d = duVar;
        this.e = duVar;
        this.f = duVar;
        this.g = duVar;
    }

    public final void m(Context context, jo2 jo2Var) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) jo2Var.b;
        this.j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.k = i3;
            if (i3 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.k;
        int i7 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceS = jo2Var.s(i5, this.j, new qj(this, i6, i7, new WeakReference(this.a)));
                if (typefaceS != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = typefaceS;
                    } else {
                        this.l = uj.a(Typeface.create(typefaceS, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = uj.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
