package com.myappbuilder.ui.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.ArrayAdapter;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.myappbuilder.data.model.BuildLog;
import com.myappbuilder.databinding.FragmentGithubBuildBinding;
import com.myappbuilder.ui.adapters.SimpleStringAdapter;
import com.myappbuilder.ui.viewmodel.MainViewModel;
import com.myappbuilder.worker.GitHubBuildWorker;
import java.util.ArrayList;
import java.util.List;

public class GitHubBuildFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        FragmentGithubBuildBinding b = FragmentGithubBuildBinding.inflate(i, c, false);
        MainViewModel vm = new ViewModelProvider(requireActivity()).get(MainViewModel.class);

        b.spGhLang.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, new String[]{"Java", "Kotlin"}));

        SimpleStringAdapter adapter = new SimpleStringAdapter();
        b.rvGhLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        b.rvGhLogs.setAdapter(adapter);

        vm.getLogsForProject(999).observe(getViewLifecycleOwner(), logs -> {
            List<String> lines = new ArrayList<>();
            for (BuildLog l : logs) lines.add(l.line);
            adapter.submitList(lines);
        });

        b.btnGhStart.setOnClickListener(v -> {
            Data input = new Data.Builder()
                    .putInt("projectId", 999)
                    .putString("repoUrl", b.etGhRepo.getText().toString())
                    .putString("lang", b.spGhLang.getSelectedItem().toString())
                    .build();
            WorkManager.getInstance(requireContext()).enqueue(new OneTimeWorkRequest.Builder(GitHubBuildWorker.class).setInputData(input).build());
        });
        return b.getRoot();
    }
}
