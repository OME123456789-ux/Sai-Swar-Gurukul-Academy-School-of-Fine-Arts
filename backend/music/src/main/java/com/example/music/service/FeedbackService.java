package com.example.music.service;

import com.example.music.dto.FeedbackRequest;
import com.example.music.dto.FeedbackResponse;
import com.example.music.entity.Feedback;
import com.example.music.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    @Transactional
    public FeedbackResponse submitFeedback(FeedbackRequest request) {
        Feedback feedback = new Feedback();
        feedback.setName(request.getName().trim());
        feedback.setFeedback(request.getFeedback().trim());

        Feedback savedFeedback = feedbackRepository.save(feedback);

        FeedbackResponse response = mapToResponse(savedFeedback);
        response.setMessage("Feedback submitted successfully!");
        return response;
    }

    public List<FeedbackResponse> getAllFeedbacks() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private FeedbackResponse mapToResponse(Feedback feedback) {
        FeedbackResponse response = new FeedbackResponse();
        response.setId(feedback.getId());
        response.setName(feedback.getName());
        response.setFeedback(feedback.getFeedback());
        response.setCreatedAt(feedback.getCreatedAt());
        return response;
    }
}

