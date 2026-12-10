package com.tubes.picturesharing.account;

import com.tubes.picturesharing.annotation.RequiredRoles;
import com.tubes.picturesharing.annotation.RequiredSelf;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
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
    @Around("@annotation(requiredSelf)")
    public Object checkSelf(ProceedingJoinPoint joinPoint, RequiredSelf requiredSelf) throws Throwable {
        HttpSession session = request.getSession(false);

        Account loggedInUser = (session != null) ? (Account) session.getAttribute("loggedInUser") : null;

        if (loggedInUser == null) {
            return "redirect:/authenticate";
        }

        Integer sessionId = loggedInUser.getId();
        Object linkId = getParameter(joinPoint, requiredSelf.id());

        boolean isYou = String.valueOf(sessionId)
                .equals(String.valueOf(linkId));

        if ( !isYou) {
            // you are not you... 💀💀
            return "redirect:/home";
        }

        return joinPoint.proceed();
    }

    // checks if you are admin
    @Around("@annotation(requiredRoles)")
    public Object checkAdmin(ProceedingJoinPoint joinPoint, RequiredRoles requiredRoles) throws Throwable {
        HttpSession session = request.getSession(false);

        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/authenticate";
        }

        boolean hasMatchingRole = false;

        for (String role : requiredRoles.roles()) {
            if (loggedInUser.getRole().equals(role)) {
                hasMatchingRole = true;
                break;
            }
        }

        if ( !hasMatchingRole) {
            return "redirect:/home";
        }

        return joinPoint.proceed();
    }

    // gets a parameter from the method by using the parameter name
    private Object getParameter(JoinPoint joinPoint, String parameterName) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameters = signature.getParameterNames();
        int index = (parameterName == null) ? -1 : Arrays.asList(parameters).indexOf(parameterName);

        return (index == -1) ? null : joinPoint.getArgs()[index];
    }
}
