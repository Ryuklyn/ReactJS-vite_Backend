package com.spendsmart.spendsmart;

import com.spendsmart.spendsmart.model.ExpenseCategory;
import com.spendsmart.spendsmart.model.IncomeCategory;
import com.spendsmart.spendsmart.repository.ExcategoryRepository;
import com.spendsmart.spendsmart.repository.IncategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class SpendsmartApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpendsmartApplication.class, args);
	}

	@Bean
	public CommandLineRunner initDatabase(IncategoryRepository inRepo, ExcategoryRepository exRepo) {
		return args -> {
			if (inRepo.count() == 0) {  // If there are no categories, insert defaults
				inRepo.saveAll(Arrays.asList(
						new IncomeCategory("Rental"),
						new IncomeCategory("Salary"),
						new IncomeCategory("Sale"),
						new IncomeCategory("Dividends"),
						new IncomeCategory("Awards"),
						new IncomeCategory("Coupons")
				));
			}

			if (exRepo.count() == 0) {  // If there are no categories, insert defaults
				exRepo.saveAll(Arrays.asList(
						new ExpenseCategory("Education"),
						new ExpenseCategory("Entertainment"),
						new ExpenseCategory("Groceries"),
						new ExpenseCategory("Healthcare"),
						new ExpenseCategory("Rent"),
						new ExpenseCategory("Travel")

				));
			}

		};
	}

}
