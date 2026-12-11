package com.example.banking.api;
import com.example.banking.service.DemoStore;
/** PUBLIC SYNTHETIC DEMO: a fixed fixture identity, NOT real authentication. */
final class DemoIdentity {
    static String resolve(String header){return "DEMO-U01".equals(header)?DemoStore.USER:null;}
}
