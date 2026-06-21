package com.example.otobusuygulamasi;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class VoyageListActivity extends AppCompatActivity {

    TextView tvVoyageTitle;
    ListView lvVoyages;
    DatabaseHelper dbHelper;
    ArrayList<Voyage> voyageList;
    VoyageListAdapter adapter;
    String from, to, date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voyage_list);

        tvVoyageTitle = findViewById(R.id.tvVoyageTitle);
        lvVoyages = findViewById(R.id.lvVoyages);

        dbHelper = new DatabaseHelper(this);
        voyageList = new ArrayList<>();

        from = getIntent().getStringExtra("from");
        to = getIntent().getStringExtra("to");
        date = getIntent().getStringExtra("date");

        if (from != null && to != null) {
            tvVoyageTitle.setText(from + " ➔ " + to + " Seferleri (" + date + ")");
        }

        loadVoyages();
    }

    private void loadVoyages() {
        voyageList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM voyages WHERE departure=? AND arrival=? AND date=?",
                new String[]{from, to, date});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String time = cursor.getString(cursor.getColumnIndexOrThrow("time"));
                String price = cursor.getString(cursor.getColumnIndexOrThrow("price"));
                String company = (id % 2 == 0) ? "Kamil Koç" : "Metro Turizm";

                voyageList.add(new Voyage(id, company, time, price, from + " ➔ " + to));
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter = new VoyageListAdapter(voyageList);
        lvVoyages.setAdapter(adapter);
    }
    class VoyageListAdapter extends BaseAdapter {
        private List<Voyage> voyageList;

        public VoyageListAdapter(List<Voyage> list) { this.voyageList = list; }

        @Override
        public int getCount() { return voyageList.size(); }
        @Override
        public Object getItem(int position) { return voyageList.get(position); }
        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_voyage, parent, false);
            }

            Voyage v = voyageList.get(position);

            TextView tvTime = convertView.findViewById(R.id.tvItemTime);
            TextView tvCompany = convertView.findViewById(R.id.tvItemCompany);
            TextView tvRoute = convertView.findViewById(R.id.tvItemRoute);
            TextView tvPrice = convertView.findViewById(R.id.tvItemPrice);
            Button btnSelect = convertView.findViewById(R.id.btnSelectVoyage);

            tvTime.setText(v.time);
            tvCompany.setText(v.company);
            tvRoute.setText(v.route);
            tvPrice.setText(v.price + " TL");

            btnSelect.setOnClickListener(view -> {
                Intent intent = new Intent(parent.getContext(), SeatSelectionActivity.class);
                intent.putExtra("from", from);
                intent.putExtra("to", to);
                intent.putExtra("date", date);
                intent.putExtra("time", v.time);
                intent.putExtra("company", v.company);
                intent.putExtra("price", v.price);
                parent.getContext().startActivity(intent);
            });

            return convertView;
        }
    }
}