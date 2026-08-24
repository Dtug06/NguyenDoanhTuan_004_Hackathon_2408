package org.example.hackathon_de04.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    @PostMapping("/chat")
    public String chat(
            @RequestParam String message,
            @RequestParam(defaultValue = "default") String conversationId) {

        return chatClient.prompt()
                .system("""
                        Bạn là trợ lý AI, hãy sử dụng các tool được đăng ký để trả lời câu hỏi của người dùng
                        
                        Yêu cầu nghiêm ngặt:
                        1. Chỉ sử dụng các tool được đăng ký để tìm câu trả lời
                        2. Nếu không tìm được tool nào để gọi và trả lời, hãy lịch sự trả lời chính xác như sau: "Xin lỗi,
                        tôi không có đủ thông tin để trả lời câu hỏi của bạn, bạn có thể hỏi câu hỏi khác"
                        3. Tuyệt đối không tự bịa thông tin để trả lời câu hỏi.
                       
                       
                     
                        """)
                .user(message)
                .advisors(advisor -> advisor.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .call()
                .content();
    }
}

