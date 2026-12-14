package io.mosip.registration.processor.reprocessor.constants;

public class ReprocessorConstants {

	public static final String BUS_OUT = "-bus-out";

	public static final String BUS_IN = "-bus-in";
	
	/** The Constant USER. */
	public static final String USER = "MOSIP_SYSTEM";
	//Based on the below ceylon chime version, the required ceylon dependencies are zipped 
	//and uploaded to artifactory and downloaded and unzipped while starting the docker container
	public static final String CEYLON_SCHEDULER = "ceylon:herd.schedule.chime/0.2.0";
	public static final String TIMER_EVENT= "scheduler:priority_reprocess_timer";
	public static final String TYPE = "type";
	public static final String SECONDS = "seconds";
	public static final String MINUTES = "minutes";
	public static final String HOURS = "hours";
	public static final String DAY_OF_MONTH = "days of month";
	public static final String MONTHS = "months";
	public static final String DAYS_OF_WEEK = "days of week";
	public static final String TYPE_VALUE = "registration.processor.reprocess.type";
	public static final String SECONDS_VALUE = "registration.processor.reprocess.seconds";
	public static final String MINUTES_VALUE = "registration.processor.reprocess.minutes";
	public static final String HOURS_VALUE = "registration.processor.reprocess.hours";
	public static final String DAY_OF_MONTH_VALUE = "registration.processor.reprocess.days_of_month";
	public static final String MONTHS_VALUE = "registration.processor.reprocess.months";
	public static final String DAYS_OF_WEEK_VALUE = "registration.processor.reprocess.days_of_week";
	public static final String CHIME = "chime";
	public static final String OPERATION = "operation";
	public static final String OPERATION_VALUE = "create";
	public static final String NAME = "name";
	public static final String NAME_VALUE = "scheduler:priority_reprocess_timer";
	public static final String DESCRIPTION = "description";
	public static final String REPROCESS_COMPLETE = "Reprocess Completed";
	public static final String TYPE_VALUE_PRIORITY = "registration.processor.reprocess.priority.type";
	public static final String SECONDS_VALUE_PRIORITY = "registration.processor.reprocess.priority.seconds";
	public static final String MINUTES_VALUE_PRIORITY = "registration.processor.reprocess.priority.minutes";
	public static final String HOURS_VALUE_PRIORITY = "registration.processor.reprocess.priority.hours";
	public static final String DAY_OF_MONTH_VALUE_PRIORITY = "registration.processor.reprocess.priority.days_of_month";
	public static final String MONTHS_VALUE_PRIORITY = "registration.processor.reprocess.priority.months";
	public static final String DAYS_OF_WEEK_VALUE_PRIORITY = "registration.processor.reprocess.priority.days_of_week";
	
}
