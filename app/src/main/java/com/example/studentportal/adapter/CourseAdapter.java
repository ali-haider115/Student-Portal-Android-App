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
import com.example.studentportal.model.Course;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final List<Course> courseList;

    public CourseAdapter(List<Course> courseList) {
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.tvCourseCode.setText(course.getCourseId());
        holder.tvCourseTitle.setText(course.getCourseName());
        holder.tvCourseInstructor.setText("Instructor: " + course.getInstructorName());
        holder.tvCourseCredits.setText(course.getCreditHours() + " Credits");
        holder.tvCourseGrade.setText("Grade: " + course.getGrade());
        holder.tvCourseSchedule.setText("Schedule: " + course.getSchedule());

        // Regular Item Click
        holder.itemView.setOnClickListener(v -> showCourseDetailsDialog(v.getContext(), course));

        // Popup Menu on Three-Dot Overflow Icon
        holder.btnItemOverflow.setOnClickListener(v -> showPopupMenu(v, holder.getBindingAdapterPosition()));

        // Context Menu on Long Press
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            menu.setHeaderTitle(course.getCourseId() + " - " + course.getCourseName());
            MenuItem viewItem = menu.add(ContextMenu.NONE, 1, 1, "View Course Details");
            MenuItem editItem = menu.add(ContextMenu.NONE, 2, 2, "Edit Course");
            MenuItem deleteItem = menu.add(ContextMenu.NONE, 3, 3, "Delete Course");

            int currentPos = holder.getBindingAdapterPosition();
            viewItem.setOnMenuItemClickListener(item -> {
                showCourseDetailsDialog(v.getContext(), course);
                return true;
            });

            editItem.setOnMenuItemClickListener(item -> {
                Toast.makeText(v.getContext(), "Edit requested for: " + course.getCourseId(), Toast.LENGTH_SHORT).show();
                return true;
            });

            deleteItem.setOnMenuItemClickListener(item -> {
                deleteCourse(v.getContext(), currentPos);
                return true;
            });
        });
    }

    private void showPopupMenu(View view, int position) {
        if (position < 0 || position >= courseList.size()) return;
        Course course = courseList.get(position);
        PopupMenu popup = new PopupMenu(view.getContext(), view);
        popup.getMenuInflater().inflate(R.menu.item_popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.popup_view_details) {
                showCourseDetailsDialog(view.getContext(), course);
                return true;
            } else if (id == R.id.popup_edit) {
                Toast.makeText(view.getContext(), "Editing " + course.getCourseId(), Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.popup_delete) {
                deleteCourse(view.getContext(), position);
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void deleteCourse(Context context, int position) {
        if (position >= 0 && position < courseList.size()) {
            Course removed = courseList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, courseList.size());
            Toast.makeText(context, "Deleted course: " + removed.getCourseId(), Toast.LENGTH_SHORT).show();
        }
    }

    private void showCourseDetailsDialog(Context context, Course course) {
        new AlertDialog.Builder(context)
                .setTitle(course.getCourseId() + ": " + course.getCourseName())
                .setMessage("Instructor: " + course.getInstructorName() + "\n" +
                        "Credit Hours: " + course.getCreditHours() + "\n" +
                        "Grade: " + course.getGrade() + "\n" +
                        "Schedule: " + course.getSchedule())
                .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public int getItemCount() {
        return courseList != null ? courseList.size() : 0;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        TextView tvCourseCode, tvCourseTitle, tvCourseInstructor, tvCourseCredits, tvCourseGrade, tvCourseSchedule;
        ImageView btnItemOverflow;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCourseCode = itemView.findViewById(R.id.tvCourseCode);
            tvCourseTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvCourseInstructor = itemView.findViewById(R.id.tvCourseInstructor);
            tvCourseCredits = itemView.findViewById(R.id.tvCourseCredits);
            tvCourseGrade = itemView.findViewById(R.id.tvCourseGrade);
            tvCourseSchedule = itemView.findViewById(R.id.tvCourseSchedule);
            btnItemOverflow = itemView.findViewById(R.id.btnItemOverflow);
        }
    }
}
