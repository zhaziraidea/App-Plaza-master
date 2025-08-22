//package tentech.appplaza.controller;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//import tentech.appplaza.entity.PasswordForgot;
//import tentech.appplaza.entity.PasswordResetToken;
//import tentech.appplaza.entity.User;
//import tentech.appplaza.repository.UserRepository;
//import tentech.appplaza.service.UserService;
//
//import java.time.LocalDateTime;
//import java.util.Locale;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("/api/password")
//@RequiredArgsConstructor
//public class ForgotPasswordController {
//
//    private final UserService userService;
//    private final UserRepository userRepository;
//
//    @GetMapping("/forgot-password")
//    public String viewPage(){
//        return "forgot-password";
//    }
//
//    @PostMapping
//    public String processPasswordForgot(@Valid @ModelAttribute("passwordForgot") PasswordForgot passwordForgot,
//                                        BindingResult result,
//                                        Model model,
//                                        RedirectAttributes attributes,
//                                        HttpServletRequest request){
//        if(result.hasErrors()){
//            return "forgot-password";
//        }
//        User user = userRepository.findByEmail(passwordForgot.getEmail());
//        if(user == null){
//            model.addAttribute("emailError", messageSource.getMessage("EMAIL_NOT_FOUND", new Object[]{}, Locale.ENGLISH));
//            return "forgot-password";
//        }
//        // proceed to send email with link to reset password to this email address
//        PasswordResetToken token = new PasswordResetToken();
//        token.setUser(user);
//        token.setToken(UUID.randomUUID().toString());
//        token.setExpirationDate(LocalDateTime.now().plusMinutes(30));
//        token = passwordResetTokenService.save(token);
//        if(token == null){
//            model.addAttribute("tokenError", messageSource.getMessage("TOKEN_NOT_SAVED", new Object[]{}, Locale.ENGLISH));
//            return "forgot-password";
//        }
//        Mail mail = new Mail();
//        mail.setFrom("no-reply@mohyehia.com");
//        mail.setTo(user.getEmail());
//        mail.setSubject("Password reset request");
//
//        Map<String, Object> mailModel = new HashMap<>();
//        mailModel.put("token", token);
//        mailModel.put("user", user);
//        mailModel.put("signature", "http://mohyehia.com");
//        String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();
//        mailModel.put("resetUrl", url + "/reset-password?token=" + token.getToken());
//        mail.setModel(mailModel);
//        /* send email using emailService
//        if email sent successfully redirect with flash attributes
//         */
//        emailService.send(mail);
//        attributes.addFlashAttribute("success", messageSource.getMessage("PASSWORD_RESET_TOKEN_SENT", new Object[]{}, Locale.ENGLISH));
//        return "redirect:/forgot-password";
//    }
//}
