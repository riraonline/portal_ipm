package com.example.portalipm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

public class AgendaFragment extends Fragment {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    public static AgendaFragment newInstance(String nama, String username, String status) {
        AgendaFragment fragment = new AgendaFragment();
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
        View view = inflater.inflate(R.layout.fragment_agenda, container, false);

        String status = getArguments() != null ? getArguments().getString(ARG_STATUS, "User") : "User";
        boolean isAdmin = "Admin".equals(status);

        AppCompatButton btnAdd = view.findViewById(R.id.btnAddAgenda);
        LinearLayout bannerReadOnly = view.findViewById(R.id.bannerReadOnly);

        if (isAdmin) {
            btnAdd.setVisibility(View.VISIBLE);
            bannerReadOnly.setVisibility(View.GONE);
            btnAdd.setOnClickListener(v ->
                    new AlertDialog.Builder(requireContext())
                            .setTitle("Tambah Agenda (Admin)")
                            .setMessage("Fitur tambah agenda aktif untuk Admin. Hubungkan ke database/API untuk penyimpanan permanen.")
                            .setPositiveButton("Mengerti", null)
                            .show()
            );
        } else {
            btnAdd.setVisibility(View.GONE);
            bannerReadOnly.setVisibility(View.VISIBLE);
        }

        bindAgendaItem(view, R.id.agenda1, "Taruna Melati I (TM I)",
                "Bidang: Perkaderan\nSasaran: Calon pengurus & kader aktif\nMateri: Al-Islam, Kemuhammadiyahan, Kepemimpinan.", isAdmin);
        bindAgendaItem(view, R.id.agenda2, "Kajian Pelajar & Tadarus Rutin",
                "Bidang: KDI (Kajian Dakwah Islam)\nJadwal: Setiap Jumat sore\nLokasi: Aula / Mushola sekolah.", isAdmin);
        bindAgendaItem(view, R.id.agenda3, "Gerakan Literasi Pelajar",
                "Bidang: PIP (Pengkajian Ilmu Pengetahuan)\nKegiatan: Bedah buku, diskusi esai, dan mading digital.", isAdmin);
        bindAgendaItem(view, R.id.agenda4, "Pekan Kreativitas & Olahraga Pelajar",
                "Bidang: ASBO\nKegiatan: Turnamen olahraga, pentas seni, dan lomba desain poster.", isAdmin);
        bindAgendaItem(view, R.id.agenda5, "Fortasi",
                "Bidang: Perkaderan\nKegiatan: Orientasi siswa baru sekaligus sosialisasi visi IPM.", isAdmin);

        return view;
    }

    private void bindAgendaItem(View root, int id, String title, String detail, boolean isAdmin) {
        root.findViewById(id).setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(requireContext())
                    .setTitle(title)
                    .setMessage(detail)
                    .setNegativeButton("Tutup", null);
            if (isAdmin) {
                builder.setPositiveButton("Edit (Demo)", (dialog, which) ->
                        Toast.makeText(requireContext(), "Membuka mode edit untuk " + title, Toast.LENGTH_SHORT).show()
                );
            }
            builder.show();
        });
    }
}
