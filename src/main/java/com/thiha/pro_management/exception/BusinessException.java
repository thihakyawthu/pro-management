package com.thiha.pro_management.exception;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor

public class BusinessException extends RuntimeException{

    private List<ErrorModel> errors;



    public BusinessException(List<ErrorModel> errors){

        this.errors = errors;
    }


}
