package com.learn.pubsub;

public interface PubSubService {
    void publish(String channel, String message);
    void subscribe(String channel, MessageListener messageListener);

    interface MessageListener{
        void onMessage(String channel, String message);
    }
}
