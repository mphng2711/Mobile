package com.example.k234112eapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import adapters.EmployeeAdapter;
import models.Department;
import models.Employee;

public class EmployeeAdvancedManagementActivity extends AppCompatActivity {
    ListView lvEmployee;EmployeeAdapter adapterEmployee; // Sử dụng một biến duy nhất cho Adapter
    ArrayList<Employee> listofEmployee;
    Spinner spDepartment;
    ArrayList<Department> listOfDepartment;
    ArrayAdapter<Department> adapterDepartment;
    ImageView imgAddEmployee, imgEditEmployee, imgDeleteEmployee;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_advanced_management);
        addViews();
        sampleData();
        addEvent();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addViews() {
        lvEmployee = findViewById(R.id.lvEmployee);
        listofEmployee = new ArrayList<>();
        adapterEmployee = new EmployeeAdapter(this, R.layout.item_custom_employee);
        lvEmployee.setAdapter(adapterEmployee);

        spDepartment = findViewById(R.id.spDepartment);
        listOfDepartment = new ArrayList<>();
        // Khởi tạo adapterDepartment để không bị NullPointerException
        adapterDepartment = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listOfDepartment);
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDepartment.setAdapter(adapterDepartment);
    }


    private void addEvent() {
        spDepartment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                adapterEmployee.clear();
                if (i == 0) {
                    // Nếu chọn index 0 ("All"): Hiển thị toàn bộ nhân viên từ các phòng ban (bắt đầu từ index 1)
                    for (int j = 1; j < listOfDepartment.size(); j++) {
                        adapterEmployee.addAll(listOfDepartment.get(j).getListOfEmployee());
                    }
                } else {
                    // Nếu chọn index khác 0: Hiển thị nhân viên của phòng ban được chọn
                    Department selectedDepartment = listOfDepartment.get(i);
                    adapterEmployee.addAll(selectedDepartment.getListOfEmployee());
                }
                adapterEmployee.notifyDataSetChanged();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        imgAddEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EmployeeAdvancedManagementActivity.this, AddEmployeeActivity.class);
            }
        });
    }

    private void sampleData() {
        Department d0=new Department("-1","All");
        Department d1=new Department("1","HR");
        Department d2=new Department("2","Phòng tài chính");
        Department d3=new Department("3","Phòng kỹ thuật");
        Department d4=new Department("4","Phòng hành chính");
        Department d5=new Department("5","Phòng CSKH");

        listOfDepartment.add(d0);

        listOfDepartment.add(d1);
        listOfDepartment.add(d2);
        listOfDepartment.add(d3);
        listOfDepartment.add(d4);
        listOfDepartment.add(d5);
        adapterDepartment.notifyDataSetChanged();

        d1.addEmployee(new Employee("1","Nguyễn Văn A","0987654321"));
        d1.addEmployee(new Employee("2","Nguyễn Văn B","0987654322"));
        d2.addEmployee(new Employee("3","Nguyễn Văn C","0987654323"));
        d3.addEmployee(new Employee("4","Nguyễn Văn D","0987654324"));
        d3.addEmployee(new Employee("5","Nguyễn Văn E","0987654325"));
        d2.addEmployee(new Employee("6","Nguyễn Văn F","0987654761"));
        d4.addEmployee(new Employee("7","Nguyễn Văn G","0987654821"));
        d4.addEmployee(new Employee("8","Nguyễn Văn H","0987654921"));
        d2.addEmployee(new Employee("9","Nguyễn Văn I","0987651021"));
        d5.addEmployee(new Employee("10","Nguyễn Văn K","091154321"));
        d5.addEmployee(new Employee("11","Nguyễn Văn L","0912654321"));
        d5.addEmployee(new Employee("12","Nguyễn Văn M","0987134321"));

        ArrayList<Employee> listEmp4=new ArrayList<>();
        listEmp4.add(new Employee("1","Nguyễn Văn A","0987654321"));
        listEmp4.add(new Employee("2","Nguyễn Văn B","0987654321"));

        adapterEmployee.addAll(listEmp4);
        adapterEmployee.notifyDataSetChanged();
    }

    }
