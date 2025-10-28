package com.lcwd.electronic.store.services.Impl;

// at top of your file
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import java.util.List;
import lombok.Builder;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import com.lcwd.electronic.store.dtos.UserDto;
import com.lcwd.electronic.store.repositories.UserRepository;
import com.lcwd.electronic.store.services.UserService;
import com.lcwd.electronic.store.entities.User;
import com.lcwd.electronic.store.exceptions.ResourceNotFoundException;
import com.lcwd.electronic.store.config.ProjectConfig;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto userDto) {
        String userId = java.util.UUID.randomUUID().toString();
        userDto.setUserId(userId);
        User user = dtoToEntity(userDto);
        User savedUser = userRepository.save(user);
        return entityToDto(savedUser);
    }

    

    @Override
    public UserDto updateUser(UserDto dtouser, String userId) {
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+ userId));
        user.setName(dtouser.getName());
        //user.setEmail(dtouser.getEmail());
        user.setPassword(dtouser.getPassword());
        user.setAbout(dtouser.getAbout());
        user.setGender(dtouser.getGender());
        user.setImageName(dtouser.getImageName());
        User updatedUser=userRepository.save(user);
        return entityToDto(updatedUser);
    }

    @Override
    public void deleteUser(String userId) {
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+ userId));
        userRepository.delete(user);
    }

    @Override
    public UserDto getUserById(String userId) {
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+ userId));
        return entityToDto(user);
    }

    @Override
    public List<UserDto> getAllUser(int pageNumber, int pageSize, String sortBy, String sortDir) {
        Sort sort=Sort.by(sortBy);
        
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        
        Page<User> page = userRepository.findAll(pageable);
        List<User> users = page.getContent();
        List<UserDto> userDtos = users.stream().map(user -> entityToDto(user)).toList();
        return userDtos;
    }

    @Override
    public UserDto getUserByEmail(String email) {
       Optional<User>opt= userRepository.findByEmail(email);
       if(opt.isPresent()){
        return entityToDto(opt.get());
       }else{
        throw new RuntimeException("User not found with email: "+ email);
       }
    }

    @Override
    public List<UserDto> searchUser(String name ) {
        List<User> users=userRepository.findByName(name);
        List<UserDto> userDtos=users.stream().map(user->entityToDto(user)).toList();
        return userDtos;
    }

    @Autowired
    private ModelMapper mapper;

    private UserDto entityToDto(User savedUser) {
        // UserDto userDto = UserDto.builder()
        //     .userId(savedUser.getUserId())
        //     .name(savedUser.getName())
        //     .email(savedUser.getEmail())
        //     .password(savedUser.getPassword())
        //     .gender(savedUser.getGender())
        //     .about(savedUser.getAbout())
        //     .imageName(savedUser.getImageName())
        //     .build();
        return mapper.map(savedUser, UserDto.class);
    }

    private User dtoToEntity(UserDto userDto) {
        // remove: import org.apache.catalina.User;

        // User user = User.builder()
        //     .userId(userDto.getUserId())
        //     .name(userDto.getName())
        //     .email(userDto.getEmail())
        //     .password(userDto.getPassword())
        //     .gender(userDto.getGender())
        //     .about(userDto.getAbout())
        //     .imageName(userDto.getImageName())
        //     .build();
        return mapper.map(userDto, User.class);
    }
    
}
