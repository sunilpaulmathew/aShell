package in.sunilpaulmathew.ashell.dialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.appcompat.widget.AppCompatImageButton;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

import java.util.ArrayList;
import java.util.List;

import in.sunilpaulmathew.ashell.R;
import in.sunilpaulmathew.ashell.adapters.MoreAppsAdapter;
import in.sunilpaulmathew.ashell.serializables.MenuEntry;
import in.sunilpaulmathew.ashell.utils.Settings;
import in.sunilpaulmathew.ashell.utils.Utils;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on December 14, 2026
 */
public class MoreAppsDialog extends BottomSheetDialog {

    public MoreAppsDialog(Context context) {
        super(context);

        View root = View.inflate(context, R.layout.layout_bookmarks, null);

        AppCompatImageButton icon = root.findViewById(R.id.icon);
        MaterialButton cancel = root.findViewById(R.id.cancel);
        MaterialTextView title = root.findViewById(R.id.title);
        RecyclerView recyclerView = root.findViewById(R.id.recycler_view);

        icon.setImageResource(R.drawable.ic_apps);
        title.setText(R.string.more_apps);

        MoreAppsAdapter adapter = new MoreAppsAdapter(getData(), id -> {
            loadUrl(id, context);
            dismiss();
        });

        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new GridLayoutManager(context, Settings.getSpanCount(context.getResources().getConfiguration())));
        recyclerView.setAdapter(adapter);

        root.post(() -> {
            FrameLayout bottomSheet = findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (bottomSheet != null) {
                bottomSheet.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;

                BottomSheetBehavior<FrameLayout> behavior = BottomSheetBehavior.from(bottomSheet);
                behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
                behavior.setSkipCollapsed(true);
                behavior.setFitToContents(true);
            }
        });

        setOnDismissListener(DialogInterface::dismiss);
        setContentView(root);
        show();

        cancel.setOnClickListener(v -> dismiss());
    }

    private static void loadUrl(int id, Context context) {
        String url = null;
        switch (id) {
            case 4:
                url = "https://play.google.com/store/apps/dev?id=5836199813143882901";
                break;
            case 3:
                url = "https://play.google.com/store/apps/details?id=in.sunilpaulmathew.weatherwidget";
                break;
            case 2:
                url = "https://play.google.com/store/apps/details?id=com.smartpack.packagemanager.pro";
                break;
            case 1:
                url = "https://play.google.com/store/apps/details?id=in.sunilpaulmathew.batteryplus";
                break;
        }
        Utils.loadUrl(url, context);
    }

    private List<MenuEntry> getData() {
        List<MenuEntry> data = new ArrayList<>();
        data.add(new MenuEntry(
                "Battery Plus",
                "Instantaneous power draw, charge cycle tracking, and custom-rendered graphs—100% offline and lightweight.",
                R.drawable.ic_battery_plus,
                1));
        data.add(new MenuEntry(
                "Package Manager Pro",
                "Inspect, batch-manage, and control both system and user apps—open-source, ad-free, and lightweight.",
                R.drawable.ic_package_manager,
                2
        ));
        data.add(new MenuEntry(
                "Weather",
                "Accurate real-time forecasts and detailed conditions with zero tracking—open-source and privacy-first.",
                R.drawable.ic_weather,
                3
        ));
        data.add(new MenuEntry(
                "More on Google Play",
                "Explore the complete catalog of lightweight and ad-free Android utilities on Google Play.",
                R.drawable.ic_playstore,
                4
        ));
        return data;
    }

}