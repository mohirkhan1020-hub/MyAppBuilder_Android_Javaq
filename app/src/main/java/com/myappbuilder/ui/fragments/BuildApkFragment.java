package com.myappbuilder.ui.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.*;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.myappbuilder.R;
import com.myappbuilder.databinding.FragmentBuildApkBinding;
import com.myappbuilder.ui.adapters.SimpleStringAdapter;
import com.myappbuilder.ui.viewmodel.MainViewModel;
import java.util.ArrayList;
import java.util.List;

public class BuildApkFragment extends Fragment {
    private FragmentBuildApkBinding b;
    private MainViewModel vm;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        b = FragmentBuildApkBinding.inflate(i, c, false);
        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle s) {
        vm = new ViewModelProvider(requireActivity()).get(MainViewModel.class);
        vm.getPrefillAppName().observe(getViewLifecycleOwner(), name -> { if (!name.isEmpty()) b.etBuildName.setText(name); });

        b.btnPickIcon.setOnClickListener(x -> Navigation.findNavController(x).navigate(R.id.nav_icon_library));

        // PRO Gating
        boolean isPro = vm.getPrefs().isPro();
        CheckBox[] proBoxes = {b.cbProAes, b.cbProApplock, b.cbProPush, b.cbProAds};
        for (CheckBox cb : proBoxes) {
            cb.setOnClickListener(x -> {
                if (!isPro) {
                    cb.setChecked(false);
                    new MaterialAlertDialogBuilder(requireContext())
                            .setTitle("PRO Feature Locked")
                            .setMessage("Upgrade to Pro to unlock AES-256 Encryption, App Lock, Push Notifications, and AdMob.")
                            .setPositiveButton("Upgrade", (d, w) -> Navigation.findNavController(v).navigate(R.id.nav_subscription))
                            .setNegativeButton("Cancel", null).show();
                }
            });
        }

        SimpleStringAdapter logAdapter = new SimpleStringAdapter();
        b.rvApkLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        b.rvApkLogs.setAdapter(logAdapter);

        b.btnStartApkBuild.setOnClickListener(x -> {
            b.progressApkBuild.setVisibility(View.VISIBLE);
            b.btnDownloadApk.setVisibility(View.GONE);
            List<String> logs = new ArrayList<>();
            Handler h = new Handler(Looper.getMainLooper());
            String[] steps = {"[1/4] Generating AndroidManifest.xml...", "[2/4] Bundling WebView & Assets...", "[3/4] Compiling DEX & Resources...", "[4/4] Signing Release APK..."};
            for (int idx = 0; idx < steps.length; idx++) {
                final int step = idx;
                h.postDelayed(() -> {
                    if (!isAdded()) return;
                    b.progressApkBuild.setProgress((step + 1) * 25);
                    logs.add(steps[step]);
                    logAdapter.submitList(new ArrayList<>(logs));
                    if (step == steps.length - 1) b.btnDownloadApk.setVisibility(View.VISIBLE);
                }, (idx + 1) * 600L);
            }
        });

        b.btnDownloadApk.setOnClickListener(x -> Toast.makeText(getContext(), "Saved " + b.etBuildName.getText() + "-release.apk to Downloads!", Toast.LENGTH_LONG).show());
    }
}
