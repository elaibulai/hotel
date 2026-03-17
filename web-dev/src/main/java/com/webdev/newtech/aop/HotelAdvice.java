package com.webdev.newtech.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class HotelAdvice {
    @Around("execution(* com.webdev.newtech..*(..))")
    public Object method1(ProceedingJoinPoint pjp) throws Throwable {
        long start =System.nanoTime();

        Object result=pjp.proceed();

        long end =System.nanoTime();
        System.out.println("目标方法"+pjp.toShortString()+"的运行时间是"+((end-start)/1000)+"毫秒");
        return result;
    }
}
