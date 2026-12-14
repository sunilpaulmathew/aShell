package in.sunilpaulmathew.ashell.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.color.DynamicColors;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import in.sunilpaulmathew.ashell.R;
import in.sunilpaulmathew.ashell.activities.aShellActivity;
import in.sunilpaulmathew.ashell.dialogs.SingleChoiceAlertDialog;
import in.sunilpaulmathew.ashell.serializables.CommandEntry;
import in.sunilpaulmathew.ashell.serializables.ExtrasEntry;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on April 21, 2022
 */
public class Settings {

    public static Bitmap generateAlphabetIcon(String alphabet, int sizeDp, Context context) {
        float scale = context.getResources().getDisplayMetrics().density;
        int sizePx = (int) (sizeDp * scale + 0.5f);

        Bitmap bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        boolean isDarkMode = isDarkTheme(context);

        Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        if (isDarkMode) {
            bgPaint.setColor(Color.parseColor("#3A3A3C"));
        } else {
            bgPaint.setColor(Color.parseColor("#E4E4E6"));
        }

        RectF rect = new RectF(0, 0, sizePx, sizePx);
        canvas.drawRoundRect(rect, sizePx * 0.25f, sizePx * 0.25f, bgPaint);

        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        if (isDarkMode) {
            textPaint.setColor(Color.parseColor("#FFFFFF"));
        } else {
            textPaint.setColor(Color.parseColor("#1C1C1E"));
        }

        textPaint.setTextSize(sizePx * 0.45f);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        textPaint.setTextAlign(Paint.Align.CENTER);

        float xPos = sizePx / 2f;
        float yPos = (sizePx / 2f) - ((textPaint.descent() + textPaint.ascent()) / 2f);

        canvas.drawText(alphabet, xPos, yPos, textPaint);

        return bitmap;
    }

    public static boolean isAmoledBlackEnabled(Context context) {
        return isDarkTheme(context) && Utils.getBoolean("amoledTheme", false, context);
    }

    public static boolean isDarkTheme(Context context) {
        int currentNightMode = context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        return currentNightMode == Configuration.UI_MODE_NIGHT_YES;
    }

    public static boolean isExtrasEnabled(Context context) {
        int size = 0;
        for (int i=0; i<5; i++) {
            if (Utils.getBoolean("extras_" + i, false, context)) {
                size += 1;
            }
        }
        return size != 0;
    }

    public static int getColorAccent(Context context) {
        return getMaterial3Colors(Utils.getColor(R.color.colorBlue, context), context);
    }

    public static int getColorText(Context context) {
        return Utils.getColor(isDarkTheme(context) ? R.color.colorWhite : R.color.colorBlack, context);
    }

    private static int getMaterial3Colors(int defaultColor, Context context) {
        int color = defaultColor;
        if (DynamicColors.isDynamicColorAvailable()) {
            Context dynamicClrCtx = DynamicColors.wrapContextIfAvailable(context, com.google.android.material.R.style.MaterialAlertDialog_Material3);
            TypedArray ta = dynamicClrCtx.obtainStyledAttributes(new int[] {
                    androidx.appcompat.R.attr.colorPrimary
            });
            color = ta.getColor(0, defaultColor);
            ta.recycle();
        }
        return color;
    }

    public static int getAppThemePosition(Context context) {
        return Utils.getInt("appTheme", 0, context);
    }

    public static int getCardBackgroundColor(int icon, Context context) {
        boolean dark = Settings.isDarkTheme(context);
        String hexColor = dark ? "#1E1E23" : "#FFFFFF";
        if (icon == R.drawable.ic_shell) {
            hexColor = dark ? "#1E293B" : "#F1F5F9";
        } else if (icon == R.drawable.ic_technology
                || icon == R.drawable.ic_weather) {
            hexColor = dark ? "#064E3B" : "#D1FAE5";
        } else if (icon == R.drawable.ic_charging_high
                || icon == R.drawable.ic_battery_plus) {
            hexColor = dark ? "#78350F" : "#FEF3C7";
        } else if (icon == R.drawable.ic_folder) {
            hexColor = dark ? "#4C1D95" : "#EDE9FE";
        } else if (icon == R.drawable.ic_apps
                || icon == R.drawable.ic_package_manager) {
            hexColor = dark ? "#0C4A6E" : "#E0F2FE";
        } else if (icon == R.drawable.ic_logcat
                || icon == R.drawable.ic_playstore) {
            hexColor = dark ? "#881337" : "#FFE4E6";
        }
        return Color.parseColor(hexColor);
    }

    public static int getIconColor(int icon, Context context) {
        boolean dark = Settings.isDarkTheme(context);
        String hexColor = dark ? "#FFFFFF" : "#000000";
        if (icon == R.drawable.ic_shell) {
            hexColor = dark ? "#475569" : "#94A3B8";
        } else if (icon == R.drawable.ic_technology
                || icon == R.drawable.ic_weather) {
            hexColor = dark ? "#34D399" : "#10B981";
        } else if (icon == R.drawable.ic_charging_high
                || icon == R.drawable.ic_battery_plus) {
            hexColor = dark ? "#FFF3E0" : "#E65100";
        } else if (icon == R.drawable.ic_folder) {
            hexColor = dark ? "#A78BFA" : "#7C3AED";
        } else if (icon == R.drawable.ic_apps
                || icon == R.drawable.ic_package_manager) {
            hexColor = dark ? "#38BDF8" : "#0284C7";
        } else if (icon == R.drawable.ic_logcat
                || icon == R.drawable.ic_playstore) {
            hexColor = dark ? "#E1F5FE" : "#01579B";
        }
        return Color.parseColor(hexColor);
    }

    private static int getLanguagePosition(Context context) {
        String country = getCountry(context);
        switch (getLanguage(context)) {
            case "ro":
                return 27;
            case "fa":
                return 26;
            case "uk":
                return 24;
            case "tr":
                return 23;
            case "th":
                return 22;
            case "it":
                return 21;
            case "cs":
                return 20;
            case "de":
                return country.equalsIgnoreCase("BE") ? 19 : 18;
            case "ar":
                return 17;
            case "pl":
                return 16;
            case "fr":
                return 15;
            case "ja":
                return 14;
            case "ko":
                return 13;
            case "zh":
                return country.equalsIgnoreCase("HK") ? 12 : country.equalsIgnoreCase("CN") ? 11 : 10;
            case "ru":
                return 9;
            case "es":
                return country.equalsIgnoreCase("AR") ? 25 : country.equalsIgnoreCase("MX") ? 8 : 7;
            case "pt":
                return country.equalsIgnoreCase("BR") ? 5 : 6;
            case "in":
                return 4;
            case "hu":
                return 3;
            case "en":
                return country.equalsIgnoreCase("us") ? 2 : 0;
            case "el":
                return 1;
            default:
                return 0;
        }
    }

    public static int getSpanCount(boolean extraSpan, Configuration configuration) {
        boolean landscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE;
        boolean tablet = (configuration.screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK) >= Configuration.SCREENLAYOUT_SIZE_LARGE;

        if (extraSpan) {
            if (tablet) {
                return landscape ? 6 : 4;
            } else {
                return landscape ? 3 : 2;
            }
        }
        if (tablet) {
            return landscape ? 3 : 2;
        } else {
            return landscape ? 2 : 1;
        }
    }

    public static int getSpanCount(Configuration configuration) {
        return getSpanCount(false, configuration);
    }

    public static List<CommandEntry> getPolicyData() {
        List<CommandEntry> mData = new ArrayList<>();
        mData.add(new CommandEntry("Introduction", "aShell is developed by one main developer, sunilpaulmathew, leveraging code from various open-source projects. This Privacy Policy outlines how we handle user privacy."));
        mData.add(new CommandEntry("Scope", "This policy applies exclusively to the original version of aShell published by the developer on Google Play, F-Droid, IzzyOnDroid, and GitHub."));
        mData.add(new CommandEntry("Personal Information", "We do not collect, store, or share any personal information about our users. User identities remain anonymous. If we inadvertently receive any personal information, we will not disclose or share it with third parties."));
        mData.add(new CommandEntry("Permissions", "aShell requires the following permissions to deliver its features:" +
                "\n\uD83D\uDD10 moe.shizuku.manager.permission.API_V23: Permission required to use Shizuku’s privileged APIs." +
                "\n\uD83D\uDCC2 WRITE_EXTERNAL_STORAGE: Allows aShell to write recent command results to device storage."));
        mData.add(new CommandEntry("Contact Us", "If you have questions or concerns about this Privacy Policy, please contact us at: smartpack.org@gmail.com"));
        mData.add(new CommandEntry("Changes to This Policy", "We may update this policy from time to time. Changes will be posted here."));
        return mData;
    }

    public static List<ExtrasEntry> getExtras() {
        List<ExtrasEntry> data = new ArrayList<>();
        data.add(new ExtrasEntry(R.drawable.ic_folder, R.string.file_manager, R.string.file_manager_description, 0));
        data.add(new ExtrasEntry(R.drawable.ic_apps, R.string.app_manager, R.string.app_manager_description, 1));
        data.add(new ExtrasEntry(R.drawable.ic_technology, R.string.cpu_monitor, R.string.cpu_monitor_description, 2));
        data.add(new ExtrasEntry(R.drawable.ic_charging_high, R.string.battery_monitor, R.string.battery_monitor_description, 3));
        data.add(new ExtrasEntry(R.drawable.ic_logcat, R.string.logcat, R.string.logcat_description, 4));
        return data;
    }

    public static String getAppTheme(Context context) {
        int appTheme = Utils.getInt("appTheme", 0, context);
        switch (appTheme) {
            case 2:
                return context.getString(R.string.app_theme_light);
            case 1:
                return context.getString(R.string.app_theme_dark);
            default:
                return context.getString(R.string.app_theme_auto);
        }
    }

    private static String getCountry(Context context) {
        return Utils.getString("country", java.util.Locale.getDefault().getLanguage(), context);
    }

    private static String getLanguage(Context context) {
        return Utils.getString("appLanguage", java.util.Locale.getDefault().getLanguage(), context);
    }

    public static String getLanguageDescription(Context context) {
        String country = getCountry(context);
        switch (getLanguage(context)) {
            case "ar":
                return context.getString(R.string.language_ar, "AR");
            case "de":
                return context.getString(R.string.language_de, country.equalsIgnoreCase("BE") ? "BE" : "DE");
            case "en":
                return country.equalsIgnoreCase("US") ? context.getString(R.string.language_en, "US")
                        : context.getString(R.string.app_theme_auto);
            case "el":
                return context.getString(R.string.language_el);
            case "es":
                return context.getString(R.string.language_es, country.equalsIgnoreCase("AR") ? "AR"
                        : country.equalsIgnoreCase("MX") ? "MX" : "ES");
            case "fa":
                return context.getString(R.string.language_fa);
            case "fr":
                return context.getString(R.string.language_fr, "FR");
            case "pl":
                return context.getString(R.string.language_pl);
            case "pt":
                return context.getString(R.string.language_pt, country.equalsIgnoreCase("BR") ? "BR" : "PT");
            case "ru":
                return context.getString(R.string.language_ru);
            case "ro":
                return context.getString(R.string.language_ro);
            case "hu":
                return context.getString(R.string.language_hu);
            case "in":
                return context.getString(R.string.language_in);
            case "ja":
                return context.getString(R.string.language_ja);
            case "ko":
                return context.getString(R.string.language_ko);
            case "cs":
                return context.getString(R.string.language_cs);
            case "it":
                return context.getString(R.string.language_it);
            case "th":
                return context.getString(R.string.language_th);
            case "tr":
                return context.getString(R.string.language_tr);
            case "uk":
                return context.getString(R.string.language_uk);
            case "zh":
                return country.equalsIgnoreCase("HK") ? context.getString(R.string.language_zh, "Hant")
                        : country.equalsIgnoreCase("CN") ? context.getString(R.string.language_zh, "Hans")
                        : country.equalsIgnoreCase("TW") ? context.getString(R.string.language_zh, "TW")
                        : context.getString(R.string.app_theme_auto);
            default:
                return context.getString(R.string.app_theme_auto);
        }
    }

    public static String[] getAppThemeMenu(Context context) {
        return new String[] {
                context.getString(R.string.app_theme_auto),
                context.getString(R.string.app_theme_dark),
                context.getString(R.string.app_theme_light)
        };
    }

    private static String[] getLanguageMenu(Context context) {
        return new String[] {
                context.getString(R.string.app_theme_auto),
                context.getString(R.string.language_el),
                context.getString(R.string.language_en, "US"),
                context.getString(R.string.language_hu),
                context.getString(R.string.language_in),
                context.getString(R.string.language_pt, "BR"),
                context.getString(R.string.language_pt, "PT"),
                context.getString(R.string.language_es, "ES"),
                context.getString(R.string.language_es, "MX"),
                context.getString(R.string.language_ru),
                context.getString(R.string.language_zh, "TW"),
                context.getString(R.string.language_zh, "Hans"),
                context.getString(R.string.language_zh, "Hant"),
                context.getString(R.string.language_ko),
                context.getString(R.string.language_ja),
                context.getString(R.string.language_fr, "FR"),
                context.getString(R.string.language_pl),
                context.getString(R.string.language_ar, "AR"),
                context.getString(R.string.language_de, "DE"),
                context.getString(R.string.language_de, "BE"),
                context.getString(R.string.language_cs),
                context.getString(R.string.language_it),
                context.getString(R.string.language_th),
                context.getString(R.string.language_tr),
                context.getString(R.string.language_uk),
                context.getString(R.string.language_es, "AR"),
                context.getString(R.string.language_fa),
                context.getString(R.string.language_ro)
        };
    }

    public static void initializeAppTheme(Activity activity) {
        DynamicColors.applyToActivityIfAvailable(activity);
        int appTheme = Utils.getInt("appTheme", 0, activity);
        switch (appTheme) {
            case 1:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
            case 2:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
        activity.getTheme().applyStyle(Settings.isAmoledBlackEnabled(activity) ? R.style.AppTheme_Amoled : R.style.AppTheme, true);
    }

    private static Locale getLocale(Context context) {
        if (getCountry(context) != null) {
            return new Locale(getLanguage(context), getCountry(context));
        } else {
            return new Locale(getLanguage(context));
        }
    }

    public static void enableViewPagerSwiping(boolean enabled, Activity activity) {
        if (activity instanceof aShellActivity) {
            ((aShellActivity) activity).enableViewPagerSwiping(enabled);
        }
    }

    public static void initializeAppLanguage(Context context) {
        Resources res = context.getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        conf.setLocale(getLocale(context));
        res.updateConfiguration(conf, dm);
    }

    public static void navigateToFragment(int position, String command, Activity activity) {
        if (activity instanceof aShellActivity) {
            ((aShellActivity) activity).navigateToFragment(position, command);
        }
    }

    public static void restartApp(Activity activity) {
        Intent mainActivity = new Intent(activity, aShellActivity.class);
        mainActivity.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        activity.startActivity(mainActivity);
        activity.finish();
    }

    public static void setAppLanguage(Activity activity) {
        new SingleChoiceAlertDialog(R.drawable.ic_language, activity.getString(R.string.language),
                getLanguageMenu(activity), getLanguagePosition(activity), activity) {

            @Override
            public void onItemSelected(int position) {
                switch (position) {
                    case 0:
                        if (Objects.equals(getLanguage(activity), Locale.getDefault().getLanguage()) && Objects.equals(getCountry(activity), Locale.getDefault().getCountry())) {
                            return;
                        }
                        Utils.saveString("appLanguage", java.util.Locale.getDefault().getLanguage(), activity);
                        Utils.saveString("country", java.util.Locale.getDefault().getCountry(), activity);
                        break;
                    case 1:
                        if (Objects.equals(getLanguage(activity), "el") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "el", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 2:
                        if (Objects.equals(getLanguage(activity), "en") && Objects.equals(getCountry(activity), "US")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "en", activity);
                        Utils.saveString("country", "US", activity);
                        break;
                    case 3:
                        if (Objects.equals(getLanguage(activity), "hu") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "hu", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 4:
                        if (Objects.equals(getLanguage(activity), "in") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "in", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 5:
                        if (Objects.equals(getLanguage(activity), "pt") && Objects.equals(getCountry(activity), "BR")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "pt", activity);
                        Utils.saveString("country", "BR", activity);
                        break;
                    case 6:
                        if (Objects.equals(getLanguage(activity), "pt") && Objects.equals(getCountry(activity), "PT")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "pt", activity);
                        Utils.saveString("country", "PT", activity);
                        break;
                    case 7:
                        if (Objects.equals(getLanguage(activity), "es") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "es", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 8:
                        if (Objects.equals(getLanguage(activity), "es") && Objects.equals(getCountry(activity), "MX")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "es", activity);
                        Utils.saveString("country", "MX", activity);
                        break;
                    case 9:
                        if (Objects.equals(getLanguage(activity), "ru") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "ru", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 10:
                        if (Objects.equals(getLanguage(activity), "zh") && Objects.equals(getCountry(activity), "TW")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "zh", activity);
                        Utils.saveString("country", "TW", activity);
                        break;
                    case 11:
                        if (Objects.equals(getLanguage(activity), "zh") && Objects.equals(getCountry(activity), "CN")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "zh", activity);
                        Utils.saveString("country", "CN", activity);
                        break;
                    case 12:
                        if (Objects.equals(getLanguage(activity), "zh") && Objects.equals(getCountry(activity), "HK")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "zh", activity);
                        Utils.saveString("country", "HK", activity);
                        break;
                    case 13:
                        if (Objects.equals(getLanguage(activity), "ko") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "ko", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 14:
                        if (Objects.equals(getLanguage(activity), "ja") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "ja", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 15:
                        if (Objects.equals(getLanguage(activity), "fr") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "fr", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 16:
                        if (Objects.equals(getLanguage(activity), "pl") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "pl", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 17:
                        if (Objects.equals(getLanguage(activity), "ar") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "ar", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 18:
                        if (Objects.equals(getLanguage(activity), "de") && Objects.equals(getCountry(activity), "DE")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "de", activity);
                        Utils.saveString("country", "DE", activity);
                        break;
                    case 19:
                        if (Objects.equals(getLanguage(activity), "de") && Objects.equals(getCountry(activity), "BE")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "de", activity);
                        Utils.saveString("country", "BE", activity);
                        break;
                    case 20:
                        if (Objects.equals(getLanguage(activity), "cs") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "cs", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 21:
                        if (Objects.equals(getLanguage(activity), "it") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "it", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 22:
                        if (Objects.equals(getLanguage(activity), "th") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "th", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 23:
                        if (Objects.equals(getLanguage(activity), "tr") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "tr", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 24:
                        if (Objects.equals(getLanguage(activity), "uk") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "uk", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 25:
                        if (Objects.equals(getLanguage(activity), "es") && Objects.equals(getCountry(activity), "AR")) {
                            return;
                        }
                        Utils.saveString("appLanguage", "es", activity);
                        Utils.saveString("country", "AR", activity);
                        break;
                    case 26:
                        if (Objects.equals(getLanguage(activity), "fa") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "fa", activity);
                        Utils.saveString("country", null, activity);
                        break;
                    case 27:
                        if (Objects.equals(getLanguage(activity), "ro") && Objects.equals(getCountry(activity), null)) {
                            return;
                        }
                        Utils.saveString("appLanguage", "ro", activity);
                        Utils.saveString("country", null, activity);
                        break;
                }
                restartApp(activity);
            }
        };
    }

    public static void setSlideInAnimation(final View viewToAnimate, int position) {
        // Only animate items appearing for the first time
        if (position > -1) {
            viewToAnimate.setTranslationY(50f);
            viewToAnimate.setAlpha(0f);

            viewToAnimate.animate()
                    .translationY(0f)
                    .alpha(1f)
                    .setDuration(150)
                    .setInterpolator(new DecelerateInterpolator())
                    .start();
        } else {
            // Reset properties to ensure recycled views are displayed correctly
            viewToAnimate.setTranslationY(0f);
            viewToAnimate.setAlpha(1f);
        }
    }

    public static void updateSpanCount(boolean extraSpan, Configuration configuration, RecyclerView recyclerView) {
        if (recyclerView == null) return;

        Context context = recyclerView.getContext();
        if (context == null) return;

        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int spanCount = getSpanCount(extraSpan, configuration);

        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;

            if (gridLayoutManager.getSpanCount() != spanCount) {
                gridLayoutManager.setSpanCount(spanCount);

                recyclerView.getRecycledViewPool().clear();
                recyclerView.setItemAnimator(null);

                recyclerView.post(() -> {
                    RecyclerView.Adapter<?> adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemRangeChanged(0, adapter.getItemCount());
                    }
                });
            }
        }
    }

    public static void updateSpanCount(Configuration configuration, RecyclerView recyclerView) {
        if (recyclerView == null) return;

        Context context = recyclerView.getContext();
        if (context == null) return;

        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int spanCount = getSpanCount(configuration);

        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;

            if (gridLayoutManager.getSpanCount() != spanCount) {
                gridLayoutManager.setSpanCount(spanCount);

                recyclerView.getRecycledViewPool().clear();
                recyclerView.setItemAnimator(null);

                recyclerView.post(() -> {
                    RecyclerView.Adapter<?> adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemRangeChanged(0, adapter.getItemCount());
                    }
                });
            }
        }
    }

}