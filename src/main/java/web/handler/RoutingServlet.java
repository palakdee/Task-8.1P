package web.handler;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

	/*
	 * This method handles the root URL of the web application.
	 * When the user opens http://127.0.0.1:8080/,
	 * the welcome JSP page is displayed.
	 */
	@GetMapping("/")
	public String welcome() {
		System.out.println("Welcome ...");
		return "view-welcome";
	}

	/*
	 * This method handles GET requests for the login page.
	 * It displays the login form to the user.
	 */
	@GetMapping("/login")
	public String loginView() {
		System.out.println("login view...");
		return "view-login";
	}

	/*
	 * This method handles POST requests from the login form.
	 * It collects username, password and date of birth from the form.
	 * If the credentials are correct, the user is redirected to Q1.
	 * If the credentials are incorrect, the user stays on the login page
	 * and an error message is shown.
	 */
	@PostMapping("/login")
	public RedirectView login(
			HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		System.out.println("login form...");

		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");

		System.out.println("Username/password: " + username + ", " + password);

		RedirectView redirectView = null;

		if (LoginService.login(username, password, dob)) {
			redirectView = new RedirectView("/q1", true);
		} else {
			// Login failed, stay with login page.
			redirectView = new RedirectView("/login", true);

			// Show error message.
			redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
		}

		return redirectView;
	}

	/*
	 * This method handles GET requests for question 1.
	 * It displays the first maths question page.
	 * Q1 is an addition question.
	 */
	@GetMapping("/q1")
	public String q1View() {
		System.out.println("q1 view...");
		return "view-q1";
	}

	/*
	 * This method handles POST requests from Q1 page.
	 * It collects two numbers and the user's answer from the form.
	 * MathQuestionService.q1Addition() calculates the correct answer.
	 * If the user answer is correct, the user is redirected to Q2.
	 * If the user answer is wrong or the input is empty/invalid,
	 * the user stays on Q1 and an error message is shown.
	 */
	@PostMapping("/q1")
	public RedirectView q1(
			HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		System.out.println("q1 form...");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		Double calculatedResult = MathQuestionService.q1Addition(number1, number2);

		System.out.println("User result: " + resultUser + ", answer: " + calculatedResult);

		RedirectView redirectView = null;

		if (isUserAnswerCorrect(calculatedResult, resultUser)) {
			redirectView = new RedirectView("/q2", true);
		} else {
			// Q1 wrong, stay with Q1 page.
			redirectView = new RedirectView("/q1", true);

			// Show error message.
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}

		return redirectView;
	}

	/*
	 * This method handles GET requests for question 2.
	 * It displays the second maths question page.
	 * Q2 is a subtraction question.
	 */
	@GetMapping("/q2")
	public String q2View() {
		System.out.println("q2 view...");
		return "view-q2";
	}

	/*
	 * This method handles POST requests from Q2 page.
	 * It collects two numbers and the user's answer from the form.
	 * MathQuestionService.q2Subtraction() calculates the correct answer.
	 * If the user answer is correct, the user is redirected to Q3.
	 * If the user answer is wrong or the input is empty/invalid,
	 * the user stays on Q2 and an error message is shown.
	 */
	@PostMapping("/q2")
	public RedirectView q2(
			HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		System.out.println("q2 form...");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		Double calculatedResult = MathQuestionService.q2Subtraction(number1, number2);

		System.out.println("User result: " + resultUser + ", answer: " + calculatedResult);

		RedirectView redirectView = null;

		if (isUserAnswerCorrect(calculatedResult, resultUser)) {
			redirectView = new RedirectView("/q3", true);
		} else {
			// Q2 wrong, stay with Q2 page.
			redirectView = new RedirectView("/q2", true);

			// Show error message.
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}

		return redirectView;
	}

	/*
	 * This method handles GET requests for question 3.
	 * It displays the third maths question page.
	 * Q3 is a multiplication question.
	 */
	@GetMapping("/q3")
	public String q3View() {
		System.out.println("q3 view...");
		return "view-q3";
	}

	/*
	 * This method handles POST requests from Q3 page.
	 * It collects two numbers and the user's answer from the form.
	 * MathQuestionService.q3Multiplication() calculates the correct answer.
	 * If the user answer is correct, the game is completed and the user
	 * is redirected to the welcome page.
	 * If the user answer is wrong or the input is empty/invalid,
	 * the user stays on Q3 and an error message is shown.
	 */
	@PostMapping("/q3")
	public RedirectView q3(
			HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		System.out.println("q3 form...");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		Double calculatedResult = MathQuestionService.q3Multiplication(number1, number2);

		System.out.println("User result: " + resultUser + ", answer: " + calculatedResult);

		RedirectView redirectView = null;

		if (isUserAnswerCorrect(calculatedResult, resultUser)) {
			redirectView = new RedirectView("/", true);
			redirectAttributes.addFlashAttribute("message", "Congratulations! You completed the STEM game.");
		} else {
			// Q3 wrong, stay with Q3 page.
			redirectView = new RedirectView("/q3", true);

			// Show error message.
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}

		return redirectView;
	}

	/*
	 * This helper method checks whether the user's answer is correct.
	 * It also prevents the application from crashing when the user enters
	 * an empty answer or invalid text instead of a number.
	 */
	private boolean isUserAnswerCorrect(Double calculatedResult, String resultUser) {
		if (calculatedResult == null || resultUser == null || resultUser.trim().isEmpty()) {
			return false;
		}

		try {
			Double userAnswer = Double.valueOf(resultUser);
			return calculatedResult.equals(userAnswer);
		} catch (NumberFormatException e) {
			return false;
		}
	}
}