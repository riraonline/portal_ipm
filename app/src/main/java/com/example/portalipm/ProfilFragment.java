package com.example.portalipm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class ProfilFragment extends Fragment {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    public static ProfilFragment newInstance(String nama, String username, String status) {
        ProfilFragment fragment = new ProfilFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAMA, nama);
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profil, container, false);

        Bundle args = getArguments();
        String nama = args != null ? args.getString(ARG_NAMA, "Pengguna IPM") : "Pengguna IPM";
        String username = args != null ? args.getString(ARG_USERNAME, "user") : "user";
        String status = args != null ? args.getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = "Admin".equals(status);

        TextView tvNama = view.findViewById(R.id.tvProfilNama);
        TextView tvJabatan = view.findViewById(R.id.tvProfilJabatan);
        TextView tvUsername = view.findViewById(R.id.tvProfilUsername);
        TextView tvBadge = view.findViewById(R.id.tvProfilBadge);
        TextView tvPermissions = view.findViewById(R.id.tvProfilPermissions);

        tvNama.setText(nama);
        tvUsername.setText("Username: @" + username);

        if (isAdmin) {
            tvJabatan.setText("Ketua Umum PR IPM • Akses Penuh");
            tvBadge.setText("ADMIN");
            tvBadge.setBackgroundResource(R.drawable.nb_badge_admin);
            tvBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.nb_white));
            tvPermissions.setText(
                    "✓ Melihat & mengelola data kader\n"
                            + "✓ Mengakses data ranting & laporan proker\n"
                            + "✓ Menambah & mengedit agenda kegiatan\n"
                            + "✓ Mengatur konfigurasi & pengumuman"
            );
        } else {
            tvJabatan.setText("Anggota Kader IPM • Akses Terbatas");
            tvBadge.setText("USER");
            tvBadge.setBackgroundResource(R.drawable.nb_badge_red);
            tvBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.nb_white));
            tvPermissions.setText(
                    "✓ Melihat jadwal agenda & proker IPM\n"
                            + "✓ Membaca pengumuman terbaru\n"
                            + "✓ Melihat KTA digital & profil sendiri\n"
                            + "✕ Tidak dapat mengubah data kader/ranting"
            );
        }

        return view;
    }
}
