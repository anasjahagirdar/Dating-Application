package com.example.dating;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MessageBoxActivity extends AppCompatActivity {

    private RecyclerView messagesRecyclerView;
    private MessagesBoxAdapter messagesAdapter;
    private EditText messageEditText;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message_box);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        messagesRecyclerView = findViewById(R.id.messagesRecyclerView);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        messageEditText = findViewById(R.id.messageEditText);
        Button sendButton = findViewById(R.id.sendButton);

        userName = getIntent().getStringExtra("userName");
        if (userName != null) {
            Log.d("MessageBoxActivity", "User name received: " + userName);
            TextView userNameTextView = findViewById(R.id.userNameTextView);
            userNameTextView.setText(userName);
        } else {
            Log.e("MessageBoxActivity", "Error: User name not found in Intent");
            Toast.makeText(this, "Error: User name not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        List<Message> messages = new ArrayList<>();
        messages.add(new Message("Hey! How are you?", false));
        messages.add(new Message("I'm good, thanks! How about you?", true));

        messagesAdapter = new MessagesBoxAdapter(messages);
        messagesRecyclerView.setAdapter(messagesAdapter);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String messageText = messageEditText.getText().toString().trim();
                if (!messageText.isEmpty()) {
                    messages.add(new Message(messageText, true));
                    messagesAdapter.notifyDataSetChanged();
                    messageEditText.getText().clear();
                    messagesRecyclerView.scrollToPosition(messages.size() - 1);
                }
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private static class MessagesBoxAdapter extends RecyclerView.Adapter<MessagesBoxAdapter.ViewHolder> {

        private List<Message> messages;

        public MessagesBoxAdapter(List<Message> messages) {
            this.messages = messages;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.message_item_box, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Message message = messages.get(position);
            holder.messageTextView.setText(message.getText());
            if (message.isSent()) {
                holder.messageTextView.setBackgroundResource(R.drawable.message_background_sent);
            } else {
                holder.messageTextView.setBackgroundResource(R.drawable.message_background_received);
            }
        }

        @Override
        public int getItemCount() {
            return messages.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            TextView messageTextView;

            public ViewHolder(View itemView) {
                super(itemView);
                messageTextView = itemView.findViewById(R.id.messageTextView);
            }
        }
    }

    private static class Message {
        private String text;
        private boolean sent;

        public Message(String text, boolean sent) {
            this.text = text;
            this.sent = sent;
        }

        public String getText() {
            return text;
        }

        public boolean isSent() {
            return sent;
        }
    }
}