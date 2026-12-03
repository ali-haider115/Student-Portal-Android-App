package com.example.studentportal.adapter;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;
import com.example.studentportal.model.Assignment;

import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder> {

    private final List<Assignment> assignmentList;

    public AssignmentAdapter(List<Assignment> assignmentList) {
        this.assignmentList = assignmentList;
    }

    @NonNull
    @Override
    public AssignmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_assignment, parent, false);
        return new AssignmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AssignmentViewHolder holder, int position) {
        Assignment assignment = assignmentList.get(position);
        holder.tvAssignmentCourseCode.setText(assignment.getCourseCode());
        holder.tvAssignmentTitle.setText(assignment.getTitle());
        holder.tvAssignmentDueDate.setText(assignment.getDueDate());
        holder.tvAssignmentStatus.setText(assignment.getStatus());

        // Regular Item Click
        holder.itemView.setOnClickListener(v -> showAssignmentDetailsDialog(v.getContext(), assignment));

        // Popup Menu on Three-Dot Overflow Icon
        holder.btnItemOverflow.setOnClickListener(v -> showPopupMenu(v, holder.getBindingAdapterPosition()));

        // Context Menu on Long Press
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            menu.setHeaderTitle(assignment.getCourseCode() + ": " + assignment.getTitle());
            MenuItem viewItem = menu.add(ContextMenu.NONE, 1, 1, "View Assignment Details");
            MenuItem editItem = menu.add(ContextMenu.NONE, 2, 2, "Edit Assignment");
            MenuItem deleteItem = menu.add(ContextMenu.NONE, 3, 3, "Delete Assignment");

            int currentPos = holder.getBindingAdapterPosition();
            viewItem.setOnMenuItemClickListener(item -> {
                showAssignmentDetailsDialog(v.getContext(), assignment);
                return true;
            });

            editItem.setOnMenuItemClickListener(item -> {
                Toast.makeText(v.getContext(), "Edit assignment: " + assignment.getTitle(), Toast.LENGTH_SHORT).show();
                return true;
            });

            deleteItem.setOnMenuItemClickListener(item -> {
                deleteAssignment(v.getContext(), currentPos);
                return true;
            });
        });
    }

    private void showPopupMenu(View view, int position) {
        if (position < 0 || position >= assignmentList.size()) return;
        Assignment assignment = assignmentList.get(position);
        PopupMenu popup = new PopupMenu(view.getContext(), view);
        popup.getMenuInflater().inflate(R.menu.item_popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.popup_view_details) {
                showAssignmentDetailsDialog(view.getContext(), assignment);
                return true;
            } else if (id == R.id.popup_edit) {
                Toast.makeText(view.getContext(), "Editing: " + assignment.getTitle(), Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.popup_delete) {
                deleteAssignment(view.getContext(), position);
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void deleteAssignment(Context context, int position) {
        if (position >= 0 && position < assignmentList.size()) {
            Assignment removed = assignmentList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, assignmentList.size());
            Toast.makeText(context, "Deleted assignment: " + removed.getTitle(), Toast.LENGTH_SHORT).show();
        }
    }

    private void showAssignmentDetailsDialog(Context context, Assignment assignment) {
        new AlertDialog.Builder(context)
                .setTitle(assignment.getCourseCode() + ": " + assignment.getTitle())
                .setMessage("Due Date: " + assignment.getDueDate() + "\n" +
                        "Status: " + assignment.getStatus())
                .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public int getItemCount() {
        return assignmentList != null ? assignmentList.size() : 0;
    }

    public static class AssignmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvAssignmentCourseCode, tvAssignmentTitle, tvAssignmentDueDate, tvAssignmentStatus;
        ImageView btnItemOverflow;

        public AssignmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAssignmentCourseCode = itemView.findViewById(R.id.tvAssignmentCourseCode);
            tvAssignmentTitle = itemView.findViewById(R.id.tvAssignmentTitle);
            tvAssignmentDueDate = itemView.findViewById(R.id.tvAssignmentDueDate);
            tvAssignmentStatus = itemView.findViewById(R.id.tvAssignmentStatus);
            btnItemOverflow = itemView.findViewById(R.id.btnItemOverflow);
        }
    }
}
