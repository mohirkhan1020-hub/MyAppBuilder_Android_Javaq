package com.myappbuilder.ui.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.myappbuilder.databinding.FragmentSettingsBinding;
import com.myappbuilder.ui.viewmodel.MainViewModel;

public class SettingsFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        FragmentSettingsBinding b = FragmentSettingsBinding.inflate(i, c, false);
        MainViewModel vm = new ViewModelProvider(requireActivity()).get(MainViewModel.class);

        b.etSetName.setText(vm.getPrefs().getUserName());
        b.etSetEmail.setText(vm.getPrefs().getUserEmail());
        b.swSetDark.setChecked(vm.getPrefs().isDarkTheme());
        b.swSetNotif.setChecked(vm.getPrefs().isNotificationsEnabled());
        b.swSetAutosave.setChecked(vm.getPrefs().isAutoSave());

        b.swSetDark.setOnCheckedChangeListener((btn, isChecked) -> {
            vm.getPrefs().setDarkTheme(isChecked);
            requireActivity().recreate();
        });

        b.btnSetSave.setOnClickListener(v -> {
            vm.getPrefs().setUserName(b.etSetName.getText().toString());
            vm.getPrefs().setUserEmail(b.etSetEmail.getText().toString());
            vm.getPrefs().setNotificationsEnabled(b.swSetNotif.isChecked());
            vm.getPrefs().setAutoSave(b.swSetAutosave.isChecked());
            Toast.makeText(getContext(), "Settings Saved!", Toast.LENGTH_SHORT).show();
        });

        b.btnSetLogout.setOnClickListener(v -> new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Logout")
                .setMessage("Sign out of MyAppBuilder?")
                .setPositiveButton("Logout", (d, w) -> Toast.makeText(getContext(), "Signed out", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Cancel", null).show());
        return b.getRoot();
    }
}
