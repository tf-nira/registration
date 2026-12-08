package io.mosip.registration.processor.core.anonymous.dto;

import java.util.List;

import lombok.Data;

@Data
public class AnonymousProfileDTO {

	private String processName;
	private String processStage;
	private String date;
	private String startDateTime;
	private String endDateTime;
	private int yearOfBirth;
	private String gender;
	private List<String> location;
	private List<String> preferredLanguages;
	private List<String> channel;
	private List<ExceptionsDTO> exceptions;
	private List<String> verified;
	private List<BiometricInfoDTO> biometricInfo;
	private DeviceDTO device;
	private List<String> documents;
	private List<String> assisted;
	private String enrollmentCenterId;
	private String status;
	private String disability;
	private String tribe;
	private String district;
	private String service;
	private String serviceType;
	private String creationDate;
	private String idSchemaVersion;
	private String applicantNationality;
	private String applicantLivingStatus;
	private String dualNationalityStatus;
	private String applicantOtherNationality;
	private String enrolmentCountry;
	private String citizenshipOrNationality;
	private String previousNationality;
	private String facilityType;
	private String facilityTypeCategory;
	private String facilityTypeSubCategory;
	private String primaryNationality;
	private String secondaryNationality;
	private String pollingStationResidence;
	private String pollingStationOrigin;
	private String highestLevelOfEducation;
	private String disabilities;
	private String residenceStatus;
	private String enrolmentStatus;
	private String applicantForeignResidenceCountry;
	private String appResCountryUGA;
	private String applicantPlaceOfResidenceDistrict;
	private String applicantPlaceOfEnrolmentDistrict;
	private String appBirCountryUGA;
	private String applicantPlaceOfBirthDistrict;
	private String appOriCountryUGA;
	private String applicantPlaceOfOriginDistrict;
	private String maritalStatus;


	
}