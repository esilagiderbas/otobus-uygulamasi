package com.example.otobusuygulamasi;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MyTicketsActivity extends AppCompatActivity {

    ListView listViewMyTickets;
    List<Ticket> myTicketsList;
    TicketListAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_tickets);

        listViewMyTickets = findViewById(R.id.listViewMyTickets);
        db = new DatabaseHelper(this);
        myTicketsList = new ArrayList<>();

        SharedPreferences pref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String currentUserEmail = pref.getString("userEmail", "");

        Cursor cursor = db.getUserTickets(currentUserEmail);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String company = cursor.getString(2);
                String route = cursor.getString(3);
                String dateTime = cursor.getString(4);
                String seatNum = cursor.getString(5);
                String price = cursor.getString(6);

                myTicketsList.add(new Ticket(id, company, route, dateTime, "Koltuk: " + seatNum, price));
            }
            cursor.close();
        }

        adapter = new TicketListAdapter(myTicketsList);
        listViewMyTickets.setAdapter(adapter);
    }

    static class Ticket {
        int id;
        String company, route, dateTime, seat, price;
        Ticket(int id, String company, String route, String dateTime, String seat, String price) {
            this.id = id;
            this.company = company;
            this.route = route;
            this.dateTime = dateTime;
            this.seat = seat;
            this.price = price;
        }
    }

    class TicketListAdapter extends BaseAdapter {
        List<Ticket> list;
        TicketListAdapter(List<Ticket> list) { this.list = list; }

        @Override
        public int getCount() { return list.size(); }
        @Override
        public Object getItem(int position) { return list.get(position); }
        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ticket, parent, false);
            }

            Ticket ticket = list.get(position);

            TextView tvCompany = convertView.findViewById(R.id.tvTicketCompany);
            TextView tvPrice = convertView.findViewById(R.id.tvTicketPrice);
            TextView tvRoute = convertView.findViewById(R.id.tvTicketRoute);
            TextView tvDateAndSeat = convertView.findViewById(R.id.tvTicketDateAndSeat);
            Button btnCancel = convertView.findViewById(R.id.btnCancelTicket);

            tvCompany.setText(ticket.company);
            tvPrice.setText(ticket.price);
            tvRoute.setText(ticket.route);
            tvDateAndSeat.setText(ticket.dateTime + " | " + ticket.seat);

            btnCancel.setOnClickListener(v -> {
                db.deleteTicket(ticket.id);
                Toast.makeText(MyTicketsActivity.this, "Biletiniz başarıyla iptal edildi. Koltuk boşa çıktı!", Toast.LENGTH_SHORT).show();
                list.remove(position);
                notifyDataSetChanged();
            });

            return convertView;
        }
    }
}