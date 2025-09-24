package com.project.journalApp.services;

import com.project.journalApp.entity.UserEntity;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;


import java.util.stream.Stream;

public class UserArgumentsProvider implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) throws Exception {
        UserEntity user1=new UserEntity();
        user1.setUserName("Abhay");
        user1.setPassword("abhay@2000");
        UserEntity user2=new UserEntity();
        user2.setUserName("Anand");
        user2.setPassword("anand@2000");
        return Stream.of(
                Arguments.of(
                        user1,
                        user2
                )
        );
    }
}
