package com.learn.pubsub.impl;

import com.learn.pubsub.PubSubService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.stereotype.Service;

@Service
public class RedisPubSubServiceImpl implements PubSubService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final RedisMessageListenerContainer listenerContainer;

    public RedisPubSubServiceImpl(RedisTemplate<String, Object> redisTemplate,
                                     RedisMessageListenerContainer listenerContainer) {
        this.redisTemplate = redisTemplate;
        this.listenerContainer = listenerContainer;
    }

    @Override
    public void publish(String topic, String message) {
        redisTemplate.convertAndSend(topic, message);
    }

    @Override
    public void subscribe(String topic, MessageListener listener) {
        var adapter = new MessageListenerAdapter((org.springframework.data.redis.connection.MessageListener)
                (msg, pattern) -> {
                    String channel = new String(msg.getChannel());
                    String body = new String(msg.getBody());
                    listener.onMessage(channel, body);
                });

        listenerContainer.addMessageListener(adapter, new ChannelTopic(topic));
    }
}
