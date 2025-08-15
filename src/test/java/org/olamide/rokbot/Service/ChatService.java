package org.olamide.rokbot.Service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ChatService {
    @Test
    public void testThatUserCanSendMessageAndGetResponse(){
        ChatRequest request = new ChatRequest();
        request.setMessage("Hi,can i ask")
    }
}
