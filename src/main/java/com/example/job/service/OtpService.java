package com.example.job.service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class OtpService {
	
	 private final Map<String, String> otpStorage = new ConcurrentHashMap<>();

	    // In-memory storage (email → expiry time)
	    private final Map<String, Long> otpExpiry = new ConcurrentHashMap<>();

	    private static final long OTP_VALID_DURATION = 5 * 60 * 1000; // 5 minutes

	    // ✅ OTP Generate
	    public String otpGenerate(String email) {
	        String otp = String.format("%06d", new Random().nextInt(999999)); // 6 digit OTP
	        otpStorage.put(email, otp);
	        otpExpiry.put(email, System.currentTimeMillis() + OTP_VALID_DURATION);
	        return otp;
	    }

	    // ✅ OTP Verify
	    public boolean verifyOtp(String email, String otp) {
	        if (!otpStorage.containsKey(email)) {
	            return false; // OTP nahi mila
	        }

	        // Check expiry
	        Long expiryTime = otpExpiry.get(email);
	        if (expiryTime == null || System.currentTimeMillis() > expiryTime) {
	            clearOtp(email); // Purana OTP hata do
	            return false; // OTP expire ho gaya
	        }

	        String storedOtp = otpStorage.get(email);
	        return storedOtp.equals(otp);
	    }

	    // ✅ OTP Clear (registration success ya expire hone par hata do)
	    public void clearOtp(String email) {
	        otpStorage.remove(email);
	        otpExpiry.remove(email);
	    }
}
