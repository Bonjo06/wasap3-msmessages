package com.wasap2.msmessages;

import com.wasap2.msmessages.model.Message;
import com.wasap2.msmessages.repository.MessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class MessageRepositoryTest {

    @Autowired
    private MessageRepository repository;

    @Test
    void saveMessage() {

        Message message = new Message(
                1L,
                "Mensaje de prueba"
        );

        Message saved = repository.save(message);

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getText()).isEqualTo("Mensaje de prueba");
    }

    @Test
    void findAllMessages() {

        repository.save(new Message(1L, "Hola"));
        repository.save(new Message(2L, "Mundo"));

        List<Message> messages = repository.findAll();

        assertThat(messages).isNotNull();
        assertThat(messages.size()).isGreaterThan(0);
    }

    @Test
    void findMessageById() {

        Message saved = repository.save(
                new Message(1L, "Mensaje importante")
        );

        Message found = repository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getText()).isEqualTo("Mensaje importante");
    }
}