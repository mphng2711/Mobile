package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import adapters.EmployeeAdapter;
import models.Department;
import models.Employee;

public class EmployeeAdvancedManagementActivity extends AppCompatActivity {

    ListView lvEmployee;
    ArrayList<Employee> listOfEmployee;
    EmployeeAdapter adapterEmployee;

    Spinner spDepartment;
    ArrayList<Department> listOfDepartment;
    ArrayAdapter<Department> adapterDepartment;

    ImageView imgAddEmployee,imgEditEmployee,imgDeleteEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_advanced_management);
        addViews();
        sampleData();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.lvOrder), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        spDepartment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                Department selectedDepartment=listOfDepartment.get(i);
                adapterEmployee.clear();
                adapterEmployee.addAll(selectedDepartment.getListOfEmployee());
                adapterEmployee.notifyDataSetChanged();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        imgAddEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(EmployeeAdvancedManagementActivity.this,
                        AddEmployeeActivity.class);

                startActivityForResult(intent, 999);

            }
        });

    }

    private void sampleData() {
        Department d0=new Department("-1","-------ALL--------");
        Department d1=new Department("1","Phòng hành chính");
        Department d2=new Department("2","Phòng nhân sự");
        Department d3=new Department("3","Phòng tài chính");
        Department d4=new Department("4","Phòng kỹ thuật");

        listOfDepartment.add(d0);

        listOfDepartment.add(d1);
        listOfDepartment.add(d2);
        listOfDepartment.add(d3);
        listOfDepartment.add(d4);
        adapterDepartment.notifyDataSetChanged();

        d1.addEmployee(new Employee("1","Nguyễn Văn A","0123456781"));
        d1.addEmployee(new Employee("2","Nguyễn Văn B","0123456782"));
        d1.addEmployee(new Employee("3","Nguyễn Văn C","0123456783"));
        d2.addEmployee(new Employee("4","Nguyễn Văn D","0123456784"));
        d2.addEmployee(new Employee("5","Nguyễn Văn E","0123456785"));
        d3.addEmployee(new Employee("6","Nguyễn Văn F","0123456786"));
        d3.addEmployee(new Employee("7","Nguyễn Văn G","0123456787"));

        ArrayList<Employee> listOfEmp4=new ArrayList<>();
        listOfEmp4.add(new Employee("8","Nguyễn Văn H","0123456788"));
        listOfEmp4.add(new Employee("9","Nguyễn Văn I","0123456789"));
        listOfEmp4.add(new Employee("10","Nguyễn Văn J","0123456780"));
        listOfEmp4.add(new Employee("11","Nguyễn Văn k","0123456784"));
        d4.addListEmployee(listOfEmp4);

    }

    private void addViews() {
        lvEmployee=findViewById(R.id.lvEmployee);
        listOfEmployee=new ArrayList<>();
        adapterEmployee=new EmployeeAdapter(this,R.layout.item_custom_employee);
        listOfEmployee.add(new Employee("1","Nguyễn Văn A","0123456781"));
        listOfEmployee.add(new Employee("2","Nguyễn Văn B","0123456782"));
        listOfEmployee.add(new Employee("3","Nguyễn Văn C","0123456783"));
        listOfEmployee.add(new Employee("4","Nguyễn Văn D","0123456784"));
        listOfEmployee.add(new Employee("5","Nguyễn Văn E","0123456785"));
        adapterEmployee.addAll(listOfEmployee);
        lvEmployee.setAdapter(adapterEmployee);
        adapterEmployee.notifyDataSetChanged();


        spDepartment=findViewById(R.id.spDepartment);
        listOfDepartment=new ArrayList<>();
        adapterDepartment=new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                listOfDepartment);
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDepartment.setAdapter(adapterDepartment);

        imgAddEmployee  = findViewById(R.id.imgAddEmployee);
        imgEditEmployee = findViewById(R.id.imgEditEmployee);
        imgDeleteEmployee = findViewById(R.id.imgDeleteEmployee);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==999 && resultCode==888 && data != null)
        {
            Employee emp=(Employee)data.getSerializableExtra("NEW_EMPLOYEE");
            Department pHuman=listOfDepartment.get(2);
            pHuman.addEmployee(emp);
            adapterEmployee.clear();
            adapterEmployee.addAll(pHuman.getListOfEmployee());
            adapterEmployee.notifyDataSetChanged();
        }
    }
}