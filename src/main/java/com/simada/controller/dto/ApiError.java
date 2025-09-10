package com.simada.controller.dto;

public record ApiError(String error, String metric, String detail, Integer needAtLeast, Integer have) {}
