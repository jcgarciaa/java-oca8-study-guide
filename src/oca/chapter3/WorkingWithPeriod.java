package oca.chapter3;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;

public class WorkingWithPeriod {

	public static void main(String[] args) {
		// A zoo performs animal enrichment activities to give the animals something fun to do. The head zookeeper has decided to switch the toys every month.
		// This system will continue for three months to see how it works out.
		LocalDate start = LocalDate.of(2019, Month.JANUARY, 1);
		LocalDate end = LocalDate.of(2019, Month.MARCH, 31);
		performAnimalEnrichment(start, end);

		// The zookeeper now wants to try different schedules to see which works best.
		Period period = Period.ofMonths(1); // every 1 month
		performAnimalEnrichment(start, end, period);

		Period anually = Period.ofYears(1);		// every 1 year
		Period quarterly = Period.ofMonths(3);	// every 3 months
		Period every3weeks = Period.ofWeeks(3);
		Period everyOtherDay = Period.ofDays(2);
		Period yearAnd1Week = Period.of(1, 0, 7);

		// chaining methods is not correct when creating periods (although is valid) because ofXxx() methods are statics and only the final one would be prevalent
		Period wrong = Period.ofYears(1).ofWeeks(1); // this is the same as Period.ofWeeks(1)

		// for periods lesser than a day the Duration class can be used
		Duration daily = Duration.ofDays(1);
		Duration everyHour = Duration.ofHours(1);
	}

	// This code works fine. It adds a month to the date until it hits the end date
	// The problem is that this method can’t be reused.
	private static void performAnimalEnrichment(LocalDate start, LocalDate end) {
		LocalDate upTo = start;
		while (upTo.isBefore(end)) {
			System.out.println("give new toy: " + upTo);
			upTo = upTo.plusMonths(1);
		}
	}

	private static void performAnimalEnrichment(LocalDate start, LocalDate end, Period period) {
		LocalDate upTo = start;
		while (upTo.isBefore(end)) {
			System.out.println("give new toy: " + upTo);
			upTo = upTo.plus(period);
		}
	}

}
