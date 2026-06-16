package com.wasap2.msmessages;

import com.wasap2.msmessages.controller.MessageController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class MsmessagesApplicationTests {

    @Autowired
    private MessageController messageController;

    @Test
    void contextLoads() {
        assertThat(messageController).isNotNull();
    }

    @Test
    void testInitialMessageExists() {
        var messages = messageController.getAll();

        assertThat(messages).isNotNull();
        assertThat(messages.size()).isGreaterThan(0);
    }
}