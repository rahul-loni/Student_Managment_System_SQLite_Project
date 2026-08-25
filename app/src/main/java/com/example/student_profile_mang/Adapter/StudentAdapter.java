package com.example.student_profile_mang.Adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.student_profile_mang.Add_Edit;
import com.example.student_profile_mang.DatabaseHelper;
import com.example.student_profile_mang.R;
import com.example.student_profile_mang.StudentModel;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    private Context context;
    private ArrayList<StudentModel> studentList;
    private DatabaseHelper databaseHelper;

    public StudentAdapter(Context context, ArrayList<StudentModel> studentList) {
        this.context = context;
        this.studentList = studentList;
        this.databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context).inflate(
                R.layout.items,
                parent,
                false
        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        StudentModel student = studentList.get(position);

        holder.txtId.setText("ID: " + student.getId());
        holder.txtName.setText(student.getName());
        holder.txtDescription.setText(student.getDescription());
        holder.txtMarks.setText("Marks: " + student.getMarks());

        // Display image
        if (student.getImageUri() != null &&
                !student.getImageUri().isEmpty()) {

            try {
                holder.imageView.setImageURI(
                        Uri.parse(student.getImageUri())
                );
            } catch (Exception e) {
                holder.imageView.setImageResource(
                        R.drawable.ic_launcher_foreground
                );
            }

        } else {
            holder.imageView.setImageResource(
                    R.drawable.ic_launcher_foreground
            );
        }

        // EDIT
        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    Add_Edit.class
            );

            intent.putExtra("MODE", "EDIT");

            intent.putExtra(
                    "ID",
                    student.getId()
            );

            intent.putExtra(
                    "NAME",
                    student.getName()
            );

            intent.putExtra(
                    "DESCRIPTION",
                    student.getDescription()
            );

            intent.putExtra(
                    "MARKS",
                    student.getMarks()
            );

            intent.putExtra(
                    "IMAGE_URI",
                    student.getImageUri()
            );

            context.startActivity(intent);
        });

        // DELETE
        holder.btnDelete.setOnClickListener(v -> {

            int result = databaseHelper.deleteData(
                    student.getId()
            );

            if (result > 0) {

                studentList.remove(position);

                notifyItemRemoved(position);

                Toast.makeText(
                        context,
                        "Student deleted successfully",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        context,
                        "Delete failed",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imageView;

        TextView txtId;
        TextView txtName;
        TextView txtDescription;
        TextView txtMarks;

        Button btnEdit;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(
                    R.id.imageView
            );

            txtName = itemView.findViewById(
                    R.id.txtName
            );

            txtDescription = itemView.findViewById(
                    R.id.txtDescription
            );

            txtMarks = itemView.findViewById(
                    R.id.txtMarks
            );

            btnEdit = itemView.findViewById(
                    R.id.btnEdit
            );

            btnDelete = itemView.findViewById(
                    R.id.btnDelete
            );
        }
    }
}