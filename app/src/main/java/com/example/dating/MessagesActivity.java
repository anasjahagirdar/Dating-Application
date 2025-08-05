package com.example.dating;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MessagesActivity extends AppCompatActivity {

    private RecyclerView messagesRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messages);

        messagesRecyclerView = findViewById(R.id.messagesRecyclerView);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<MessageItem> messageItems = new ArrayList<>();
        messageItems.add(new MessageItem("Alex", "Hey, how are you?", "2:30 PM", 2, R.drawable.image1));
        messageItems.add(new MessageItem("Emily", "See you later!", "3:15 PM", 0, R.drawable.image2));
        messageItems.add(new MessageItem("John", "What's up?", "4:00 PM", 1, R.drawable.image3));
        messageItems.add(new MessageItem("Sarah", "I'm on my way!", "4:45 PM", 3, R.drawable.image1));
        messageItems.add(new MessageItem("David", "Let's grab lunch?", "5:30 PM", 0, R.drawable.image2));

        MessagesAdapter messagesAdapter = new MessagesAdapter(messageItems);
        messagesRecyclerView.setAdapter(messagesAdapter);
    }

    public static class MessageItem {
        private String name;
        private String message;
        private String time;
        private int unreadCount;
        private int profileImageResource;

        public MessageItem(String name, String message, String time, int unreadCount, int profileImageResource) {
            this.name = name;
            this.message = message;
            this.time = time;
            this.unreadCount = unreadCount;
            this.profileImageResource = profileImageResource;
        }

        public String getName() {
            return name;
        }

        public String getMessage() {
            return message;
        }

        public String getTime() {
            return time;
        }

        public int getUnreadCount() {
            return unreadCount;
        }

        public int getProfileImageResource() {
            return profileImageResource;
        }
    }

    private static class MessagesAdapter extends RecyclerView.Adapter<MessagesAdapter.ViewHolder> {
        private List<MessageItem> messageItems;

        public MessagesAdapter(List<MessageItem> messageItems) {
            this.messageItems = messageItems;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.message_item, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            MessageItem messageItem = messageItems.get(position);
            holder.nameTextView.setText(messageItem.getName());
            holder.messageTextView.setText(messageItem.getMessage());
            holder.timeTextView.setText(messageItem.getTime());
            holder.unreadCountTextView.setText(String.valueOf(messageItem.getUnreadCount()));
            holder.profileImage.setImageResource(messageItem.getProfileImageResource());

            if (messageItem.getUnreadCount() > 0) {
                holder.unreadCountTextView.setVisibility(View.VISIBLE);
            } else {
                holder.unreadCountTextView.setVisibility(View.GONE);
            }

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String clickedUserName = messageItem.getName();
                    Log.d("MessagesActivity", "Starting MessageBoxActivity with userName: " + clickedUserName);
                    Log.d("MessagesActivity", "Intent Class: " + MessageBoxActivity.class.getName());
                    Intent messageBoxIntent = new Intent(v.getContext(), MessageBoxActivity.class);
                    messageBoxIntent.putExtra("userName", clickedUserName);
                    v.getContext().startActivity(messageBoxIntent);
                }
            });
        }

        @Override
        public int getItemCount() {
            return messageItems.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView profileImage;
            TextView nameTextView;
            TextView messageTextView;
            TextView timeTextView;
            TextView unreadCountTextView;

            public ViewHolder(View itemView) {
                super(itemView);
                profileImage = itemView.findViewById(R.id.profileImage);
                nameTextView = itemView.findViewById(R.id.nameTextView);
                messageTextView = itemView.findViewById(R.id.messageTextView);
                timeTextView = itemView.findViewById(R.id.timeTextView);
                unreadCountTextView = itemView.findViewById(R.id.unreadCountTextView);
            }
        }
    }
}