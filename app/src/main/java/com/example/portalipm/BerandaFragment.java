package com.example.portalipm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class BerandaFragment extends Fragment {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    public static BerandaFragment newInstance(String nama, String username, String status) {
        BerandaFragment fragment = new BerandaFragment();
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
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        Bundle args = getArguments();
        String nama = args != null ? args.getString(ARG_NAMA, "Pengguna IPM") : "Pengguna IPM";
        String status = args != null ? args.getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = "Admin".equals(status);

        TextView tvWelcomeName = view.findViewById(R.id.tvWelcomeName);
        TextView tvStatusTitle = view.findViewById(R.id.tvStatusTitle);
        TextView tvAccessBadge = view.findViewById(R.id.tvAccessBadge);
        TextView tvAccessInfo = view.findViewById(R.id.tvAccessInfo);
        ImageView ivStatusIcon = view.findViewById(R.id.ivStatusIcon);
        LinearLayout cardAccessInfo = view.findViewById(R.id.cardAccessInfo);
        LinearLayout layoutAdmin = view.findViewById(R.id.layoutAdminFeatures);
        LinearLayout layoutUser = view.findViewById(R.id.layoutUserFeatures);

        tvWelcomeName.setText(nama);
        tvStatusTitle.setText(status);

        if (isAdmin) {
            ivStatusIcon.setImageResource(R.drawable.ic_shield);
            tvAccessBadge.setText("AKSES PENUH");
            tvAccessBadge.setBackgroundResource(R.drawable.nb_badge_admin);
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.nb_white));
            cardAccessInfo.setBackgroundResource(R.drawable.nb_card_green_soft);
            tvAccessInfo.setText("Sebagai Admin, Anda dapat mengakses seluruh fitur pengelolaan organisasi IPM.");
            layoutAdmin.setVisibility(View.VISIBLE);
            layoutUser.setVisibility(View.GONE);
        } else {
            ivStatusIcon.setImageResource(R.drawable.ic_groups);
            tvAccessBadge.setText("AKSES TERBATAS");
            tvAccessBadge.setBackgroundResource(R.drawable.nb_badge_user);
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.nb_black));
            cardAccessInfo.setBackgroundResource(R.drawable.nb_card_red_soft);
            tvAccessInfo.setText("Sebagai User, Anda hanya dapat melihat informasi umum dan tidak dapat mengubah data.");
            layoutAdmin.setVisibility(View.GONE);
            layoutUser.setVisibility(View.VISIBLE);
        }

        // Listener fitur Admin
        bindInfoCard(view, R.id.featKelolaKader, "Kelola Kader",
                "Total kader aktif tercatat: 48 pelajar (12 Pengurus Inti, 36 Anggota).");
        bindInfoCard(view, R.id.featDataRanting, "Data Ranting & Cabang",
                "Tersedia 1 Pimpinan Ranting aktif di bawah naungan Pimpinan Cabang IPM.");
        bindInfoCard(view, R.id.featLaporanProker, "Laporan Proker",
                "5 program kerja semester ini telah berjalan (80% realisasi kegiatan).");
        bindInfoCard(view, R.id.featAdminPengumuman, "Pengumuman IPM",
                "Rapat koordinasi persiapan Taruna Melati I dilaksanakan akhir pekan depan.");
        bindInfoCard(view, R.id.featPengaturan, "Pengaturan Sistem",
                "Kelola konfigurasi akses Admin/User dan identitas periode kepengurusan.");
        bindInfoCard(view, R.id.featBantuan, "Bantuan Teknis",
                "Hubungi Sekretariat PD IPM setempat untuk panduan administrasi aplikasi.");

        // Listener fitur User
        bindInfoCard(view, R.id.featUserAgenda, "Agenda Terdekat",
                "Silakan buka tab Agenda di menu bawah untuk melihat daftar jadwal kegiatan.");
        bindInfoCard(view, R.id.featUserPengumuman, "Pengumuman IPM",
                "Pendaftaran peserta Taruna Melati I telah dibuka bagi seluruh kader.");
        bindInfoCard(view, R.id.featUserProfil, "Profil Kader",
                "Buka tab Profil di menu bawah untuk melihat Kartu Tanda Anggota (KTA) digital Anda.");
        bindInfoCard(view, R.id.featUserLocked, "Akses Ditolak",
                "Fitur pengelolaan data hanya dapat diakses oleh akun berstatus Admin.");

        return view;
    }

    private void bindInfoCard(View root, int id, String title, String message) {
        root.findViewById(id).setOnClickListener(v ->
                new AlertDialog.Builder(requireContext())
                        .setTitle(title)
                        .setMessage(message)
                        .setPositiveButton("Tutup", null)
                        .show()
        );
    }
}
