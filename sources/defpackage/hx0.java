package defpackage;

import android.animation.ValueAnimator;
import android.text.TextPaint;
import com.hanks.htextview.evaporate.EvaporateTextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hx0 {
    public CharSequence a;
    public CharSequence b;
    public TextPaint c;
    public TextPaint d;
    public EvaporateTextView e;
    public ArrayList f;
    public ArrayList g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public int m;
    public ArrayList n;
    public long o;
    public ValueAnimator p;

    public final void a() {
        ArrayList arrayList = this.g;
        float textSize = this.e.getTextSize();
        this.i = textSize;
        this.c.setTextSize(textSize);
        this.c.setColor(this.e.getCurrentTextColor());
        this.c.setTypeface(this.e.getTypeface());
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        for (int i = 0; i < this.a.length(); i++) {
            arrayList2.add(Float.valueOf(this.c.measureText(String.valueOf(this.a.charAt(i)))));
        }
        this.d.setTextSize(this.i);
        this.d.setColor(this.e.getCurrentTextColor());
        this.d.setTypeface(this.e.getTypeface());
        arrayList.clear();
        for (int i2 = 0; i2 < this.b.length(); i2++) {
            arrayList.add(Float.valueOf(this.d.measureText(String.valueOf(this.b.charAt(i2)))));
        }
    }
}
