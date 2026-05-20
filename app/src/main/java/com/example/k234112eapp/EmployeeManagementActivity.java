package com.example.k234112eapp;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class EmployeeManagementActivity extends AppCompatActivity {
    Button btnExit;
    ListView lvEmployee;
    ArrayList<String>listEmployee;
    ArrayAdapter<String>adapterEmployee;
    EditText edtName, edtID, edtPhone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        addViews();
        addEvents();
        loadData();
        setContentView(R.layout.activity_employee_management);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadData() {
        listEmployee.add("e1-MP-0123945867");
        listEmployee.add("e2-Pin-0982134576");
        listEmployee.add("e3-Bo-0872341928");
        listEmployee.add("e4-Tin-0218594376");
        listEmployee.add("e5-Sa-0912374653");
        adapterEmployee.notifyDataSetChanged();
    }

    private void addEvents() {
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processExit();
            }
        });
        lvEmployee.setOnClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                displayEmployeeInfor(i);
            }
        });
    }
    private void displayEmployeeInfor(int i) {
        String data=listEmployee.get(i);
        String[]items=data.split("-");
        //hiển thị item[0]--> item[2]--> name,item[2]--> phone
        edtID.setText(items[0]);
        edtName.setText(items[1]);
        edtPhone.setText(items[2]);

    }
    private void processExit() {
        Dialog custom=new Dialog(this);
        custom.setContentView(R.layout.custom_dialog);
        ImageView imgSave=custom.findViewById(R.id.imgYes);
        ImageView imgCancel=custom.findViewById(R.id.imgCancel);
        imgSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                custom.dismiss();
            }
        });
        imgCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                custom.dismiss();
            }
        });
        custom.show();
    }

    private void addViews() {
        btnExit = findViewById(R.id.btnExit);
        lvEmployee=findViewById(R.id.lvEmployee);
        listEmployee =new ArrayList<>();
        adapterEmployee = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listEmployee);
        lvEmployee.setAdapter(adapterEmployee);
        edtID=findViewById(R.id.editID);
        edtName=findViewById(R.id.edtID);
        edtPhone=findViewById(R.id.edtPhone);
    }
}