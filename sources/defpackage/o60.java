package defpackage;

import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.jaredrummler.android.colorpicker.ColorPickerView;
import com.jaredrummler.android.colorpicker.ColorPreferenceCompat;
import com.tombayley.volumepanel.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class o60 extends to0 implements r60, TextWatcher {
    public static final int[] F0 = {-769226, -1499549, -54125, -6543440, -10011977, -12627531, -14575885, -16537100, -16728876, -16738680, -11751600, -7617718, -3285959, -5317, -16121, -26624, -8825528, -10453621, -6381922};
    public boolean A0;
    public int B0;
    public boolean C0;
    public int D0;
    public final i60 E0 = new i60(0, this);
    public ColorPreferenceCompat l0;
    public FrameLayout m0;
    public int[] n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r0;
    public int s0;
    public g60 t0;
    public LinearLayout u0;
    public SeekBar v0;
    public TextView w0;
    public ColorPickerView x0;
    public ColorPanelView y0;
    public EditText z0;

    public static void h0(o60 o60Var, int i) {
        if (o60Var.l0 != null) {
            Log.w("ColorPickerDialog", "Using deprecated listener which may be remove in future releases");
            o60Var.l0.M(i);
            return;
        }
        qc3 qc3VarO = o60Var.o();
        if (qc3VarO instanceof p60) {
            ((p60) qc3VarO).h(o60Var.q0, i);
        } else {
            xw.p("The activity must implement ColorPickerDialogListener");
        }
    }

    public static n60 l0() {
        n60 n60Var = new n60();
        n60Var.a = R.string.cpv_default_title;
        n60Var.b = 1;
        n60Var.c = F0;
        n60Var.d = -16777216;
        n60Var.e = 0;
        n60Var.f = false;
        n60Var.g = true;
        n60Var.h = true;
        n60Var.i = true;
        n60Var.j = 1;
        return n60Var;
    }

    public static int o0(int i, double d) {
        long j = Long.parseLong(String.format("#%06X", Integer.valueOf(16777215 & i)).substring(1), 16);
        double d2 = d >= 0.0d ? 255.0d : 0.0d;
        if (d < 0.0d) {
            d *= -1.0d;
        }
        long j2 = j >> 16;
        long j3 = (j >> 8) & 255;
        long j4 = j & 255;
        return Color.argb(Color.alpha(i), (int) (Math.round((d2 - j2) * d) + j2), (int) (Math.round((d2 - j3) * d) + j3), (int) (Math.round((d2 - j4) * d) + j4));
    }

    @Override // defpackage.to0, defpackage.w61
    public final void P(Bundle bundle) {
        bundle.putInt("color", this.o0);
        bundle.putInt("dialogType", this.p0);
        super.P(bundle);
    }

    @Override // defpackage.to0, defpackage.w61
    public final void Q() {
        super.Q();
        ab abVar = (ab) this.g0;
        abVar.getWindow().clearFlags(131080);
        abVar.getWindow().setSoftInputMode(4);
        Button button = abVar.g.o;
        if (button != null) {
            button.setOnClickListener(new k60(this, 0));
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.z0.isFocused()) {
            String string = editable.toString();
            if (string.startsWith("#")) {
                string = string.substring(1);
            }
            int i5 = 255;
            int i6 = 0;
            if (string.length() == 0) {
                i = 0;
                i2 = 0;
            } else if (string.length() <= 2) {
                i = Integer.parseInt(string, 16);
                i2 = 0;
            } else if (string.length() == 3) {
                i6 = Integer.parseInt(string.substring(0, 1), 16);
                i2 = Integer.parseInt(string.substring(1, 2), 16);
                i = Integer.parseInt(string.substring(2, 3), 16);
            } else if (string.length() == 4) {
                i2 = Integer.parseInt(string.substring(0, 2), 16);
                i = Integer.parseInt(string.substring(2, 4), 16);
            } else if (string.length() == 5) {
                i6 = Integer.parseInt(string.substring(0, 1), 16);
                i2 = Integer.parseInt(string.substring(1, 3), 16);
                i = Integer.parseInt(string.substring(3, 5), 16);
            } else if (string.length() == 6) {
                i6 = Integer.parseInt(string.substring(0, 2), 16);
                i2 = Integer.parseInt(string.substring(2, 4), 16);
                i = Integer.parseInt(string.substring(4, 6), 16);
            } else {
                if (string.length() == 7) {
                    i3 = Integer.parseInt(string.substring(0, 1), 16);
                    i6 = Integer.parseInt(string.substring(1, 3), 16);
                    i4 = Integer.parseInt(string.substring(3, 5), 16);
                    i = Integer.parseInt(string.substring(5, 7), 16);
                } else if (string.length() == 8) {
                    i3 = Integer.parseInt(string.substring(0, 2), 16);
                    i6 = Integer.parseInt(string.substring(2, 4), 16);
                    i4 = Integer.parseInt(string.substring(4, 6), 16);
                    i = Integer.parseInt(string.substring(6, 8), 16);
                } else {
                    i5 = -1;
                    i = -1;
                    i2 = -1;
                    i6 = -1;
                }
                i5 = i3;
                i2 = i4;
            }
            int iArgb = Color.argb(i5, i6, i2, i);
            if (iArgb != this.x0.getColor()) {
                this.C0 = true;
                this.x0.b(iArgb, true);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f1  */
    @Override // defpackage.to0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Dialog e0(android.os.Bundle r7) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o60.e0(android.os.Bundle):android.app.Dialog");
    }

    public final void i0(int i) {
        int[] iArr = {o0(i, 0.9d), o0(i, 0.7d), o0(i, 0.5d), o0(i, 0.333d), o0(i, 0.166d), o0(i, -0.125d), o0(i, -0.25d), o0(i, -0.375d), o0(i, -0.5d), o0(i, -0.675d), o0(i, -0.7d), o0(i, -0.775d)};
        int i2 = 0;
        if (this.u0.getChildCount() != 0) {
            while (i2 < this.u0.getChildCount()) {
                FrameLayout frameLayout = (FrameLayout) this.u0.getChildAt(i2);
                ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
                ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
                colorPanelView.setColor(iArr[i2]);
                colorPanelView.setTag(Boolean.FALSE);
                imageView.setImageDrawable(null);
                i2++;
            }
            return;
        }
        int dimensionPixelSize = u().getDimensionPixelSize(R.dimen.cpv_item_horizontal_padding);
        while (i2 < 12) {
            int i3 = iArr[i2];
            View viewInflate = View.inflate(o(), this.s0 == 0 ? R.layout.cpv_color_item_square : R.layout.cpv_color_item_circle, null);
            ColorPanelView colorPanelView2 = (ColorPanelView) viewInflate.findViewById(R.id.cpv_color_panel_view);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) colorPanelView2.getLayoutParams();
            marginLayoutParams.rightMargin = dimensionPixelSize;
            marginLayoutParams.leftMargin = dimensionPixelSize;
            colorPanelView2.setLayoutParams(marginLayoutParams);
            colorPanelView2.setColor(i3);
            this.u0.addView(viewInflate);
            colorPanelView2.post(new vr(i3, 2, colorPanelView2));
            colorPanelView2.setOnClickListener(new m60(this, colorPanelView2));
            colorPanelView2.setOnLongClickListener(new e60(1, colorPanelView2));
            i2++;
        }
    }

    public final View j0() {
        View viewInflate = View.inflate(o(), R.layout.cpv_dialog_color_picker, null);
        this.x0 = (ColorPickerView) viewInflate.findViewById(R.id.cpv_color_picker_view);
        ColorPanelView colorPanelView = (ColorPanelView) viewInflate.findViewById(R.id.cpv_color_panel_old);
        this.y0 = (ColorPanelView) viewInflate.findViewById(R.id.cpv_color_panel_new);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.cpv_arrow_right);
        this.z0 = (EditText) viewInflate.findViewById(R.id.cpv_hex);
        int i = 0;
        try {
            TypedArray typedArrayObtainStyledAttributes = o().obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.textColorPrimary});
            int color = typedArrayObtainStyledAttributes.getColor(0, -16777216);
            typedArrayObtainStyledAttributes.recycle();
            imageView.setColorFilter(color);
        } catch (Exception unused) {
        }
        this.x0.setAlphaSliderVisible(this.A0);
        colorPanelView.setColor(this.f.getInt("color"));
        this.x0.b(this.o0, true);
        this.y0.setColor(this.o0);
        n0(this.o0);
        if (!this.A0) {
            this.z0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        }
        this.y0.setOnClickListener(new k60(this, 1));
        viewInflate.setOnTouchListener(this.E0);
        this.x0.setOnColorChangedListener(this);
        this.z0.addTextChangedListener(this);
        this.z0.setOnFocusChangeListener(new l60(i, this));
        return viewInflate;
    }

    public final View k0() {
        View viewInflate = View.inflate(o(), R.layout.cpv_dialog_presets, null);
        this.u0 = (LinearLayout) viewInflate.findViewById(R.id.shades_layout);
        this.v0 = (SeekBar) viewInflate.findViewById(R.id.transparency_seekbar);
        this.w0 = (TextView) viewInflate.findViewById(R.id.transparency_text);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.gridView);
        int iAlpha = Color.alpha(this.o0);
        int[] intArray = this.f.getIntArray("presets");
        this.n0 = intArray;
        int[] iArr = F0;
        if (intArray == null) {
            this.n0 = iArr;
        }
        int[] iArr2 = this.n0;
        boolean z = iArr2 == iArr;
        this.n0 = Arrays.copyOf(iArr2, iArr2.length);
        if (iAlpha != 255) {
            int i = 0;
            while (true) {
                int[] iArr3 = this.n0;
                if (i >= iArr3.length) {
                    break;
                }
                int i2 = iArr3[i];
                this.n0[i] = Color.argb(iAlpha, Color.red(i2), Color.green(i2), Color.blue(i2));
                i++;
            }
        }
        int[] iArr4 = this.n0;
        int i3 = this.o0;
        int length = iArr4.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                int length2 = iArr4.length;
                int[] iArr5 = new int[length2 + 1];
                iArr5[0] = i3;
                System.arraycopy(iArr4, 0, iArr5, 1, length2);
                iArr4 = iArr5;
                break;
            }
            if (iArr4[i4] == i3) {
                break;
            }
            i4++;
        }
        this.n0 = iArr4;
        int i5 = this.f.getInt("color");
        if (i5 != this.o0) {
            int[] iArr6 = this.n0;
            int length3 = iArr6.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length3) {
                    int length4 = iArr6.length;
                    int[] iArr7 = new int[length4 + 1];
                    iArr7[0] = i5;
                    System.arraycopy(iArr6, 0, iArr7, 1, length4);
                    iArr6 = iArr7;
                    break;
                }
                if (iArr6[i6] == i5) {
                    break;
                }
                i6++;
            }
            this.n0 = iArr6;
        }
        if (z) {
            int[] iArr8 = this.n0;
            if (iArr8.length == 19) {
                int iArgb = Color.argb(iAlpha, 0, 0, 0);
                int length5 = iArr8.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length5) {
                        int length6 = iArr8.length;
                        int[] iArr9 = new int[length6 + 1];
                        iArr9[length6] = iArgb;
                        System.arraycopy(iArr8, 0, iArr9, 0, length6);
                        iArr8 = iArr9;
                        break;
                    }
                    if (iArr8[i7] == iArgb) {
                        break;
                    }
                    i7++;
                }
                this.n0 = iArr8;
            }
        }
        if (this.r0) {
            i0(this.o0);
        } else {
            this.u0.setVisibility(8);
            viewInflate.findViewById(R.id.shades_divider).setVisibility(8);
        }
        te2 te2Var = new te2(14, this);
        int[] iArr10 = this.n0;
        int i8 = 0;
        while (true) {
            int[] iArr11 = this.n0;
            if (i8 >= iArr11.length) {
                i8 = -1;
                break;
            }
            if (iArr11[i8] == this.o0) {
                break;
            }
            i8++;
        }
        g60 g60Var = new g60(te2Var, iArr10, i8, this.s0);
        this.t0 = g60Var;
        gridView.setAdapter((ListAdapter) g60Var);
        if (!this.A0) {
            viewInflate.findViewById(R.id.transparency_layout).setVisibility(8);
            viewInflate.findViewById(R.id.transparency_title).setVisibility(8);
            return viewInflate;
        }
        int iAlpha2 = 255 - Color.alpha(this.o0);
        this.v0.setMax(255);
        this.v0.setProgress(iAlpha2);
        TextView textView = this.w0;
        Locale locale = Locale.ENGLISH;
        textView.setText(((int) ((((double) iAlpha2) * 100.0d) / 255.0d)) + "%");
        this.v0.setOnSeekBarChangeListener(new h60(0, this));
        return viewInflate;
    }

    public final void m0(int i) {
        this.o0 = i;
        ColorPanelView colorPanelView = this.y0;
        if (colorPanelView != null) {
            colorPanelView.setColor(i);
        }
        if (!this.C0 && this.z0 != null) {
            n0(i);
            if (this.z0.hasFocus()) {
                ((InputMethodManager) o().getSystemService("input_method")).hideSoftInputFromWindow(this.z0.getWindowToken(), 0);
                this.z0.clearFocus();
            }
        }
        this.C0 = false;
    }

    public final void n0(int i) {
        boolean z = this.A0;
        EditText editText = this.z0;
        if (z) {
            editText.setText(String.format("%08X", Integer.valueOf(i)));
        } else {
            editText.setText(String.format("%06X", Integer.valueOf(i & 16777215)));
        }
    }

    @Override // defpackage.to0, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.l0 != null) {
            Log.w("ColorPickerDialog", "Using deprecated listener which may be remove in future releases");
            this.l0.getClass();
        } else {
            qc3 qc3VarO = o();
            if (qc3VarO instanceof p60) {
                ((p60) qc3VarO).g(this.q0);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
