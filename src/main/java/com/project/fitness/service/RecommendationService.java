package com.project.fitness.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.model.Activity;
import com.model.Recommendation;
import com.model.User;
import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RecommendationService {

	private final UserRepository userRepository;
	private final ActivityRepository activityRepository;
	private final RecommendationRepository recommendationRepository;

	public Recommendation generateRecommendation(RecommendationRequest request) {

		User user = userRepository.findById(request.getUserId())
				.orElseThrow(() -> new RuntimeException("User Not Found :" + request.getUserId()));

		Activity activity = activityRepository.findById(request.getActivityId())
				.orElseThrow(() -> new RuntimeException("User Not Found :" + request.getActivityId()));

		Recommendation recommendation = Recommendation.builder().user(user).activity(activity)
				.improvements(request.getImprovements()).suggestions(request.getSuggestions())
				.safety(request.getSafety()).build();

		Recommendation savedRecommendation = recommendationRepository.save(recommendation);

		return savedRecommendation;
	}

	public List<Recommendation> getUserRecommendation(String userId) {

		return recommendationRepository.findByUserId(userId);
	}

	public List<Recommendation> getActivityRecommendation(String activityId) {
		// TODO Auto-generated method stub
		return recommendationRepository.findByActivityId(activityId);
	}

}
