package com.nhom2.sell_BE.payload.response.lnguyen;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse {

    private String fullName;

    private String phoneNumber;

    private String address;

    // public UserResponse(String fullName, String phoneNumber, String address){
        
    //     this.fullName = fullName;
    //     this.phoneNumber = phoneNumber;
    //     this.address = address;
        
    // }
}
