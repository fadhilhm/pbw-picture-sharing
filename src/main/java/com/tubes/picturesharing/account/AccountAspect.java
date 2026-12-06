package com.tubes.picturesharing.account;

import com.tubes.picturesharing.annotation.RequireRole;
import com.tubes.picturesharing.annotation.RequireSelf;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class AccountAspect {

    @Autowired
    private HttpServletRequest request;

    // compares link ../{userId}/.. and sessions {userId} to see if you are... you? 🗿
    @Before("@annotation(requireSelf)")
    public void checkSelf(JoinPoint joinPoint, RequireSelf requireSelf) {
        HttpSession session = request.getSession();

        Account loggedInUser = (session != null) ? (Account) session.getAttribute("loggedInUser") : null;

        if (loggedInUser == null) {
            throw new SecurityException("NOT LOGGED IN");
        }

        Integer sessionId = loggedInUser.getId();
        Object linkId = getParameter(joinPoint, requireSelf.getId());

        boolean isYou = String.valueOf(sessionId)
                .equals(String.valueOf(linkId));

        if ( !isYou) {
            // you are not you... 💀💀
            throw new SecurityException("USER ID MISMATCH");
        }
    }

    // checks if you are admin
    @Before("@annotation(requireRole)")
    public void checkAdmin(JoinPoint joinPoint, RequireRole requireRole) {
        HttpSession session = request.getSession();

        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            throw new SecurityException("NOT LOGGED IN");
        }

        boolean hasMatchingRole = false;

        for (String role : requireRole.getRoles()) {
            if (loggedInUser.getRole().equals(role)) {
                hasMatchingRole = true;
                break;
            }
        }

        if ( !hasMatchingRole) {
            throw new SecurityException("FORBIDDEN");
        }
    }

    // gets a parameter from the method by using the parameter name
    private Object getParameter(JoinPoint joinPoint, String parameterName) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameters = signature.getParameterNames();
        int index = (parameterName == null) ? -1 : Arrays.asList(parameters).indexOf(parameterName);

        return (index == -1) ? null : joinPoint.getArgs()[index];
    }
}
