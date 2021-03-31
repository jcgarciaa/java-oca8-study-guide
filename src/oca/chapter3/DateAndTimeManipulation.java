package oca.chapter3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalUnit;

public class DateAndTimeManipulation {

	public static void main(String[] args) {
		LocalDateTime dateTime;
		LocalDate date;
		LocalTime time;

		System.out.println(date = LocalDate.now());
		System.out.println(LocalDate.of(2019, 1, 1));
		System.out.println(LocalDate.of(2019, Month.JANUARY, 1));

		System.out.println(time = LocalTime.now());
		System.out.println(LocalTime.of(12, 0));
		System.out.println(LocalTime.of(12, 0, 30));
		System.out.println(LocalTime.of(12, 0, 30, 500));

		System.out.println(dateTime = LocalDateTime.now());
		System.out.println(LocalDateTime.of(date, time));
		System.out.println(LocalDateTime.of(2019, 1, 1, 12, 0));
		System.out.println(LocalDateTime.of(2019, 1, 1, 12, 0, 30));
		System.out.println(LocalDateTime.of(2019, 1, 1, 12, 0, 30, 500));
		System.out.println(LocalDateTime.of(2019, Month.JANUARY, 1, 12, 0));
		System.out.println(LocalDateTime.of(2019, Month.JANUARY, 1, 12, 0, 30));
		System.out.println(LocalDateTime.of(2019, Month.JANUARY, 1, 12, 0, 30, 500));

		// date an time classes are immutable, so remember to assign the results of operations to a new variable
		LocalDate today = LocalDate.now();
		LocalDate tomorrow = today.plusDays(1);
		LocalDate nextMonth = today.plus(1, ChronoUnit.MONTHS);
	}
}
