//package tentech.appplaza.service;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import tentech.appplaza.entity.PasswordResetToken;
//import tentech.appplaza.repository.PasswordTokenRepository;
//
//@Service
//@RequiredArgsConstructor
//public class PasswordResetTokenService {
//
//    private final PasswordTokenRepository passwordTokenRepository;
//
//    public PasswordResetToken findByToken(String token) {
//        return passwordTokenRepository.findByToken(token).orElse(null);
//    }
//
//    public PasswordResetToken save(PasswordResetToken passwordResetToken) {
//        return passwordTokenRepository.save(passwordResetToken);
//    }
//}
