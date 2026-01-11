package com.example.czx4123.ui.home.python;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;


import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.czx4123.R;
import com.example.czx4123.adapter.PythonAdapter;
import com.example.czx4123.base.BaseFragment2;

public class PythonFragment extends BaseFragment2 {


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_python, container, false);
        RecyclerView recyclerView=root.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.addItemDecoration(new DividerItemDecoration(root.getContext(),DividerItemDecoration.VERTICAL));
        //PythonAdapter需要传递layout的资源id
        PythonAdapter pythonAdapter = new PythonAdapter(R.layout.item_python, null);
        recyclerView.setAdapter(pythonAdapter);
        PythonViewModel pythonViewModel=new ViewModelProvider(this).get(PythonViewModel.class);
        pythonViewModel.getPythonList().observe(getViewLifecycleOwner(),pythonBeans -> {
            pythonAdapter.setList(pythonBeans);
        });

        return root;
    }



}