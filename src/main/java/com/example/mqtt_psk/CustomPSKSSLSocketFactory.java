package com.example.mqtt_psk;

import org.conscrypt.Conscrypt;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.KeyManager;
import java.security.Security;

public class CustomPSKSSLSocketFactory {

    static {
        // Add the Conscrypt provider
        Security.insertProviderAt(Conscrypt.newProvider(), 1);
    }

    public static SSLSocketFactory getSocketFactory(String identity, String psk) throws Exception {
        // Initialize SSLContext with PSK
        SSLContext sslContext = SSLContext.getInstance("TLS", "Conscrypt");
        sslContext.init(new KeyManager[]{new CustomPSKKeyManager(identity, psk)}, null, null);

        return sslContext.getSocketFactory();
    }
}