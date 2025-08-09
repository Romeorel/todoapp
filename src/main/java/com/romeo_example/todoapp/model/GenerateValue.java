package com.romeo_example.todoapp.model;

import jakarta.persistence.GenerationType;

public @interface GenerateValue {

    GenerationType strategy();

}
