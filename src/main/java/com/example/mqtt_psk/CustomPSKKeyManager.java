package com.example.mqtt_psk;

import org.conscrypt.PSKKeyManager;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLEngine;
import java.net.Socket;

public class CustomPSKKeyManager implements PSKKeyManager {

    private final String identity;
    private final byte[] psk;

    public CustomPSKKeyManager(String identity, String psk) {
        this.identity = identity;
        this.psk = hexStringToByteArray(psk);
    }

    @Override
    public String chooseServerKeyIdentityHint(Socket socket) {
        return "";
    }

    @Override
    public String chooseServerKeyIdentityHint(SSLEngine sslEngine) {
        return "";
    }

    @Override
    public String chooseClientKeyIdentity(String s, Socket socket) {
        return identity;
    }

    @Override
    public String chooseClientKeyIdentity(String s, SSLEngine sslEngine) {
        return identity;
    }

    @Override
    public SecretKey getKey(String s, String s1, Socket socket) {
        return new SecretKeySpec(psk, "PSK");
    }

    @Override
    public SecretKey getKey(String s, String s1, SSLEngine sslEngine) {
        return new SecretKeySpec(psk, "PSK");
    }

    private static byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                    + Character.digit(s.charAt(i+1), 16));
        }
        return data;
    }
}