package org.olamide.rokbot.Service;

import org.junit.jupiter.api.Test;
import org.olamide.rokbot.dto.requests.ChatRequest;
import org.olamide.rokbot.dto.responses.ChatResponse;
import org.olamide.rokbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class ChatServiceTest {

    @Autowired
    private ChatService chatServiceTest;

    @Test
    public void testThatUserCanSendMessageAndGetResponse(){
        ChatRequest request = new ChatRequest();
        request.setMessage("Hi,can i ask");

        ChatResponse response = chatServiceTest.sendMessage(request);
        assertNotNull(response);
    }
}

