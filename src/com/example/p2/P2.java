package com.example.p2;

import com.example.p1.ImmutableSettings;
import com.example.p1.Settings;

public class P2 {
  public Settings createSettings(String host, int port) {
    return ImmutableSettings.builder().hostname(host).port(port).build();
  }
}
