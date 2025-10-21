package dev.ddanylenko.dev_shop.user.model;

public class UserMapper {

    public static UserEntity UserDtoToUserEntity(UserDto userDto) {
        return new UserEntity(userDto.getId(), userDto.getFullName(), userDto.getPassword(), userDto.getEmail(),
                userDto.getPhoneNumber(), userDto.getOblast(), userDto.getCity());
    }

    public static UserDto UserEntityToUserDto(UserEntity userEntity) {
        return new UserDto(userEntity.getId(), userEntity.getFullName(), userEntity.getPassword(), userEntity.getEmail(),
                userEntity.getPhoneNumber(), userEntity.getOblast(), userEntity.getCity());
    }

}
