package com.chatbot.faqbot;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@CrossOrigin(origins ="*")
@RequestMapping("/chat")
public class ChatbotController {

    @GetMapping
    public String getReply(@RequestParam(required = false) String message) {
        if(message == null || message.isEmpty()) {
            return "Hello! Please type a question after ?message=";
        }
        message = message.toLowerCase().trim();
        if(message.contains("hello")) 
            return "Hello! How can I assist you today?";
        else if(message.contains("price")) 
            return "You can find our pricing details on our website under the 'Pricing' section.";
        else if(message.contains("support"))
            return "Our support team is available 24/7. You can contact us via email at support@company.com.";
        else 
            return "I'm sorry, I didn't understand that. Can you please rephrase?";
            
    

        
               
    }
    @GetMapping("/")
    public String getDefault(){
        return "Hi! Please type a question after ?message=";
    }
    }
        // For demonstration purposes, we'll return a simple response

