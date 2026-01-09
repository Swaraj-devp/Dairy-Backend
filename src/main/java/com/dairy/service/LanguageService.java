package com.dairy.service;

import java.util.List;
import java.util.Optional;

import com.dairy.entity.DefaultLanguage;

public interface LanguageService {

	Optional<DefaultLanguage> getdefaultLanguage();
	boolean changeDefaultLanguage(String lang);

	
	
	
}
