package in.sunilpaulmathew.ashell.adapters;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

import in.sunilpaulmathew.ashell.R;
import in.sunilpaulmathew.ashell.serializables.CommandEntry;
import in.sunilpaulmathew.ashell.utils.Bookmarks;
import in.sunilpaulmathew.ashell.utils.Settings;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on July 29, 2026
 */
public class BookmarksAdapter extends RecyclerView.Adapter<BookmarksAdapter.ViewHolder> {

    private final boolean editable;
    private final List<CommandEntry> data;
    private final OnItemClickListener clickListener;
    private int selectedPosition = RecyclerView.NO_POSITION;

    public BookmarksAdapter(List<CommandEntry> data, OnItemClickListener clickListener, boolean editable) {
        this.data = data;
        this.clickListener = clickListener;
        this.editable = editable;
    }

    @NonNull
    @Override
    public BookmarksAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_view_examples, parent, false);
        return new BookmarksAdapter.ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull BookmarksAdapter.ViewHolder holder, int position) {
        CommandEntry entry = this.data.get(position);

        holder.title.setText(entry.getTitle());

        if (editable) {
            holder.action.setVisibility(selectedPosition != position ? GONE : VISIBLE);
            holder.menu.setImageResource(R.drawable.ic_delete);

            if (entry.getSummary() != null) {
                holder.summary.setText(entry.getSummary());
                holder.summary.setVisibility(VISIBLE);
            } else {
                holder.summary.setVisibility(GONE);
            }

            holder.action.setIconResource(R.drawable.ic_edit);
            holder.action.setText(R.string.edit);
        } else {
            holder.menu.setImageResource(Bookmarks.isBookmarked(entry.getTitle(), holder.itemView.getContext()) ? R.drawable.ic_starred : R.drawable.ic_star);
            holder.summary.setVisibility(GONE);
            holder.action.setVisibility(GONE);
        }

        holder.menu.setVisibility(VISIBLE);

        holder.menu.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();
            Context context = v.getContext();
            boolean isBookMarked = Bookmarks.isBookmarked(entry.getTitle(), context);
            if (editable) {
                Bookmarks.deleteFromBookmark(entry.getTitle(), context);
                this.data.remove(currentPosition);
                notifyItemRemoved(currentPosition);
            } else {
                if (isBookMarked) {
                    Bookmarks.deleteFromBookmark(entry.getTitle(), context);
                } else {
                    Bookmarks.addToBookmark(entry.getTitle(), context);
                }
                notifyItemChanged(currentPosition);
            }
        });

        holder.action.setOnClickListener(v -> clickListener.onItemClick(entry.getTitle(), true));

        Settings.setSlideInAnimation(holder.itemView, position);
    }

    @Override
    public int getItemCount() {
        return this.data.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final AppCompatImageButton menu;
        private final MaterialButton action;
        private final MaterialTextView title, summary;

        public ViewHolder(View view) {
            super(view);
            view.setOnClickListener(this);
            this.menu = view.findViewById(R.id.menu);
            this.action = view.findViewById(R.id.apply);
            this.title = view.findViewById(R.id.title);
            this.summary = view.findViewById(R.id.summary);

            if (editable) {
                view.setOnLongClickListener(v -> {
                    if (selectedPosition != getBindingAdapterPosition()) {
                        notifyItemChanged(selectedPosition);
                        selectedPosition = getBindingAdapterPosition();
                    } else {
                        selectedPosition = RecyclerView.NO_POSITION;
                    }
                    notifyItemChanged(getBindingAdapterPosition());
                    return true;
                });
            }
        }

        @Override
        public void onClick(View view) {
            clickListener.onItemClick(data.get(getBindingAdapterPosition()).getTitle(), false);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(String command, boolean edit);
    }

}