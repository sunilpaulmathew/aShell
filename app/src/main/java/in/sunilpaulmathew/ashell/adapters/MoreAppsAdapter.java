package in.sunilpaulmathew.ashell.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

import in.sunilpaulmathew.ashell.R;
import in.sunilpaulmathew.ashell.serializables.MenuEntry;
import in.sunilpaulmathew.ashell.utils.Settings;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on December 14, 2026
 */
public class MoreAppsAdapter extends RecyclerView.Adapter<MoreAppsAdapter.ViewHolder> {

    private final List<MenuEntry> data;
    private final OnItemClickListener clickListener;

    public MoreAppsAdapter(List<MenuEntry> data, OnItemClickListener clickListener) {
        this.data = data;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycle_view_more_apps, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MenuEntry entry = this.data.get(position);
        Context context = holder.itemView.getContext();
        holder.icon.setImageResource(entry.getDrawable());
        holder.title.setText(entry.getTile());
        holder.description.setText(entry.getDescription());
        holder.cardView.setCardBackgroundColor(Settings.getCardBackgroundColor(entry.getDrawable(), context));
        holder.title.setTextColor(Settings.getIconColor(entry.getDrawable(), context));

        Settings.setSlideInAnimation(holder.itemView, position);
    }

    @Override
    public int getItemCount() {
        return this.data.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private final AppCompatImageButton icon;
        private final MaterialCardView cardView;
        private final MaterialTextView title, description;

        public ViewHolder(View view) {
            super(view);
            view.setOnClickListener(this);
            this.icon = view.findViewById(R.id.icon);
            this.cardView = view.findViewById(R.id.card);
            this.title = view.findViewById(R.id.title);
            this.description = view.findViewById(R.id.description);
        }

        @Override
        public void onClick(View view) {
            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;
            clickListener.onItemClick(data.get(position).getID());
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int id);
    }

}