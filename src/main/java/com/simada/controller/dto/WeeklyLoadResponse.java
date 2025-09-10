package com.simada.controller.dto;

import java.util.List;

public record WeeklyLoadResponse(
        String ccMethod,      // "sma4_qw"
        List<WeeklyLoadRow> rows
) {}
