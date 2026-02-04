package com.example.TranThinh.constants;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum Role {
    ADMIN(1L),
    USER(2L);
    public final long value;
}