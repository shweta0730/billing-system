package in.bhushansirgur.billingsoftware.service;

import in.bhushansirgur.billingsoftware.entity.UserEntity;
import in.bhushansirgur.billingsoftware.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
        public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

            Optional<UserEntity> existingUser = userRepository.findByEmail(email);
            if (existingUser.isEmpty())
                throw new UsernameNotFoundException("Email not found for the email: " + email);

            UserEntity user = existingUser.get();

            return new User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(user.getRole()))
            );
        }
}
