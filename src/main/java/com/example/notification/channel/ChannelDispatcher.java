package com.example.notification.channel;

import com.example.notification.domain.Notification;
import com.example.notification.domain.enums.Channel;

public interface ChannelDispatcher {
    Channel channel();
    DispatchResult dispatch(Notification notification);
}
