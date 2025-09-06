package com.coursefinder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coursefinder.entity.City;
import com.coursefinder.entity.State;
import com.coursefinder.repository.CityRepository;
import com.coursefinder.repository.StateRepository;

@Service
public class LocationService {

	@Autowired
	private StateRepository stateRepository;

	@Autowired
	private CityRepository cityRepository;

	public List<State> getAllStates() {
		return stateRepository.findAll();
	}

	public List<City> getCitiesByState(Long stateId) {
		return cityRepository.findByStateId(stateId);
	}

	public List<City> getCitiesByStateName(String stateName) {
		return cityRepository.findByState_StateName(stateName);
	}
}
