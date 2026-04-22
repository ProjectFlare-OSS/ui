package defpackage;

import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e02 extends Writer {
    public final /* synthetic */ int a;
    public final StringBuilder b;
    public final CharSequence c;

    public e02() {
        this.a = 0;
        this.b = new StringBuilder(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        this.c = "FragmentManager";
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                this.b.append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.a) {
            case 0:
                d();
                break;
        }
    }

    public void d() {
        StringBuilder sb = this.b;
        if (sb.length() > 0) {
            Log.d((String) this.c, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        switch (this.a) {
            case 0:
                d();
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        int i3 = this.a;
        StringBuilder sb = this.b;
        switch (i3) {
            case 0:
                for (int i4 = 0; i4 < i2; i4++) {
                    char c = cArr[i + i4];
                    if (c == '\n') {
                        d();
                    } else {
                        sb.append(c);
                    }
                }
                break;
            default:
                wr3 wr3Var = (wr3) this.c;
                wr3Var.a = cArr;
                wr3Var.b = null;
                sb.append((CharSequence) wr3Var, i, i2 + i);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                this.b.append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) {
        switch (this.a) {
            case 1:
                this.b.append(charSequence, i, i2);
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) {
        switch (this.a) {
            case 1:
                this.b.append(charSequence, i, i2);
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    public e02(StringBuilder sb) {
        this.a = 1;
        this.c = new wr3();
        this.b = sb;
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        switch (this.a) {
            case 1:
                this.b.append((char) i);
                break;
            default:
                super.write(i);
                break;
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        switch (this.a) {
            case 1:
                Objects.requireNonNull(str);
                this.b.append((CharSequence) str, i, i2 + i);
                break;
            default:
                super.write(str, i, i2);
                break;
        }
    }
}
