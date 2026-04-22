package defpackage;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.SeekBarPreference;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.tombayley.volumepanel.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h60 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h60(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o60 o60Var = (o60) obj;
                TextView textView = o60Var.w0;
                Locale locale = Locale.ENGLISH;
                textView.setText(((int) ((((double) i) * 100.0d) / 255.0d)) + "%");
                int i3 = 255 - i;
                int i4 = 0;
                while (true) {
                    g60 g60Var = o60Var.t0;
                    int[] iArr = g60Var.b;
                    if (i4 >= iArr.length) {
                        g60Var.notifyDataSetChanged();
                        for (int i5 = 0; i5 < o60Var.u0.getChildCount(); i5++) {
                            FrameLayout frameLayout = (FrameLayout) o60Var.u0.getChildAt(i5);
                            ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
                            ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
                            if (frameLayout.getTag() == null) {
                                frameLayout.setTag(Integer.valueOf(colorPanelView.getBorderColor()));
                            }
                            int color = colorPanelView.getColor();
                            int iArgb = Color.argb(i3, Color.red(color), Color.green(color), Color.blue(color));
                            if (i3 <= 165) {
                                colorPanelView.setBorderColor(iArgb | (-16777216));
                            } else {
                                colorPanelView.setBorderColor(((Integer) frameLayout.getTag()).intValue());
                            }
                            if (colorPanelView.getTag() != null && ((Boolean) colorPanelView.getTag()).booleanValue()) {
                                if (i3 <= 165) {
                                    imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                                } else if (x60.c(iArgb) >= 0.65d) {
                                    imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                                } else {
                                    imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                                }
                            }
                            colorPanelView.setColor(iArgb);
                        }
                        o60Var.o0 = Color.argb(i3, Color.red(o60Var.o0), Color.green(o60Var.o0), Color.blue(o60Var.o0));
                    } else {
                        int i6 = iArr[i4];
                        o60Var.t0.b[i4] = Color.argb(i3, Color.red(i6), Color.green(i6), Color.blue(i6));
                        i4++;
                    }
                    break;
                }
                break;
            default:
                SeekBarPreference seekBarPreference = (SeekBarPreference) obj;
                if (!z || (!seekBarPreference.V && seekBarPreference.Q)) {
                    int i7 = i + seekBarPreference.N;
                    TextView textView2 = seekBarPreference.S;
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(i7));
                    }
                } else {
                    int progress = seekBar.getProgress() + seekBarPreference.N;
                    if (progress != seekBarPreference.M) {
                        seekBarPreference.L(progress, false);
                    }
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((SeekBarPreference) this.b).Q = true;
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int progress;
        switch (this.a) {
            case 0:
                break;
            default:
                SeekBarPreference seekBarPreference = (SeekBarPreference) this.b;
                seekBarPreference.Q = false;
                int progress2 = seekBar.getProgress();
                int i = seekBarPreference.N;
                if (progress2 + i != seekBarPreference.M && (progress = seekBar.getProgress() + i) != seekBarPreference.M) {
                    seekBarPreference.L(progress, false);
                    break;
                }
                break;
        }
    }
}
