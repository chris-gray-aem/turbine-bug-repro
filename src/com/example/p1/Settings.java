package com.example.p1;

import org.immutables.value.Value;

@Value.Immutable
public interface Settings {
  String hostname();
  int port();
}
