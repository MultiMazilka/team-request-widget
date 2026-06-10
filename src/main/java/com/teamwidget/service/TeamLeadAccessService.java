package com.teamwidget.service;

import com.teamwidget.model.TeamRequest;
import jakarta.servlet.http.HttpSession;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.springframework.stereotype.Service;

@Service
public class TeamLeadAccessService {

    private static final String SESSION_ATTRIBUTE_PREFIX = "teamlead-authorized-";

    public boolean authorize(TeamRequest teamRequest, String providedKey, HttpSession session) {
        if (keysMatch(teamRequest.getLeadApiKey(), providedKey)) {
            session.setAttribute(sessionAttribute(teamRequest), true);
            return true;
        }
        return false;
    }

    public boolean isAuthorized(TeamRequest teamRequest, HttpSession session) {
        return Boolean.TRUE.equals(session.getAttribute(sessionAttribute(teamRequest)));
    }

    public void logout(TeamRequest teamRequest, HttpSession session) {
        session.removeAttribute(sessionAttribute(teamRequest));
    }

    private boolean keysMatch(String expectedKey, String providedKey) {
        if (expectedKey == null || providedKey == null) {
            return false;
        }

        byte[] expectedBytes = expectedKey.getBytes(StandardCharsets.UTF_8);
        byte[] providedBytes = providedKey.getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(expectedBytes, providedBytes);
    }

    private String sessionAttribute(TeamRequest teamRequest) {
        return SESSION_ATTRIBUTE_PREFIX + teamRequest.getSlug();
    }
}
